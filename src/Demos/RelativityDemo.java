package Demos;
import Base.Vertex;
import Scene.Scene;
import Relativity.*;

import java.awt.event.KeyEvent;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class RelativityDemo
{

	public static boolean Input(Scene scene)
	{
		scene.input.poll();

        if (scene.input.isKeyDown(KeyEvent.VK_W))
        {
        	scene.camera.move(new Vertex(0,0,0.1));
        }
        if (scene.input.isKeyDown(KeyEvent.VK_S))
        {
        	scene.camera.move(new Vertex(0,0,-0.1));
        }
        if (scene.input.isKeyDown(KeyEvent.VK_A))
        {
        	scene.camera.move(new Vertex(-0.1,0,0));
        }
        if (scene.input.isKeyDown(KeyEvent.VK_D))
        {
        	scene.camera.move(new Vertex(0.1,0,0));
        }
        if (scene.input.isKeyDown(KeyEvent.VK_SPACE))
        {
        	scene.camera.move(new Vertex(0,0.1,0));
        }
        if (scene.input.isKeyDown(KeyEvent.VK_SHIFT))
        {
        	scene.camera.move(new Vertex(0,-0.1,0));
        }
        if (scene.input.isKeyDown(KeyEvent.VK_Q))
        {
        	scene.camera.rotate(new Vertex(0,0.5,0));
        }
        if (scene.input.isKeyDown(KeyEvent.VK_E))
        {
        	scene.camera.rotate(new Vertex(0,-0.5,0));
        }
        if (scene.input.isKeyDown(KeyEvent.VK_R))
        {
        	scene.camera.rotate(new Vertex(0.5,0,0));
        }
        if (scene.input.isKeyDown(KeyEvent.VK_F))
        {
        	scene.camera.rotate(new Vertex(-0.5,0,0));
        }
        return true;
	}
	
	public static void applyRelativity(Scene scene)
	{
	    Space space = null;
	    List<RelativeObject> massiveObjects = new ArrayList<>();

	    for(Object obj : scene.objects)
	    {
	        if(obj instanceof Space)
	        {
	            space = (Space)obj;
	        }
	        if(obj instanceof RelativeObject)
	        {
	            massiveObjects.add((RelativeObject)obj);
	        }
	    }

	    if(space != null)
	    {
	        for(RelativeObject obj : massiveObjects)
	        {
	            space.deform(obj, scene);
	        }
	    }
	}
	
    public static void Start(String[] args) throws IOException
    {
    	boolean isRunning = true;

        Scene scene = new Scene(1200, 1000, "Relativity Demo");
        scene.camera.rotate(new Vertex(25,25,0));
        scene.camera.move(new Vertex(4,8,-10));

        Space space = new Space(20, 0.3);
        scene.Add(space);

        double sphereDensity = 7874;
        double sphereDiameter = 1;
        double sphereVolume = (4.0/3.0) * Math.PI * Math.pow(sphereDiameter, 3);
        double sphereMass = sphereDensity * sphereVolume;
        
        RelativeObject Sun = new RelativeObject(sphereMass, sphereDiameter);
        Sun.setPosition(new Vertex(0, 2, 0));
        scene.Add(Sun);
        
        RelativeObject x = new RelativeObject(sphereMass * 0.5, sphereDiameter * 0.5);
        x.setPosition(new Vertex(2, 1, 1));
        scene.Add(x);
        
        RelativeObject y = new RelativeObject(sphereMass * 0.3, sphereDiameter * 0.3);
        y.setPosition(new Vertex(-3, 0.5, -3));
        scene.Add(y);
       
        applyRelativity(scene);
        
        float time = 0f;

        while(isRunning)
        {
        	time = time + 0.005f;
        	isRunning = Input(scene);
        	
        	x.rotate(0.01, 0.01, 0.01);
        	y.rotate(-0.01, -0.01, 0.01);
        	Sun.rotate(0.01, 0.01, -0.01);
        	
        	x.rotateAround(Sun.position(), 0.005,-0.00045,-0.00051);
        	
        	y.rotateAround(Sun.position(), -0.01,0.0005,0.001);
        	
        	space.reset();
        	applyRelativity(scene);

            scene.renderwire(scene);
        }
    }
}

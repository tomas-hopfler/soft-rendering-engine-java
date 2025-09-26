package Demos;

import java.awt.Color;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Random;

import Base.Face;
import Base.Vertex;
import Objects.Sphere;
import Objects.Cube;
import Scene.Scene;
import Lights.PointLight;

public class LightDemo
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
    public static void Start(String[] args) throws IOException
    {
    	boolean isRunning = true;

        Scene scene = new Scene(1000, 1000, "Light Demo");
        scene.camera.move(new Vertex(0,0,-10));
        
        String projectPath = System.getProperty("user.dir");
        String texturePath = projectPath + File.separator + "textures" + File.separator + "test.png";
        
        Sphere sphere = new Sphere(3,15,0,0,0,0,0,0);
        sphere.setTexture(Face.loadTexture(texturePath));
        scene.Add(sphere);
        
        Cube ground = new Cube(3.5,0,0, 5);
        BufferedImage tex = new BufferedImage(1, 1, BufferedImage.TYPE_INT_RGB);
        tex.setRGB(0, 0, new Color(255,255,255).getRGB());
        ground.setTexture(Face.loadTexture(texturePath));
        
        Random random = new Random();
        int lightCount = 20;
        
        for(int i = 0; i < lightCount; i++)
        {
        	scene.Add(new PointLight(new Vertex(random.nextDouble()*3,random.nextDouble()*3,random.nextDouble()*3), new Color(1+(int)(random.nextDouble()*80),1+(int)(random.nextDouble()*80),1+(int)(random.nextDouble()*80)), 0.02));
        }
        
        float time = 0f;

        while(isRunning)
        {
        	time = time + 0.005f;
        	isRunning = Input(scene);
        	
        	for(int i = 0; i < lightCount; i++)
        	{
        		scene.lights.get(i).rotateAround(new Vertex(0,0,0), random.nextDouble()*21, random.nextDouble()*21, random.nextDouble()*21);
        	}

            scene.renderlight(scene);
        }
    }
}

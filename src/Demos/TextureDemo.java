package Demos;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;

import Base.Face;
import Base.Vertex;
import Objects.Cube;
import Scene.Scene;

public class TextureDemo
{
	public static boolean Input(Scene scene)
	{
		scene.input.poll();
        if (scene.input.isKeyDown(KeyEvent.VK_Q))
        {
        	return false;
        }
        return true;
	}
    public static void Start(String[] args) throws IOException
    {
    	boolean isRunning = true;

        Scene scene = new Scene(1000, 1000, "Texture Demo");
        scene.camera.move(new Vertex(0,0,-10));
        
        Cube cube = new Cube(3,0,0,5);
        
        // find texture in project directory
        String projectPath = System.getProperty("user.dir");
        String texturePath = projectPath + File.separator + "textures" + File.separator + "test.png";

        cube.setTexture(Face.loadTexture(texturePath)); // set path to texture
        scene.Add(cube);
   
        float time = 0f;

        while(isRunning)
        {
        	time = time + 0.005f;
        	isRunning = Input(scene);
        	
        	cube.rotate(0.01,0.01,0.01);

            scene.rendertex(scene);
        }
    }
}

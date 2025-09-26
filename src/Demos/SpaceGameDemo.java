package Demos;
import Base.Vertex;
import Objects.*;
import Scene.Scene;
import SpaceGameDemoResources.DestructibleAsteroid;
import SpaceGameDemoResources.Projectile;
import SpaceGameDemoResources.SpaceShuttle;

import java.awt.Color;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SpaceGameDemo
{
	public static SpaceShuttle InitializeShipGame(Scene scene)
	{
        SpaceShuttle ship = new SpaceShuttle(1,0,0,0);
        ship.rotate(3.14,0, 0);
        scene.Add(ship);
        return ship;
	}
	public static Vertex Input(Scene scene, SpaceShuttle ship, Vertex speed, double maxSpeed, double friction, boolean shootReady, boolean specialReady)
	{
		scene.input.poll();

        if (scene.input.isKeyDown(KeyEvent.VK_W))
        {
        	speed.y += 0.006f;
        }
        if (scene.input.isKeyDown(KeyEvent.VK_S))
        {
        	speed.y -= 0.006f;
        }
        if (scene.input.isKeyDown(KeyEvent.VK_A))
        {
        	speed.x += 0.006f;
        }
        if (scene.input.isKeyDown(KeyEvent.VK_D))
        {
        	speed.x -= 0.006f;
        }
        if (scene.input.isKeyDown(KeyEvent.VK_SPACE) && shootReady)
        {
        	scene.objects.add(new Projectile(0.5,ship.position().x,ship.position().y,ship.position().z+0.2));
        }
        if (scene.input.isKeyDown(KeyEvent.VK_SHIFT) && specialReady)
        {
        	scene.Add(new Projectile(0.5,ship.position().x,ship.position().y,ship.position().z+0.2));
        	scene.Add(new Projectile(0.5,ship.position().x-0.5,ship.position().y,ship.position().z+0.2));
        	scene.Add(new Projectile(0.5,ship.position().x+0.5,ship.position().y,ship.position().z+0.2));
        	scene.Add(new Projectile(0.5,ship.position().x,ship.position().y-0.5,ship.position().z+0.2));
        	scene.Add(new Projectile(0.5,ship.position().x,ship.position().y+0.5,ship.position().z+0.2));
        	scene.Add(new Projectile(0.4,ship.position().x-1,ship.position().y,ship.position().z+0.2));
        	scene.Add(new Projectile(0.4,ship.position().x+1,ship.position().y,ship.position().z+0.2));
        	scene.Add(new Projectile(0.4,ship.position().x,ship.position().y-1,ship.position().z+0.2));
        	scene.Add(new Projectile(0.4,ship.position().x,ship.position().y+1,ship.position().z+0.2));
        }
        
        ship.move(speed.x,speed.y,speed.z);
        
        if(speed.x > friction)
        {
        	speed.x -= friction;
        }
        if(speed.x < -friction)
        {
        	speed.x += friction;
        }
        if(speed.y > friction)
        {
        	speed.y -= friction;
        }
        if(speed.y < -friction)
        {
        	speed.y += friction;
        }
        
        if(speed.x > maxSpeed)
        {
        	speed.x = maxSpeed;
        }
        if(speed.x < -maxSpeed)
        {
        	speed.x = -maxSpeed;
        }
        if(speed.y > maxSpeed)
        {
        	speed.y = maxSpeed;
        }
        if(speed.y < -maxSpeed)
        {
        	speed.y = -maxSpeed;
        }
        
        ship.setRotation(3.14,speed.x*3,speed.y*3);
        ship.setPosition(new Vertex(ship.position().x,ship.position().y,0.0));
        
        return speed;
	}
	public static void SpawnAsteroidChunk(Scene scene, Random random)
	{
		for(int i = 5; i >0; i--)
    	{
    		scene.Add(new Cube(0.1 + random.nextDouble()*0.1,-0.1-random.nextDouble()*5,2+random.nextDouble()*4,20+ random.nextDouble()*5));
    	}
    	for(int i = 5; i >0; i--)
    	{
    		scene.Add(new Cube(0.1 + random.nextDouble()*0.1,-0.1-random.nextDouble()*5,1-random.nextDouble()*4,20+ random.nextDouble()*5));
    	}
    	for(int i = 5; i >0; i--)
    	{
    		scene.Add(new Cube(0.1 + random.nextDouble()*0.1,0.1+random.nextDouble()*5,1-random.nextDouble()*4,20+ random.nextDouble()*5));
    	}
    	for(int i = 5; i >0; i--)
    	{
    		scene.Add(new Cube(0.1 + random.nextDouble()*0.1,0.1+random.nextDouble()*5,2+random.nextDouble()*4,20+ random.nextDouble()*5));
    	}
	}
    public static void Start(String[] args)
    {
    	boolean isRunning = true;
    	int score = 0;
    	
        Scene scene = new Scene(1000, 800, "SpaceGame Demo");
        scene.camera.rotate(new Vertex(20,0,0));
        scene.camera.move(new Vertex(0,5,0));
       
        SpaceShuttle ship = InitializeShipGame(scene);
        
        Random random = new Random();
        float time = 0f;
        float asterTreshold = 0.02f;
        float destastTreshold = 0.04f;
        float shootTreshold = 0.1f;
        float specialTreshold = 0.5f;
        Vertex speed = new Vertex(0,0,0);
        float spaceTimeIncrement = 0.1f;
        
        List<DestructibleAsteroid> desast = new ArrayList<DestructibleAsteroid>();

        while(isRunning)
        {
        	time = time + 0.005f;
            
            if(time > shootTreshold && time > specialTreshold)
            {
            	speed = Input(scene, ship, speed, 0.1, 0.002, true, true);
            	specialTreshold += 0.5f;
            	shootTreshold += 0.1f;
            }
            else if(time > shootTreshold )
            {
            	speed = Input(scene, ship, speed, 0.1, 0.002, true, false);
            	shootTreshold += 0.1f;
            }
            else if(time > specialTreshold )
            {
            	speed = Input(scene, ship, speed, 0.1, 0.002, false, true);
            	specialTreshold += 0.5f;
            }
            else
            {
            	speed = Input(scene, ship, speed, 0.1, 0.002, false, false);
            }
            
            if(time > asterTreshold)
            {
            	SpawnAsteroidChunk(scene, random);
            	asterTreshold += 0.5;
            }
            
            if(time > destastTreshold)
            {
            	DestructibleAsteroid desas = new DestructibleAsteroid(1,(random.nextDouble()-0.5)*10,(random.nextDouble()-0.5)*7,50);
            	scene.Add(desas);
            	desast.add(desas);
            	destastTreshold += 1f;
            	spaceTimeIncrement += 0.002;
            }
            
            for(int i = 0; i < scene.objects.size(); i++)
            {
            	Object obj = scene.objects.get(i);
            	if (obj instanceof Cube)
            	{
                    Cube cube = (Cube) obj;
                    if(cube.position().z+12 < ship.position().z)
                    {
                    	scene.objects.remove(i);
                    }
                    else
                    {
                    	cube.move(0, 0, -spaceTimeIncrement);
                    }
            	}
            	else if (obj instanceof Projectile)
            	{
            		Projectile proj = (Projectile) obj;
            		if(proj.position().z > 25)
            		{
            			scene.objects.remove(i);
            		}
            		else
            		{
    					proj.rotate((random.nextDouble()-0.5)*0.01, 0.5, (random.nextDouble()-0.5)*0.01);
    					proj.move(0, 0, 0.5);	
            			for(int j = 0; j < desast.size(); j++)
            			{
            				if(desast.get(j).GotHit(proj))
            				{
            					scene.objects.remove(desast.get(j));
            					desast.remove(j);
            					score = score + 1;
            				}
            			}
            		}
            	}
            	else if (obj instanceof DestructibleAsteroid)
            	{
                    DestructibleAsteroid desas = (DestructibleAsteroid) obj;
                    if(desas.position().z+12 < ship.position().z)
                    {
                    	scene.objects.remove(i);
                    	isRunning = false;
                    }
                    else
                    {
                    	desas.move(0, 0, -spaceTimeIncrement);
                    }
            	}
            }
            scene.render(scene);
            scene.GetBitmap().printNumber(50,50, score);
            scene.redraw();
        }
        scene.GetBitmap().drawLine(50, 150, 50, 250, Color.white);
        scene.GetBitmap().drawLine(50, 150, 100, 150, Color.white);
        scene.GetBitmap().drawLine(100, 150, 100, 175, Color.white);
        scene.GetBitmap().drawLine(50, 250, 100, 250, Color.white);
        scene.GetBitmap().drawLine(75, 200, 100, 200, Color.white);
        scene.GetBitmap().drawLine(100, 200, 100, 250, Color.white);
        
        scene.GetBitmap().drawLine(125, 150, 125, 250, Color.white);
        scene.GetBitmap().drawLine(175, 150, 175, 250, Color.white);
        scene.GetBitmap().drawLine(125, 150, 175, 150, Color.white);
        scene.GetBitmap().drawLine(125, 200, 175, 200, Color.white);
        
        scene.GetBitmap().drawLine(200, 150, 200, 250, Color.white);
        scene.GetBitmap().drawLine(275, 150, 275, 250, Color.white);
        scene.GetBitmap().drawLine(200, 150, 237, 200, Color.white);
        scene.GetBitmap().drawLine(237, 200, 275, 150, Color.white);
        
        scene.GetBitmap().drawLine(300, 150, 300, 250, Color.white);
        scene.GetBitmap().drawLine(300, 150, 350, 150, Color.white);
        scene.GetBitmap().drawLine(300, 200, 350, 200, Color.white);
        scene.GetBitmap().drawLine(300, 250, 350, 250, Color.white);
        
        scene.GetBitmap().drawLine(400, 150, 400, 250, Color.white);
        scene.GetBitmap().drawLine(400, 150, 450, 150, Color.white);
        scene.GetBitmap().drawLine(450, 150, 450, 250, Color.white);
        scene.GetBitmap().drawLine(400, 250, 450, 250, Color.white);
        
        scene.GetBitmap().drawLine(475, 150, 500, 250, Color.white);
        scene.GetBitmap().drawLine(525, 150, 500, 250, Color.white);
        
        scene.GetBitmap().drawLine(550, 150, 550, 250, Color.white);
        scene.GetBitmap().drawLine(550, 150, 600, 150, Color.white);
        scene.GetBitmap().drawLine(550, 200, 600, 200, Color.white);
        scene.GetBitmap().drawLine(550, 250, 600, 250, Color.white);
        
        scene.GetBitmap().drawLine(625, 150, 625, 250, Color.white);
        scene.GetBitmap().drawLine(675, 150, 675, 200, Color.white);
        scene.GetBitmap().drawLine(625, 150, 675, 150, Color.white);
        scene.GetBitmap().drawLine(625, 200, 675, 200, Color.white);
        scene.GetBitmap().drawLine(625, 200, 675, 250, Color.white);
        
        scene.redraw();
    }
}
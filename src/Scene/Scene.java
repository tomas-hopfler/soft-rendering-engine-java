package Scene;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import Base.Face;
import Base.Mesh;
import Base.Vertex;
import Display.Bitmap;
import Display.Display;
import Lights.PointLight;

public class Scene extends Display
{
	private static final long serialVersionUID = 1L;
	
    private double[][] zBuffer;
    private Color[][] colorBuffer;
	
    public List<Object> objects = new ArrayList<>();
    public List<PointLight> lights = new ArrayList<>();
    public Camera camera;
    
    public Input input;
    
    private double[] clearZ;
    private Color[] clearColor;


	public Scene(int width, int height, String name)
	{
		super(width, height, name);
		
		zBuffer = new double[width][height];
		colorBuffer = new Color[width][height];
		
		clearZ = new double[height];
		clearColor = new Color[height];
	    Arrays.fill(clearZ, Double.MAX_VALUE);
	    Arrays.fill(clearColor, Color.BLACK);
		
	    input = new Input();
	    this.addKeyListener(input);
	    
	    this.setFocusable(true);
        this.requestFocus();
        
        objects = new ArrayList<>();
        camera = new Camera(new Vertex(0,0,-10), new Vertex(), width,height,60);
	}
	public void Add(Object object)
	{
		objects.add(object);
	}
	public void Add(PointLight light)
	{
		lights.add(light);
	}
	public Bitmap GetBitmap()
	{
		return super.getBitmap();
	}
    public void render(Display display) // full face rendering, depth based shading
    {
        int width = display.getWidth();
        int height = display.getHeight();

        for (int x = 0; x < width; x++)
        {
            for (int y = 0; y < height; y++)
            {
                zBuffer[x][y] = Double.MAX_VALUE;
                colorBuffer[x][y] = Color.BLACK;
            }
        }

        for (int i = 0; i < objects.size(); i++)
        {
            Object obj = objects.get(i);
            if (obj instanceof Mesh)
            {
                Mesh mesh = (Mesh) obj;
                List<Face> faces = mesh.faces();
                for (int j = 0; j < faces.size(); j++)
                {
                    Face face = faces.get(j);
                    if (camera != null)
                    {
                        List<Vertex> projectedVertices = new ArrayList<>();
                        List<Vertex> vertices = face.getVertices();
                        for (int k = 0; k < vertices.size(); k++)
                        {
                            Optional<Vertex> projectedVertex = camera.project(vertices.get(k));
                            if (projectedVertex.isPresent())
                            {
                                projectedVertices.add(projectedVertex.get());
                            }
                        }

                        if (projectedVertices.size() == 3)
                        {
                            Vertex v1 = projectedVertices.get(0);
                            Vertex v2 = projectedVertices.get(1);
                            Vertex v3 = projectedVertices.get(2);

                            // compute bounding box of the triangle
                            int minX = (int) Math.max(0, Math.min(v1.x, Math.min(v2.x, v3.x)));
                            int maxX = (int) Math.min(width - 1, Math.max(v1.x, Math.max(v2.x, v3.x)));
                            int minY = (int) Math.max(0, Math.min(v1.y, Math.min(v2.y, v3.y)));
                            int maxY = (int) Math.min(height - 1, Math.max(v1.y, Math.max(v2.y, v3.y)));

                            for (int x = minX; x <= maxX; x++)
                            {
                                for (int y = minY; y <= maxY; y++)
                                {
                                    double w1 = ((v2.y - v3.y) * (x - v3.x) + (v3.x - v2.x) * (y - v3.y)) /
                                                ((v2.y - v3.y) * (v1.x - v3.x) + (v3.x - v2.x) * (v1.y - v3.y));
                                    double w2 = ((v3.y - v1.y) * (x - v3.x) + (v1.x - v3.x) * (y - v3.y)) /
                                                ((v2.y - v3.y) * (v1.x - v3.x) + (v3.x - v2.x) * (v1.y - v3.y));
                                    double w3 = 1 - w1 - w2;

                                    if (w1 >= 0 && w2 >= 0 && w3 >= 0)
                                    {
                                        double z = w1 * v1.z + w2 * v2.z + w3 * v3.z;

                                        if (z < zBuffer[x][y])
                                        {
                                            zBuffer[x][y] = z;
                                            
                                            // calculate color based on z-buffer depth
                                            float intensity = (float) (1 - (z / (camera.getViewDistance()/6)));
                                            intensity = Math.max(0f, Math.min(1.0f, intensity));
                                            Color color = new Color(intensity, intensity, intensity);
                                            
                                            colorBuffer[x][y] = color;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // draw the color buffer to the display
        for (int x = 0; x < width; x++)
        {
            for (int y = 0; y < height; y++)
            {
                display.getBitmap().setPixel(x, y, colorBuffer[x][y]);
            }
        }
        redraw();
    }
 
    public void rendertex(Display display) // renderer with textures
    {
        int width = display.getWidth();
        int height = display.getHeight();
        
        for (int i = 0; i < width; i++) {
            System.arraycopy(clearZ, 0, zBuffer[i], 0, height);
            System.arraycopy(clearColor, 0, colorBuffer[i], 0, height);
        }

        for (int i = 0; i < objects.size(); i++)
        {
            Object obj = objects.get(i);
            if (obj instanceof Mesh)
            {
                Mesh mesh = (Mesh) obj;
                List<Face> faces = mesh.faces();
                for (int j = 0; j < faces.size(); j++)
                {
                    Face face = faces.get(j);
                    if (camera != null)
                    {
                        Optional<Vertex> proj1 = camera.project(face.vertex1);
                        Optional<Vertex> proj2 = camera.project(face.vertex2);
                        Optional<Vertex> proj3 = camera.project(face.vertex3);

                        if (proj1.isPresent() && proj2.isPresent() && proj3.isPresent())
                        {
                            renderTexturedTriangle(display, 
                                proj1.get(), proj2.get(), proj3.get(),
                                face.u1, face.v1,
                                face.u2, face.v2,
                                face.u3, face.v3,
                                face.texture,
                                zBuffer, colorBuffer);
                        }
                    }
                }
            }
        }
        for (int x = 0; x < width; x++)
        {
            for (int y = 0; y < height; y++)
            {
                display.getBitmap().setPixel(x, y, colorBuffer[x][y]);
            }
        }
        redraw();
    }
    
    private void renderTexturedTriangle(Display display,
    		Vertex v1, Vertex v2, Vertex v3,
            double u1, double v1tex, 
            double u2, double v2tex, 
            double u3, double v3tex,
            BufferedImage texture, double[][] zBuffer, Color[][] colorBuffer)
	{
	if (texture == null) return;
	
	int width = display.getWidth();
	int height = display.getHeight();
	
	int minX = (int) Math.max(0, Math.min(v1.x, Math.min(v2.x, v3.x)));
	int maxX = (int) Math.min(width - 1, Math.max(v1.x, Math.max(v2.x, v3.x)));
	int minY = (int) Math.max(0, Math.min(v1.y, Math.min(v2.y, v3.y)));
	int maxY = (int) Math.min(height - 1, Math.max(v1.y, Math.max(v2.y, v3.y)));
	
	// premultiply texture coordinates
	double w1_z = 1.0 / v1.z;
	double w2_z = 1.0 / v2.z;
	double w3_z = 1.0 / v3.z;
	
	double u1_p = u1 * w1_z;
	double v1_p = v1tex * w1_z;
	double u2_p = u2 * w2_z;
	double v2_p = v2tex * w2_z;
	double u3_p = u3 * w3_z;
	double v3_p = v3tex * w3_z;
	
		for (int x = minX; x <= maxX; x++)
		{
			for (int y = minY; y <= maxY; y++)
			{
				double w1 = ((v2.y - v3.y) * (x - v3.x) + (v3.x - v2.x) * (y - v3.y)) /
				 ((v2.y - v3.y) * (v1.x - v3.x) + (v3.x - v2.x) * (v1.y - v3.y));
				double w2 = ((v3.y - v1.y) * (x - v3.x) + (v1.x - v3.x) * (y - v3.y)) /
				 ((v2.y - v3.y) * (v1.x - v3.x) + (v3.x - v2.x) * (v1.y - v3.y));
				double w3 = 1 - w1 - w2;
				
				if (w1 >= 0 && w2 >= 0 && w3 >= 0)
				{
					// interpolate z
					double z = 1.0 / (w1 * w1_z + w2 * w2_z + w3 * w3_z);
				
				if (z < zBuffer[x][y])
				{
					// texture interpolation
					double u = (w1 * u1_p + w2 * u2_p + w3 * u3_p) * z;
					double v = (w1 * v1_p + w2 * v2_p + w3 * v3_p) * z;
					
					int tx = (int) (u * (texture.getWidth() - 1));
					int ty = (int) (v * (texture.getHeight() - 1));
					
					// clamp texture
					tx = Math.max(0, Math.min(tx, texture.getWidth() - 1));
					ty = Math.max(0, Math.min(ty, texture.getHeight() - 1));
					
					Color textureColor = new Color(texture.getRGB(tx, ty));
					colorBuffer[x][y] = textureColor;
					zBuffer[x][y] = z;
					}
				}
			}
		}
	}
    
    public void renderwire(Display display) // wireframe rendering
    {
        int width = display.getWidth();
        int height = display.getHeight();

        // Clear screen
        for (int x = 0; x < width; x++)
        {
            for (int y = 0; y < height; y++)
            {
                display.getBitmap().setPixel(x, y, Color.BLACK);
            }
        }

        for (int i = 0; i < objects.size(); i++)
        {
            Object obj = objects.get(i);
            if (obj instanceof Mesh)
            {
                Mesh mesh = (Mesh) obj;
                List<Face> faces = mesh.faces();
                for (int j = 0; j < faces.size(); j++)
                {
                    Face face = faces.get(j);
                    if (camera != null)
                    {
                        List<Vertex> projectedVertices = new ArrayList<>();
                        List<Vertex> vertices = face.getVertices();
                        for (int k = 0; k < vertices.size(); k++)
                        {
                            Optional<Vertex> projectedVertex = camera.project(vertices.get(k));
                            if (projectedVertex.isPresent())
                            {
                                projectedVertices.add(projectedVertex.get());
                            }
                        }

                        if (projectedVertices.size() == 3)
                        {

                            display.getBitmap().drawPolygon(projectedVertices, false, Color.WHITE);
                        }
                    }
                }
            }
        }
        redraw();
    }

    public void renderlight(Display display)
    {
        int width = display.getWidth();
        int height = display.getHeight();
        
        for (int i = 0; i < width; i++)
        {
            System.arraycopy(clearZ, 0, zBuffer[i], 0, height);
            System.arraycopy(clearColor, 0, colorBuffer[i], 0, height);
        }

        for (int i = 0; i < objects.size(); i++)
        {
            Object obj = objects.get(i);
            if (obj instanceof Mesh)
            {
                Mesh mesh = (Mesh) obj;
                List<Face> faces = mesh.faces();
                for (int j = 0; j < faces.size(); j++)
                {
                    Face face = faces.get(j);
                    if (camera != null)
                    {
                        Optional<Vertex> proj1 = camera.project(face.vertex1);
                        Optional<Vertex> proj2 = camera.project(face.vertex2);
                        Optional<Vertex> proj3 = camera.project(face.vertex3);

                        if (proj1.isPresent() && proj2.isPresent() && proj3.isPresent())
                        {
                        	if (face.texture == null) return;
                        	
                        	Vertex v1 = proj1.get();
                        	Vertex v2 = proj2.get();
                        	Vertex v3 = proj3.get();
                        	
                        	int minX = (int) Math.max(0, Math.min(v1.x, Math.min(v2.x, v3.x)));
                        	int maxX = (int) Math.min(width - 1, Math.max(v1.x, Math.max(v2.x, v3.x)));
                        	int minY = (int) Math.max(0, Math.min(v1.y, Math.min(v2.y, v3.y)));
                        	int maxY = (int) Math.min(height - 1, Math.max(v1.y, Math.max(v2.y, v3.y)));
                        	
                        	// premultiply texture coordinates
                        	double w1_z = 1.0 / v1.z;
                        	double w2_z = 1.0 / v2.z;
                        	double w3_z = 1.0 / v3.z;
                        	
                        	double u1_p = face.u1 * w1_z;
                        	double v1_p = face.v1 * w1_z;
                        	double u2_p = face.u2 * w2_z;
                        	double v2_p = face.v2 * w2_z;
                        	double u3_p = face.u3 * w3_z;
                        	double v3_p = face.v3 * w3_z;
                        	
                        	for (int x = minX; x <= maxX; x++)
                        	{
                        		for (int y = minY; y <= maxY; y++)
                        		{
                        			double w1 = ((v2.y - v3.y) * (x - v3.x) + (v3.x - v2.x) * (y - v3.y)) /
                        				 ((v2.y - v3.y) * (v1.x - v3.x) + (v3.x - v2.x) * (v1.y - v3.y));
                        			double w2 = ((v3.y - v1.y) * (x - v3.x) + (v1.x - v3.x) * (y - v3.y)) /
                        				 ((v2.y - v3.y) * (v1.x - v3.x) + (v3.x - v2.x) * (v1.y - v3.y));
                        			double w3 = 1 - w1 - w2;
                        			
                        			double intR = 0;
                        			double intG = 0;
                        			double intB = 0;
                        			
                        			if (w1 >= 0 && w2 >= 0 && w3 >= 0)
                        			{
                        				// get world space position of pixel
                        				double posX = w1 * face.vertex1.x + w2 * face.vertex2.x + w3 * face.vertex3.x;
                        				double posY = w1 * face.vertex1.y + w2 * face.vertex2.y + w3 * face.vertex3.y;
                        				double posZ = w1 * face.vertex1.z + w2 * face.vertex2.z + w3 * face.vertex3.z;
                        				Vertex pixPos = new Vertex(posX, posY, posZ);
                        				
                        				// distance from lights
                        				for(int li = 0; li < this.lights.size(); li++)
                        				{
                        					PointLight light = this.lights.get(li);
                        					
                        					intR += light.color.getRed()*light.getIntensityAt(pixPos);
                        					intG += light.color.getGreen()*light.getIntensityAt(pixPos);
                        					intB += light.color.getBlue()*light.getIntensityAt(pixPos);
                        				}
                        				
                        				// Interpolate z
                        				double z = 1.0 / (w1 * w1_z + w2 * w2_z + w3 * w3_z);
                        				
                        				if (z < zBuffer[x][y])
                        				{
                        					// texture interpolation
                        					double u = (w1 * u1_p + w2 * u2_p + w3 * u3_p) * z;
                        					double v = (w1 * v1_p + w2 * v2_p + w3 * v3_p) * z;
                        					
                        					int tx = (int) (u * (face.texture.getWidth() - 1));
                        					int ty = (int) (v * (face.texture.getHeight() - 1));
                        					
                        					// clamp texture
                        					tx = Math.max(0, Math.min(tx, face.texture.getWidth() - 1));
                        					ty = Math.max(0, Math.min(ty, face.texture.getHeight() - 1));
                        					
                        					Color textureColor = new Color(face.texture.getRGB(tx, ty));

                        					int r = (int)(textureColor.getRed() * intR);
                        					int g = (int)(textureColor.getGreen() * intG);
                        					int b = (int)(textureColor.getBlue() * intB);

                        					r = Math.max(0, Math.min(r, 255));
                        					g = Math.max(0, Math.min(g, 255));
                        					b = Math.max(0, Math.min(b, 255));
                        					
                        					textureColor = new Color(r,g,b);
                        				
                        					colorBuffer[x][y] = textureColor;
                        					zBuffer[x][y] = z;
                        				}
                        			}
                        		}
                        	}
                        }
                    }
                }
            }
        }
        for (int x = 0; x < width; x++)
        {
            for (int y = 0; y < height; y++)
            {
                display.getBitmap().setPixel(x, y, colorBuffer[x][y]);
            }
        }
        redraw();
    }
}

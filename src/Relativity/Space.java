package Relativity;
import Base.*;
import Scene.Scene;

public class Space extends Mesh
{
    private double density;
    private double size;
    private Vertex[][] gridPoints;

    public Space(double size, double density)
    {
        super();
        this.size = size;
        this.density = density;
        generate();
    }
    public void reset()
    {
        for (int i = 0; i < gridPoints.length; i++)
        {
            for (int j = 0; j < gridPoints[0].length; j++)
            {
                gridPoints[i][j].y = 0;
            }
        }
    }
    public void generate()
    {
        int gridSize = (int)(size / density);
        gridPoints = new Vertex[gridSize + 1][gridSize + 1];
        
        // vertices
        for(int i = 0; i <= gridSize; i++) {
            for(int j = 0; j <= gridSize; j++) {
                double x = (i * density) - (size / 2);
                double z = (j * density) - (size / 2);
                Vertex v = new Vertex(x, 0, z);
                vertices.add(v);
                gridPoints[i][j] = v;
            }
        }

        // faces (triangles)
        for(int i = 0; i < gridSize; i++)
        {
            for(int j = 0; j < gridSize; j++)
            {
                Vertex v1 = gridPoints[i][j];
                Vertex v2 = gridPoints[i + 1][j];
                Vertex v3 = gridPoints[i][j + 1];
                Vertex v4 = gridPoints[i + 1][j + 1];

                Face f1 = new Face(v1, v2, v3);
                Face f2 = new Face(v2, v4, v3);
                faces.add(f1);
                faces.add(f2);
            }
        }
    }

    public void deform(RelativeObject obj, Scene scene)
    {
        Vertex objectPos = obj.position();
        double mass = obj.getMass();
        double G = 6.67430e-11; // gravitational constant
        
        // reset y coordinates to 0 before applying deformations
        if(obj == scene.objects.get(0))
        {
            for (int i = 0; i < gridPoints.length; i++)
            {
                for (int j = 0; j < gridPoints[0].length; j++)
                {
                    gridPoints[i][j].y = 0;
                }
            }
        }
        
        // for each grid point in space
        for (int i = 0; i < gridPoints.length; i++)
        {
            for (int j = 0; j < gridPoints[0].length; j++)
            {
                Vertex gridPoint = gridPoints[i][j];
                
                // calculate distance between object and grid point
                double dx = gridPoint.x - objectPos.x;
                double dz = gridPoint.z - objectPos.z;
                double distance = Math.sqrt(dx*dx + dz*dz);
                
                if (distance < 0.1) distance = 0.1;
                
                // calculate gravitational deformation
                double deformation = -(G * mass) / (distance);
                
                // scale the effect for visualization
                deformation *= 500000; // scaling
                
                // add deformation to y coordinate
                gridPoint.y += deformation;
            }
        }
    }
}
package Relativity;
import Base.*;

public class RelativeObject extends Mesh
{
    private double mass;
    private double diameter;
    private double influenceRadius;

    public RelativeObject(double mass, double diameter)
    {
        super();
        this.mass = mass;
        this.diameter = diameter;
        this.influenceRadius = diameter * diameter;
        generateSphere();
    }

    public double getMass()
    {
        return mass;
    }

    public double getDiameter()
    {
        return diameter;
    }

    public double getInfluenceRadius()
    {
        return influenceRadius;
    }
    
    private void generateSphere() {
        int segments = 16; // horizontal segments
        int rings = 16;    // vertical rings
        double radius = diameter;

        // vertices
        for (int ring = 0; ring <= rings; ring++)
        {
            double phi = Math.PI * ring / rings;
            for (int segment = 0; segment <= segments; segment++)
            {
                double theta = 2 * Math.PI * segment / segments;
                
                double x = radius * Math.sin(phi) * Math.cos(theta);
                double y = radius * Math.cos(phi);
                double z = radius * Math.sin(phi) * Math.sin(theta);
                
                vertices.add(new Vertex(x, y, z));
            }
        }

        // edges
        for (int ring = 0; ring < rings; ring++)
        {
            for (int segment = 0; segment < segments; segment++)
            {
                int current = ring * (segments + 1) + segment;
                int next = current + segments + 1;

                // horizontal edges
                edges.add(new Edge(vertices.get(current), vertices.get(current + 1)));
                // vertical edges
                edges.add(new Edge(vertices.get(current), vertices.get(next)));
            }
        }

        // generate faces
        for (int ring = 0; ring < rings; ring++)
        {
            for (int segment = 0; segment < segments; segment++)
            {
                int current = ring * (segments + 1) + segment;
                int next = current + segments + 1;

                // calculate uv coordinates
                double u1 = (double) segment / segments;
                double u2 = (double) (segment + 1) / segments;
                double v1 = (double) ring / rings;
                double v2 = (double) (ring + 1) / rings;

                // create two triangular faces for each quad
                Face triangle1 = new Face(
                    vertices.get(current),
                    vertices.get(current + 1),
                    vertices.get(next)
                );
                triangle1.setUVCoordinates(
                    u1, v1,
                    u2, v1,
                    u1, v2
                );
                
                Face triangle2 = new Face(
                    vertices.get(current + 1),
                    vertices.get(next + 1),
                    vertices.get(next)
                );
                triangle2.setUVCoordinates(
                    u2, v1,
                    u2, v2,
                    u1, v2
                );

                faces.add(triangle1);
                faces.add(triangle2);
            }
        }
    }


}
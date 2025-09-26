package SpaceGameDemoResources;

import Base.*;

public class DestructibleAsteroid extends Mesh
{
	double size;
	public DestructibleAsteroid(double size, double x, double y, double z)
	{
		this.size = size;
		double halfSize = size / 2;

	    vertices.add(new Vertex(-halfSize, -halfSize, -halfSize));
	    vertices.add(new Vertex(halfSize, -halfSize, -halfSize));
	    vertices.add(new Vertex(halfSize, halfSize, -halfSize));
	    vertices.add(new Vertex(-halfSize, halfSize, -halfSize));
	    vertices.add(new Vertex(-halfSize, -halfSize, halfSize));
	    vertices.add(new Vertex(halfSize, -halfSize, halfSize));
	    vertices.add(new Vertex(halfSize, halfSize, halfSize));
	    vertices.add(new Vertex(-halfSize, halfSize, halfSize));

	    edges.add(new Edge(vertices.get(0), vertices.get(1)));
	    edges.add(new Edge(vertices.get(1), vertices.get(2)));
	    edges.add(new Edge(vertices.get(2), vertices.get(3)));
	    edges.add(new Edge(vertices.get(3), vertices.get(0)));
	    edges.add(new Edge(vertices.get(4), vertices.get(5)));
	    edges.add(new Edge(vertices.get(5), vertices.get(6)));
	    edges.add(new Edge(vertices.get(6), vertices.get(7)));
	    edges.add(new Edge(vertices.get(7), vertices.get(4)));
	    edges.add(new Edge(vertices.get(0), vertices.get(4)));
	    edges.add(new Edge(vertices.get(1), vertices.get(5)));
	    edges.add(new Edge(vertices.get(2), vertices.get(6)));
	    edges.add(new Edge(vertices.get(3), vertices.get(7)));

	    faces.add(new Face(vertices.get(0), vertices.get(1), vertices.get(2)));
	    faces.add(new Face(vertices.get(0), vertices.get(2), vertices.get(3)));

	    faces.add(new Face(vertices.get(5), vertices.get(4), vertices.get(7)));
	    faces.add(new Face(vertices.get(5), vertices.get(7), vertices.get(6)));

	    faces.add(new Face(vertices.get(4), vertices.get(0), vertices.get(3)));
	    faces.add(new Face(vertices.get(4), vertices.get(3), vertices.get(7)));

	    faces.add(new Face(vertices.get(1), vertices.get(5), vertices.get(6)));
	    faces.add(new Face(vertices.get(1), vertices.get(6), vertices.get(2)));

	    faces.add(new Face(vertices.get(3), vertices.get(2), vertices.get(6)));
	    faces.add(new Face(vertices.get(3), vertices.get(6), vertices.get(7)));

	    faces.add(new Face(vertices.get(4), vertices.get(5), vertices.get(1)));
	    faces.add(new Face(vertices.get(4), vertices.get(1), vertices.get(0)));

	    super.move(x, y, z);
	    super.scale(size, size, size);
	}
	
    public boolean GotHit(Projectile proj) // simplified collision
    {
    	if(proj.position().x <  this.position().x + size && 
    			proj.position().x >  this.position().x - size &&
    			proj.position().y <  this.position().y + size &&
				proj.position().y >  this.position().y - size &&
				proj.position().z >  this.position().z - size &&
				proj.position().z <  this.position().z + size)
    	{
    		return true;
    	}
    	else
    	{
    		return false;
    	}
    }
}

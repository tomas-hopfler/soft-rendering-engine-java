package SpaceGameDemoResources;

import Base.*;

public class Projectile extends Mesh
{
	public Projectile(double size, double x, double y, double z)
	{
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
}

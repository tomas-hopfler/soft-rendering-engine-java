package Objects;
import Base.*;

public class Cube extends Mesh
{
    public Cube(double size, double x, double y, double z)
    {
        double halfSize = size / 2;

        // create vertices
        vertices.add(new Vertex(-halfSize, -halfSize, -halfSize)); // 0
        vertices.add(new Vertex(halfSize, -halfSize, -halfSize));  // 1
        vertices.add(new Vertex(halfSize, halfSize, -halfSize));   // 2
        vertices.add(new Vertex(-halfSize, halfSize, -halfSize));  // 3
        vertices.add(new Vertex(-halfSize, -halfSize, halfSize));  // 4
        vertices.add(new Vertex(halfSize, -halfSize, halfSize));   // 5
        vertices.add(new Vertex(halfSize, halfSize, halfSize));    // 6
        vertices.add(new Vertex(-halfSize, halfSize, halfSize));   // 7

        // create edges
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

        // front face
        Face frontFace1 = new Face(vertices.get(0), vertices.get(1), vertices.get(2));
        frontFace1.setUVCoordinates(0.0, 1.0, 1.0, 1.0, 1.0, 0.0);
        Face frontFace2 = new Face(vertices.get(0), vertices.get(2), vertices.get(3));
        frontFace2.setUVCoordinates(0.0, 1.0, 1.0, 0.0, 0.0, 0.0);
        faces.add(frontFace1);
        faces.add(frontFace2);

        // back face
        Face backFace1 = new Face(vertices.get(5), vertices.get(4), vertices.get(7));
        backFace1.setUVCoordinates(0.0, 1.0, 1.0, 1.0, 1.0, 0.0);
        Face backFace2 = new Face(vertices.get(5), vertices.get(7), vertices.get(6));
        backFace2.setUVCoordinates(0.0, 1.0, 1.0, 0.0, 0.0, 0.0);
        faces.add(backFace1);
        faces.add(backFace2);

        // left face
        Face leftFace1 = new Face(vertices.get(4), vertices.get(0), vertices.get(3));
        leftFace1.setUVCoordinates(0.0, 1.0, 1.0, 1.0, 1.0, 0.0);
        Face leftFace2 = new Face(vertices.get(4), vertices.get(3), vertices.get(7));
        leftFace2.setUVCoordinates(0.0, 1.0, 1.0, 0.0, 0.0, 0.0);
        faces.add(leftFace1);
        faces.add(leftFace2);

        // right face
        Face rightFace1 = new Face(vertices.get(1), vertices.get(5), vertices.get(6));
        rightFace1.setUVCoordinates(0.0, 1.0, 1.0, 1.0, 1.0, 0.0);
        Face rightFace2 = new Face(vertices.get(1), vertices.get(6), vertices.get(2));
        rightFace2.setUVCoordinates(0.0, 1.0, 1.0, 0.0, 0.0, 0.0);
        faces.add(rightFace1);
        faces.add(rightFace2);

        // top face
        Face topFace1 = new Face(vertices.get(3), vertices.get(2), vertices.get(6));
        topFace1.setUVCoordinates(0.0, 1.0, 1.0, 1.0, 1.0, 0.0);
        Face topFace2 = new Face(vertices.get(3), vertices.get(6), vertices.get(7));
        topFace2.setUVCoordinates(0.0, 1.0, 1.0, 0.0, 0.0, 0.0);
        faces.add(topFace1);
        faces.add(topFace2);

        // bottom face
        Face bottomFace1 = new Face(vertices.get(4), vertices.get(5), vertices.get(1));
        bottomFace1.setUVCoordinates(0.0, 1.0, 1.0, 1.0, 1.0, 0.0);
        Face bottomFace2 = new Face(vertices.get(4), vertices.get(1), vertices.get(0));
        bottomFace2.setUVCoordinates(0.0, 1.0, 1.0, 0.0, 0.0, 0.0);
        faces.add(bottomFace1);
        faces.add(bottomFace2);

        super.move(x, y, z);
        super.scale(size, size, size);
    }
}
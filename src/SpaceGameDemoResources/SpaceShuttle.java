package SpaceGameDemoResources;
import Base.*;

public class SpaceShuttle extends Mesh
{
    public SpaceShuttle(float size, float x, float y, float z)
    {
        float length = size;
        float width = size * 0.6f;
        float height = size * 0.4f;

        // body
        vertices.add(new Vertex(-width/2, -height/2, -length/2));     // 0
        vertices.add(new Vertex(width/2, -height/2, -length/2));      // 1
        vertices.add(new Vertex(width/2, height/2, -length/2));       // 2
        vertices.add(new Vertex(-width/2, height/2, -length/2));      // 3
        vertices.add(new Vertex(-width/2, -height/2, length/2));      // 4
        vertices.add(new Vertex(width/2, -height/2, length/2));       // 5
        vertices.add(new Vertex(width/2, height/2, length/2));        // 6
        vertices.add(new Vertex(-width/2, height/2, length/2));       // 7

        // nose
        vertices.add(new Vertex(0, 0, -length*0.7f));                 // 8

        // main Wings
        vertices.add(new Vertex(-width, -height/2, 0));               // 9
        vertices.add(new Vertex(width, -height/2, 0));                // 10
        vertices.add(new Vertex(-width, -height/2, length/2));        // 11
        vertices.add(new Vertex(width, -height/2, length/2));         // 12

        // vertical Stabilizer
        vertices.add(new Vertex(0, height*1.5f, length/3));           // 13
        vertices.add(new Vertex(0, height*1.5f, length/2));           // 14

        // tail Wings
        vertices.add(new Vertex(-width/2, 0, length/2));              // 15
        vertices.add(new Vertex(width/2, 0, length/2));               // 16
        vertices.add(new Vertex(-width/3, 0, length*0.7f));           // 17
        vertices.add(new Vertex(width/3, 0, length*0.7f));            // 18

        // body
        addQuad(0, 1, 2, 3);
        addQuad(5, 4, 7, 6);
        addQuad(4, 0, 3, 7);
        addQuad(1, 5, 6, 2);
        addQuad(3, 2, 6, 7);
        addQuad(4, 5, 1, 0);

        // nose
        addTriangle(0, 8, 1);
        addTriangle(1, 8, 2);
        addTriangle(2, 8, 3);
        addTriangle(3, 8, 0);

        // main Wings
        addQuad(9, 0, 4, 11);
        addQuad(1, 10, 12, 5);
        addTriangle(9, 11, 4);
        addTriangle(10, 12, 5);

        // vertical Stabilizer
        addQuad(6, 7, 14, 13);
        addTriangle(2, 13, 3);
        addTriangle(3, 13, 7);
        addTriangle(6, 13, 2);
        addTriangle(7, 13, 6);

        // tail Wings
        addQuad(15, 17, 18, 16);
        addTriangle(4, 15, 17);
        addTriangle(5, 18, 16);
        addTriangle(4, 17, 7);
        addTriangle(5, 16, 6);

        super.move(x, y, z);
        super.scale(size, size, size);
    }

    private void addQuad(int a, int b, int c, int d)
    {
        faces.add(new Face(vertices.get(a), vertices.get(b), vertices.get(c)));
        faces.add(new Face(vertices.get(a), vertices.get(c), vertices.get(d)));
    }

    private void addTriangle(int a, int b, int c)
    {
        faces.add(new Face(vertices.get(a), vertices.get(b), vertices.get(c)));
    }
}
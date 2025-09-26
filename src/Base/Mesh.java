package Base;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

public class Mesh
{
    public ArrayList<Vertex> vertices;
    public ArrayList<Edge> edges;
    public ArrayList<Face> faces;
    private Quaternion rotation;
    
    public Mesh()
    {
        vertices = new ArrayList<>();
        edges = new ArrayList<>();
        faces = new ArrayList<>();
        rotation = Quaternion.identity();
    }
    public void setTexture(BufferedImage texture)
    {
        for(Face face : faces)
        {
            face.setTexture(texture);
        }
    }
    public void rotate(double angleX, double angleY, double angleZ)
    {
        Quaternion rotation = Quaternion.createFromYawPitchRoll(angleY, angleX, angleZ);
        this.rotation = this.rotation.multiply(rotation);

        Vertex center = this.center();

        for (int i = 0; i < vertices.size(); i++)
        {
            Vertex vertex = vertices.get(i);
            Vertex relativePos = Vertex.subtract(vertex, center);
            relativePos = Quaternion.transform(rotation, relativePos);
            vertex.set(Vertex.add(relativePos, center));
        }
    }
    public void rotateAround(Vertex point, double angleX, double angleY, double angleZ)
    {
        Quaternion rotation = Quaternion.createFromYawPitchRoll(angleY, angleX, angleZ);
        this.rotation = this.rotation.multiply(rotation);

        for (int i = 0; i < vertices.size(); i++)
        {
            Vertex vertex = vertices.get(i);
            Vertex relativePos = Vertex.subtract(vertex, point);
            relativePos = Quaternion.transform(rotation, relativePos);
            vertex.set(Vertex.add(relativePos, point));
        }
    }
    public void scale(double x, double y, double z)
    {
        Vertex center = center();
        for (Vertex vertex : vertices)
        {
            vertex.scale(x, y, z);
        }
        this.setPosition(center);
    }
    public void setRotation(double angleX, double angleY, double angleZ)
    {
        Quaternion newRotation = Quaternion.createFromYawPitchRoll(angleY, angleX, angleZ);
        Quaternion rotationDifference = newRotation.multiply(Quaternion.inverse(this.rotation));
        this.rotation = newRotation;

        Vertex center = this.center();

        for (Vertex vertex : vertices)
        {
            Vertex relativePos = Vertex.subtract(vertex, center);
            relativePos = Quaternion.transform(rotationDifference, relativePos);
            vertex.set(Vertex.add(relativePos, center));
        }
    }
    public void setPosition(Vertex newPosition)
    {
        Vertex currentCenter = center();
        Vertex displacement = Vertex.subtract(newPosition, currentCenter);

        for (Vertex vertex : vertices)
        {
            vertex.set(Vertex.add(vertex, displacement));
        }
    }
    public void move(double dx, double dy, double dz)
    {
        Vertex movement = new Vertex(dx, dy, dz);
        Vertex rotatedMovement = Quaternion.transform(rotation, movement);

        for (Vertex vertex : vertices)
        {
            vertex.set(Vertex.add(vertex, rotatedMovement));
        }
    }
    public Vertex center()
    {
        if (vertices.isEmpty())
        {
            return new Vertex(0, 0, 0);
        }

        Vertex sum = new Vertex(0, 0, 0);
        for (Vertex vertex : vertices)
        {
            sum = Vertex.add(sum, vertex);
        }
        return Vertex.divide(sum, vertices.size());
    }
    public Vertex position()
    {
        if (vertices.isEmpty())
        {
            return new Vertex(0, 0, 0);
        }

        Vertex sum = new Vertex(0, 0, 0);
        for (Vertex vertex : vertices)
        {
            sum = Vertex.add(sum, vertex);
        }
        return Vertex.divide(sum, vertices.size());
    }
    public List<Edge> getEdges()
    {
        List<Edge> allEdges = new ArrayList<>();
        for (Face face : faces)
        {
             List<Edge> edges = face.getEdges();
             for(Edge edge : edges)
             {
            	  allEdges.add(edge);
             }
        }
        return allEdges;
    }
    
    public ArrayList<Vertex> vertices()
    {
        return vertices;
    }
    public ArrayList<Face> faces()
    {
        return faces;
    }
    public Quaternion rotation()
    {
        return rotation;
    }
}
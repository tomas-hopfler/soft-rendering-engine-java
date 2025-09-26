package Base;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.imageio.ImageIO;

public class Face
{
    public Vertex vertex1, vertex2, vertex3;
    public double u1 = 1, v1 = 1, u2 = 1, v2 = 1, u3 = 1, v3 = 1;
    public BufferedImage texture;

    public Face(Vertex vertex1, Vertex vertex2, Vertex vertex3)
    {
        this.vertex1 = vertex1;
        this.vertex2 = vertex2;
        this.vertex3 = vertex3;
        setTexture(null);
    }
    public Vertex getV1() { return vertex1; }
    public Vertex getV2() { return vertex2; }
    public Vertex getV3() { return vertex3; }
    public void setUVCoordinates(double u1, double v1, double u2, double v2, double u3, double v3)
    {
        this.u1 = u1;
        this.v1 = v1;
        this.u2 = u2;
        this.v2 = v2;
        this.u3 = u3;
        this.v3 = v3;
    }
    public void setTexture(BufferedImage texture)
    {
    	if(texture != null)
        {
    		this.texture = texture;
        }
    	else
    	{
    		Color missingTexturePink = new Color(255, 0, 255);
    		BufferedImage magentaTexture = new BufferedImage(1, 1, BufferedImage.TYPE_INT_RGB);
            magentaTexture.setRGB(0, 0, missingTexturePink.getRGB());
            this.texture = magentaTexture;
    	}
    }
	public static BufferedImage loadTexture(String path)
	{
	    try
	    {
	        return ImageIO.read(new File(path));
	    }
	    catch (IOException e)
	    {
	        e.printStackTrace();
	        return null;
	    }
	}
    public Vertex normal()
    {
        Vertex edge1 = Vertex.subtract(vertex2, vertex1);
        Vertex edge2 = Vertex.subtract(vertex3, vertex1);
        return edge1.cross(edge2).normalize();
    }
    public Vertex center()
    {
        return new Vertex(
            (vertex1.x + vertex2.x + vertex3.x) / 3,
            (vertex1.y + vertex2.y + vertex3.y) / 3,
            (vertex1.z + vertex2.z + vertex3.z) / 3
        );
    }
    public List<Edge> getEdges()
    {
        List<Edge> edges = new ArrayList<>();
        edges.add(new Edge(vertex1, vertex2));
        edges.add(new Edge(vertex2, vertex3));
        edges.add(new Edge(vertex3, vertex1));
        return edges;
    }
    public List<Vertex> getVertices()
    {
        List<Vertex> vertices = new ArrayList<>();
        vertices.add(vertex1);
        vertices.add(vertex2);
        vertices.add(vertex3);
        return vertices;
    }
}
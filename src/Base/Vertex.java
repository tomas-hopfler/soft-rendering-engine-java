package Base;
import java.lang.Math;

public class Vertex
{
    public double x;
    public double y;
    public double z;

    public Vertex(double x, double y, double z)
    {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    public Vertex()
    {
        this.x = 0;
        this.y = 0;
        this.z = 0;
    }
    public void set(Vertex other)
    {
        this.x = other.x;
        this.y = other.y;
        this.z = other.z;
    }
    public void move(double x, double y, double z)
    {
        this.x += x;
        this.y += y;
        this.z += z;
    }
    public void scale(double x, double y, double z)
    {
    	this.x *= x;
    	this.y *= y;
    	this.z *= z;
    }
    public void rotateAround(Vertex center, double angleX, double angleY, double angleZ)
    {
    	double radX = Quaternion.degreesToRadians(angleX);
    	double radY = Quaternion.degreesToRadians(angleY);
    	double radZ = Quaternion.degreesToRadians(angleZ);

    	double x = this.x - center.x;
    	double y = this.y - center.y;
    	double z = this.z - center.z;

    	double tempY = y;
        y = (y * Math.cos(radX) - z * Math.sin(radX));
        z = (tempY * Math.sin(radX) + z * Math.cos(radX));

        double tempX = x;
        x = (x * Math.cos(radY) + z * Math.sin(radY));
        z = (-tempX * Math.sin(radY) + z * Math.cos(radY));

        tempX = x;
        x = (x * Math.cos(radZ) - y * Math.sin(radZ));
        y = (tempX * Math.sin(radZ) + y * Math.cos(radZ));

        this.x = x + center.x;
        this.y = y + center.y;
        this.z = z + center.z;
    }
    public static double distance(Vertex point1, Vertex point2)
    {
    	double dx = point2.x - point1.x;
    	double dy = point2.y - point1.y;
    	double dz = point2.z - point1.z;
        return Math.sqrt(dx * dx + dy * dy + dz * dz);
    }
    public static Vertex subtract(Vertex a, Vertex b)
    {
        return new Vertex(a.x - b.x, a.y - b.y, a.z - b.z);
    }
    public static Vertex add(Vertex a, Vertex b)
    {
        return new Vertex(a.x + b.x, a.y + b.y, a.z + b.z);
    }
    public static Vertex multiply(Vertex v, double scalar)
    {
        return new Vertex(v.x * scalar, v.y * scalar, v.z * scalar);
    }
    public static Vertex divide(Vertex v, double scalar)
    {
        return new Vertex(v.x / scalar, v.y / scalar, v.z / scalar);
    }
    public Vertex normalize()
    {
    	double length = length();
        if (length != 0)
        {
            return new Vertex(x / length, y / length, z / length);
        }
        return new Vertex(0, 0, 0);
    }
    public double length()
    {
        return Math.sqrt(x * x + y * y + z * z);
    }
    public Vertex cross(Vertex other)
    {
        return new Vertex(
            y * other.z - z * other.y,
            z * other.x - x * other.z,
            x * other.y - y * other.x
        );
    }
}
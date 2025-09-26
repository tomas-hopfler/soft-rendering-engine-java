package Lights;
import Base.Vertex;
import java.awt.Color;

public class PointLight extends Light
{
    double constant = 1, linear = 0.01, quadratic = 4;

    public PointLight(Vertex position, Color color, double intensity)
    {
        super(position, color, intensity);
    }
    public PointLight()
    {
    	super();
    }	

    @Override
    public double getIntensityAt(Vertex point)
    {
        double distance = Vertex.distance(position, point);
        return intensity / (constant + linear * distance + quadratic * distance * distance);
    }
    public void setPosition(Vertex pos)
    {
    	super.setPosition(pos);
    }
    public void rotateAround(Vertex center, double angleX, double angleY, double angleZ)
    {
    	super.rotateAround(center, angleX, angleY, angleZ);
    }
}

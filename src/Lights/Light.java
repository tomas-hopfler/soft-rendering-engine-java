package Lights;
import java.awt.Color;
import Base.Vertex;

public abstract class Light
{
    public Vertex position;
    public Color color;
    public double intensity;
    
    public Light(Vertex position, Color color, double intensity)
    {
        this.position = position;
        this.color = color;
        this.intensity = intensity;
    }
    public Light()
    {
        this.position = new Vertex();
        this.color = new Color(255,255,255);
        this.intensity = 1;
    }
    public void setPosition(Vertex pos)
    {
    	position = pos;
    }
    public void rotateAround(Vertex center, double angleX, double angleY, double angleZ)
    {
    	position.rotateAround(center, angleX, angleY, angleZ);
    }
    public abstract double getIntensityAt(Vertex point);
}
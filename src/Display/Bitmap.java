package Display;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

import Base.*;
import java.awt.Color;

public class Bitmap
{
    private BufferedImage image;

    public Bitmap(int width, int height)
    {
        image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
    }

    public void setPixel(int x, int y, Color color)
    {
    	if(x < image.getWidth() && y < image.getHeight() && x >= 0 && y >= 0)
    	{
    		image.setRGB(x, y, color.getRGB());
    	}
    }
    public Color getPixel(int x, int y)
    {
        if(x < image.getWidth() && y < image.getHeight() && x >= 0 && y >= 0)
        {
            int rgb = image.getRGB(x, y);
            return new Color(rgb);
        }
        return Color.BLACK;
    }
    
    public void printNumber(int x, int y, int number)
    {
    	int DIGIT_WIDTH = 20;
    	int DIGIT_HEIGHT = 60;
    	int DIGIT_SPACING = 10;
    	
        List<Integer> digits = splitIntoDigits(number);
        
        for (int i = 0; i < digits.size(); i++)
        {
            int digit = digits.get(i);
            int digitX = x + i * (DIGIT_WIDTH + DIGIT_SPACING);
            drawDigit(digitX, y, DIGIT_WIDTH,DIGIT_HEIGHT, digit);
        }
    }

    private List<Integer> splitIntoDigits(int number)
    {
        List<Integer> digits = new ArrayList<>();
        if (number == 0)
        {
            digits.add(0);
        } else {
            while (number > 0)
            {
                digits.add(0, number % 10);
                number /= 10;
            }
        }
        return digits;
    }

    private void drawDigit(int x, int y, int DIGIT_WIDTH, int DIGIT_HEIGHT, int digit)
    {
        switch (digit)
        {
            case 0:
                drawZero(x, y,DIGIT_WIDTH,DIGIT_HEIGHT);
                break;
            case 1:
                drawOne(x, y,DIGIT_WIDTH,DIGIT_HEIGHT);
                break;
            case 2:
                drawTwo(x, y,DIGIT_WIDTH,DIGIT_HEIGHT);
                break;
            case 3:
                drawThree(x, y,DIGIT_WIDTH,DIGIT_HEIGHT);
                break;
            case 4:
                drawFour(x, y,DIGIT_WIDTH,DIGIT_HEIGHT);
                break;
            case 5:
                drawFive(x, y,DIGIT_WIDTH,DIGIT_HEIGHT);
                break;
            case 6:
                drawSix(x, y,DIGIT_WIDTH,DIGIT_HEIGHT);
                break;
            case 7:
                drawSeven(x, y,DIGIT_WIDTH,DIGIT_HEIGHT);
                break;
            case 8:
                drawEight(x, y,DIGIT_WIDTH,DIGIT_HEIGHT);
                break;
            case 9:
                drawNine(x, y,DIGIT_WIDTH,DIGIT_HEIGHT);
                break;
        }
    }

    private void drawZero(int x, int y, int DIGIT_WIDTH, int DIGIT_HEIGHT)
    {
        drawLine(x, y, x + DIGIT_WIDTH, y, Color.white);
        drawLine(x + DIGIT_WIDTH, y, x + DIGIT_WIDTH, y + DIGIT_HEIGHT, Color.white);
        drawLine(x + DIGIT_WIDTH, y + DIGIT_HEIGHT, x, y + DIGIT_HEIGHT, Color.white);
        drawLine(x, y + DIGIT_HEIGHT, x, y, Color.white);
    }
    private void drawOne(int x, int y, int DIGIT_WIDTH, int DIGIT_HEIGHT)
    {
        drawLine(x + DIGIT_WIDTH, y, x + DIGIT_WIDTH, y + DIGIT_HEIGHT, Color.white);
    }

    private void drawTwo(int x, int y, int DIGIT_WIDTH, int DIGIT_HEIGHT)
    {
        drawLine(x, y, x + DIGIT_WIDTH, y, Color.white);
        drawLine(x + DIGIT_WIDTH, y, x + DIGIT_WIDTH, y + DIGIT_HEIGHT / 2, Color.white);
        drawLine(x + DIGIT_WIDTH, y + DIGIT_HEIGHT / 2, x, y + DIGIT_HEIGHT / 2, Color.white);
        drawLine(x, y + DIGIT_HEIGHT / 2, x, y + DIGIT_HEIGHT, Color.white);
        drawLine(x, y + DIGIT_HEIGHT, x + DIGIT_WIDTH, y + DIGIT_HEIGHT, Color.white);
    }

    private void drawThree(int x, int y, int DIGIT_WIDTH, int DIGIT_HEIGHT)
    {
        drawLine(x, y, x + DIGIT_WIDTH, y, Color.white);
        drawLine(x + DIGIT_WIDTH, y, x + DIGIT_WIDTH, y + DIGIT_HEIGHT, Color.white);
        drawLine(x, y + DIGIT_HEIGHT, x + DIGIT_WIDTH, y + DIGIT_HEIGHT, Color.white);
        drawLine(x, y + DIGIT_HEIGHT / 2, x + DIGIT_WIDTH, y + DIGIT_HEIGHT / 2, Color.white);
    }

    private void drawFour(int x, int y, int DIGIT_WIDTH, int DIGIT_HEIGHT)
    {
        drawLine(x, y, x, y + DIGIT_HEIGHT / 2, Color.white);
        drawLine(x, y + DIGIT_HEIGHT / 2, x + DIGIT_WIDTH, y + DIGIT_HEIGHT / 2, Color.white);
        drawLine(x + DIGIT_WIDTH, y, x + DIGIT_WIDTH, y + DIGIT_HEIGHT, Color.white);
    }

    private void drawFive(int x, int y, int DIGIT_WIDTH, int DIGIT_HEIGHT)
    {
        drawLine(x + DIGIT_WIDTH, y, x, y, Color.white);
        drawLine(x, y, x, y + DIGIT_HEIGHT / 2, Color.white);
        drawLine(x, y + DIGIT_HEIGHT / 2, x + DIGIT_WIDTH, y + DIGIT_HEIGHT / 2, Color.white);
        drawLine(x + DIGIT_WIDTH, y + DIGIT_HEIGHT / 2, x + DIGIT_WIDTH, y + DIGIT_HEIGHT, Color.white);
        drawLine(x + DIGIT_WIDTH, y + DIGIT_HEIGHT, x, y + DIGIT_HEIGHT, Color.white);
    }

    private void drawSix(int x, int y, int DIGIT_WIDTH, int DIGIT_HEIGHT)
    {
        drawLine(x + DIGIT_WIDTH, y, x, y, Color.white);
        drawLine(x, y, x, y + DIGIT_HEIGHT, Color.white);
        drawLine(x, y + DIGIT_HEIGHT, x + DIGIT_WIDTH, y + DIGIT_HEIGHT, Color.white);
        drawLine(x + DIGIT_WIDTH, y + DIGIT_HEIGHT, x + DIGIT_WIDTH, y + DIGIT_HEIGHT / 2, Color.white);
        drawLine(x + DIGIT_WIDTH, y + DIGIT_HEIGHT / 2, x, y + DIGIT_HEIGHT / 2, Color.white);
    }

    private void drawSeven(int x, int y, int DIGIT_WIDTH, int DIGIT_HEIGHT)
    {
        drawLine(x, y, x + DIGIT_WIDTH, y, Color.white);
        drawLine(x + DIGIT_WIDTH, y, x + DIGIT_WIDTH / 2, y + DIGIT_HEIGHT, Color.white);
    }

    private void drawEight(int x, int y, int DIGIT_WIDTH, int DIGIT_HEIGHT)
    {
        drawLine(x, y, x + DIGIT_WIDTH, y, Color.white);
        drawLine(x + DIGIT_WIDTH, y, x + DIGIT_WIDTH, y + DIGIT_HEIGHT, Color.white);
        drawLine(x + DIGIT_WIDTH, y + DIGIT_HEIGHT, x, y + DIGIT_HEIGHT, Color.white);
        drawLine(x, y + DIGIT_HEIGHT, x, y, Color.white);
        drawLine(x, y + DIGIT_HEIGHT / 2, x + DIGIT_WIDTH, y + DIGIT_HEIGHT / 2, Color.white);
    }

    private void drawNine(int x, int y, int DIGIT_WIDTH, int DIGIT_HEIGHT)
    {
        drawLine(x + DIGIT_WIDTH, y, x, y, Color.white);
        drawLine(x, y, x, y + DIGIT_HEIGHT / 2, Color.white);
        drawLine(x, y + DIGIT_HEIGHT / 2, x + DIGIT_WIDTH, y + DIGIT_HEIGHT / 2, Color.white);
        drawLine(x + DIGIT_WIDTH, y + DIGIT_HEIGHT / 2, x + DIGIT_WIDTH, y, Color.white);
        drawLine(x + DIGIT_WIDTH, y, x + DIGIT_WIDTH, y + DIGIT_HEIGHT, Color.white);
    }
    
    public BufferedImage getImage()
    {
        return image;
    }
    
    public void drawPolygon(List<Vertex> vertices, boolean fill, Color color)
    {
        if (vertices.size() < 3) return;

        int minX = (int) vertices.stream().mapToDouble(v -> v.x).min().orElse(0);
        int maxX = (int) vertices.stream().mapToDouble(v -> v.x).max().orElse(image.getWidth() - 1);
        int minY = (int) vertices.stream().mapToDouble(v -> v.y).min().orElse(0);
        int maxY = (int) vertices.stream().mapToDouble(v -> v.y).max().orElse(image.getHeight() - 1);

        minX = Math.max(0, minX);
        maxX = Math.min(image.getWidth() - 1, maxX);
        minY = Math.max(0, minY);
        maxY = Math.min(image.getHeight() - 1, maxY);

        if(fill)
        {
        	for (int y = minY; y <= maxY; y++)
        	{
        		for (int x = minX; x <= maxX; x++)
        		{
        			if (isPointInPolygon(x, y, vertices))
        			{
        				setPixel(x, y, color);
        			}
        		}
        	}
        }

        for (int i = 0; i < vertices.size(); i++)
        {
            Vertex start = vertices.get(i);
            Vertex end = vertices.get((i + 1) % vertices.size());
            drawLine((int) start.x, (int) start.y, (int) end.x, (int) end.y, color);
        }
    }

    private boolean isPointInPolygon(int x, int y, List<Vertex> vertices)
    {
        boolean inside = false;
        for (int i = 0, j = vertices.size() - 1; i < vertices.size(); j = i++)
        {
        	Vertex vi = vertices.get(i);
        	Vertex vj = vertices.get(j);
            if (((vi.y > y) != (vj.y > y)) &&
                (x < (vj.x - vi.x) * (y - vi.y) / (vj.y - vi.y) + vi.x))
            {
                inside = !inside;
            }
        }
        return inside;
    }

    public void drawLine(int x1, int y1, int x2, int y2, Color color)
    {
        int dx = Math.abs(x2 - x1);
        int dy = Math.abs(y2 - y1);
        int sx = x1 < x2 ? 1 : -1;
        int sy = y1 < y2 ? 1 : -1;
        int err = dx - dy;

        while (true)
        {
            setPixel(x1, y1, color);
            if (x1 == x2 && y1 == y2) break;
            int e2 = 2 * err;
            if (e2 > -dy) {
                err -= dy;
                x1 += sx;
            }
            if (e2 < dx)
            {
                err += dx;
                y1 += sy;
            }
        }
    }
}
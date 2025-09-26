package Display;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

public class Display extends Canvas
{
	private static final long serialVersionUID = 1L;
	
	private int width;
	private int height;
    private JFrame frame;
    private Bitmap bitmap;
    private BufferedImage buffer;
    private Graphics2D bufferGraphics;

    public Display(int width, int height, String name)
    {
        setPreferredSize(new Dimension(width-10, height-10));
        
        this.width = width;
        this.height = height;
        
        frame = new JFrame(name);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(this);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.setResizable(false);

        bitmap = new Bitmap(width, height);
        buffer = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        bufferGraphics = buffer.createGraphics();
    }

    public Bitmap getBitmap()
    {
        return bitmap;
    }
    
    public void clear()
    {
    	for(int x = 0; x < width;x++)
    	{
    		for(int y =0; y < height;y++)
    		{
    			bitmap.setPixel(x, y, getBackground());
    		}
    	}
    }

    public void redraw()
    {
        bufferGraphics.drawImage(bitmap.getImage(), 0, 0, null);
        getGraphics().drawImage(buffer, 0, 0, null);
    }
}
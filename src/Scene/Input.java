package Scene;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Input implements KeyListener
{
    private boolean[] keys;
    private int[] polled;

    public Input()
    {
        keys = new boolean[256];
        polled = new int[256];
    }

    public boolean isKeyDown(int keyCode)
    {
        return polled[keyCode] > 0;
    }

    public boolean isKeyPressed(int keyCode)
    {
        return polled[keyCode] == 1;
    }

    public void poll()
    {
        for (int i = 0; i < keys.length; i++)
        {
            if (keys[i])
            {
                polled[i]++;
            } else
            {
                polled[i] = 0;
            }
        }
    }

    @Override
    public void keyPressed(KeyEvent e)
    {
        int keyCode = e.getKeyCode();
        if (keyCode >= 0 && keyCode < keys.length)
        {
            keys[keyCode] = true;
        }
    }

    @Override
    public void keyReleased(KeyEvent e)
    {
        int keyCode = e.getKeyCode();
        if (keyCode >= 0 && keyCode < keys.length)
        {
            keys[keyCode] = false;
        }
    }

    @Override
    public void keyTyped(KeyEvent e){}
}
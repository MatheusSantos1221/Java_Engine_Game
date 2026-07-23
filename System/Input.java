package System;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import javax.swing.JPanel;

public class Input {
    public boolean up;
    public boolean left;
    public boolean down;
    public boolean right;

    public Input(JPanel panel)
    {
        panel.addKeyListener(new KeyAdapter() {

            @Override
            public void keyPressed(KeyEvent e)
            {
                if(e.getKeyCode() == KeyEvent.VK_W)
                {
                    up = true;
                }
                else if(e.getKeyCode() == KeyEvent.VK_A)
                {
                    left = true;
                }
                else if(e.getKeyCode() == KeyEvent.VK_S)
                {
                    down = true;
                }
                else if(e.getKeyCode() == KeyEvent.VK_D)
                {
                    right = true;
                }
            }

            @Override
            public void keyReleased(KeyEvent e)
            {
                if(e.getKeyCode() == KeyEvent.VK_W)
                {
                    up = false;
                }

                if(e.getKeyCode() == KeyEvent.VK_A)
                {
                    left = false;
                }

                if(e.getKeyCode() == KeyEvent.VK_S)
                {
                    down = false;
                }

                if(e.getKeyCode() == KeyEvent.VK_D)
                {
                    right = false;
                }
            }
        });
    }
}

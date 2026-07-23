package Classes;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.ImageObserver;

public class GameObject {
    
    public float posX;
    public float posY;

    public float width;
    public float height;

    public Color cor;
    public Image img;

    public void Paint(Graphics g, ImageObserver observer)
    {
        if(img == null)
        {
            g.setColor(cor);
            g.fillRect((int)posX, (int)posY, (int)width, (int)height);
        }
        else
        {
            g.drawImage(img, (int)posX, (int)posY, (int)width, (int)height, observer);
        }
        
    }

    public boolean ColidiuCom(GameObject outro)
    {
        return posX < outro.posX + outro.width &&
                posX + width > outro.posX &&
                posY < outro.posY + outro.height &&
                posY + height > outro.posY;
    }
}

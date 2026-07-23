package System;

import java.awt.Graphics;
import java.awt.image.ImageObserver;
import java.util.ArrayList;

import Classes.GameObject;

public class DesenharObject {
    public static void desenharObjetos(Graphics g, ArrayList<GameObject> objetos, ImageObserver observer)
    {
        for(GameObject object : objetos)
        {
            if(object != null)
            {
                object.Paint(g, observer);
            }
        }
    }
}

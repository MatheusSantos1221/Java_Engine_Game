import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;

import javax.swing.Timer;

import Classes.GameObject;
import System.Input;

import System.DesenharObject;

import javax.swing.ImageIcon;
import javax.swing.JPanel;

public class GameController extends JPanel{

    Scene scene = new Scene();
    Input input;

    private Image playerUp = new ImageIcon(
            getClass().getResource("/Assets/Player_up.gif")
        ).getImage();
        
    private Image playerLeft = new ImageIcon(
            getClass().getResource("/Assets/Player_left.gif")
        ).getImage();

    private Image playerDown = new ImageIcon(
            getClass().getResource("/Assets/Player_down.gif")
        ).getImage();

    private Image playerRight = new ImageIcon(
            getClass().getResource("/Assets/Player_right.gif")
        ).getImage();

    public GameController()
    {
        setBackground(new Color(76, 175, 80));
        input = new Input(this);
        setFocusable(true);
        requestFocusInWindow();

        Timer time = new Timer(16, e -> {
            Forever();
            repaint();
        });
        time.start();
    }

    public void Forever()
    {
        float x = scene.Player.posX;
        float y = scene.Player.posY;

        if(input.up)
        {
            scene.Player.posY -= 2;
            scene.Player.img = playerUp;
        }
        if(input.left)
        {
            scene.Player.posX -= 2;
            scene.Player.img = playerLeft;
        }
        if(input.down)
        {
            scene.Player.posY += 2;
            scene.Player.img = playerDown;
        }
        if(input.right)
        {
            scene.Player.posX += 2;
            scene.Player.img = playerRight;
        }

        for(GameObject obj : scene.paredes)
        {
            if(scene.Player.ColidiuCom(obj))
            {
                scene.Player.posX = x;
                scene.Player.posY = y;
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        DesenharObject.desenharObjetos(g, scene.desenharObjetos, this);
    }
}
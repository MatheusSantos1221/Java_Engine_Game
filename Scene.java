import java.awt.Color;
import java.util.ArrayList;

import javax.swing.ImageIcon;

import Classes.GameObject;

public class Scene {

    public ArrayList<GameObject> desenharObjetos = new ArrayList<>();

    public ArrayList<GameObject> paredes = new ArrayList<>();
    public ArrayList<GameObject> aguas = new ArrayList<>();
    public ArrayList<GameObject> arvores = new ArrayList<>();
    public ArrayList<GameObject> casas = new ArrayList<>();
    public ArrayList<GameObject> baus = new ArrayList<>();
    public ArrayList<GameObject> cavernas = new ArrayList<>();
    public ArrayList<GameObject> pontes = new ArrayList<>();

    public GameObject Player = new GameObject();

    int tamanhoBloco = 24;

    int[][] mapa = {

        {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1},

        {1,0,0,0,0,0,3,3,3,0,0,0,0,0,0,0,0,0,0,0,2,2,2,2,0,0,0,0,0,1},

        {1,0,0,3,3,0,3,0,3,0,0,0,0,0,3,3,0,0,0,0,2,2,2,2,0,0,0,0,0,1},

        {1,0,0,3,3,0,0,0,0,0,0,0,0,0,0,3,0,0,0,0,2,2,2,2,0,0,0,0,0,1},

        {1,0,0,0,0,0,0,0,0,1,1,1,1,1,0,0,0,0,0,0,2,2,2,2,0,0,0,0,0,1},

        {1,0,0,0,4,4,0,0,0,1,0,0,0,1,0,0,0,0,0,0,8,8,8,8,0,0,0,0,0,1},

        {1,0,0,0,4,4,0,0,0,1,0,0,0,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1},

        {1,0,0,0,4,4,0,0,0,1,0,0,0,1,0,0,0,0,0,0,0,0,3,3,0,0,0,0,0,1},

        {1,0,0,0,0,0,0,0,0,1,1,1,1,1,0,0,0,0,0,0,0,0,3,3,0,0,0,0,0,1},

        {1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1},

        {1,0,0,0,3,3,3,0,0,0,0,0,0,0,0,0,0,1,1,1,1,1,1,1,0,0,0,0,0,1},

        {1,0,0,0,3,3,3,0,0,0,0,0,0,0,0,0,0,1,0,0,0,0,0,1,0,0,0,0,0,1},

        {1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1,0,0,6,0,0,1,0,0,0,0,0,1},

        {1,0,0,0,0,0,0,2,2,2,2,2,0,0,0,0,0,1,0,0,0,0,0,1,0,0,0,0,0,1},

        {1,0,0,0,0,0,0,2,2,2,2,2,0,0,0,0,0,1,1,1,1,1,1,1,0,0,0,0,0,1},

        {1,0,0,0,0,0,0,2,2,8,2,2,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1},

        {1,0,0,0,0,0,0,0,0,8,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1},

        {1,0,0,0,0,0,0,0,0,8,0,0,0,0,0,0,0,3,3,3,0,0,0,0,0,0,0,0,0,1},

        {1,0,0,0,9,0,0,0,0,8,0,0,0,0,0,0,0,3,0,3,0,0,0,0,0,0,0,0,0,1},

        {1,0,0,0,0,0,0,0,0,8,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1},

        {1,0,0,0,0,0,0,0,0,8,0,0,0,0,0,0,0,1,1,1,1,1,0,0,0,0,0,0,0,1},

        {1,0,0,0,0,0,0,3,3,3,0,0,0,0,0,0,0,1,0,0,0,1,0,0,0,0,0,0,0,1},

        {1,0,0,0,0,0,0,3,3,3,0,0,0,0,0,0,0,1,0,7,0,1,0,0,0,0,0,0,0,1},

        {1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1,0,0,0,1,0,0,0,0,0,0,0,1},

        {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1}
    };

    public Scene()
    {
        for(int linha = 0; linha < mapa.length; linha++)
        {
            for(int coluna = 0; coluna < mapa[linha].length; coluna++)
            {
                int bloco = mapa[linha][coluna];

                float x = coluna * tamanhoBloco;
                float y = linha * tamanhoBloco;

                switch (bloco) {
                    case 1:
                        GameObject parede = new GameObject();

                        parede.posX = x;
                        parede.posY = y;

                        parede.width = tamanhoBloco;
                        parede.height = tamanhoBloco;

                        parede.cor = new Color(90, 90, 90);

                        paredes.add(parede);
                        desenharObjetos.add(parede);
                        break;
                    case 2:
                        GameObject agua = new GameObject();

                        agua.posX = x;
                        agua.posY = y;

                        agua.width = tamanhoBloco;
                        agua.height = tamanhoBloco;

                        agua.cor = new Color(33, 150, 243);

                        aguas.add(agua);
                        desenharObjetos.add(agua);
                        break;
                    case 3:
                        GameObject arvore = new GameObject();

                        arvore.posX = x;
                        arvore.posY = y;

                        arvore.width = tamanhoBloco;
                        arvore.height = tamanhoBloco;

                        arvore.cor = new Color(34, 139, 34);

                        arvores.add(arvore);
                        desenharObjetos.add(arvore);
                        break;
                    case 4:
                        GameObject casa = new GameObject();

                        casa.posX = x;
                        casa.posY = y;

                        casa.width = tamanhoBloco;
                        casa.height = tamanhoBloco;

                        casa.cor = new Color(156, 102, 31);

                        casas.add(casa);
                        desenharObjetos.add(casa);
                        break;
                    case 6:
                        GameObject bau = new GameObject();

                        bau.posX = x;
                        bau.posY = y;

                        bau.width = tamanhoBloco;
                        bau.height = tamanhoBloco;

                        bau.cor = new Color(212, 175, 55);

                        baus.add(bau);
                        desenharObjetos.add(bau);
                        break;
                    case 7:
                        GameObject caverna = new GameObject();

                        caverna.posX = x;
                        caverna.posY = y;

                        caverna.width = tamanhoBloco;
                        caverna.height = tamanhoBloco;

                        caverna.cor = new Color(35, 35, 35);

                        cavernas.add(caverna);
                        desenharObjetos.add(caverna);
                        break;
                    case 9:
                        Player.posX = x;
                        Player.posY = y;

                        Player.width = 16;
                        Player.height = 16;

                        Player.img = new ImageIcon(
                            getClass().getResource("/Assets/Player_down.gif")
                        ).getImage();
                        
                        desenharObjetos.add(Player);
                        break;
                }
            }
        }
    }
}
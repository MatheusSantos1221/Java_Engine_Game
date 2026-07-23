import javax.swing.JFrame;

public class Main {

    public static void main(String[] args) {
        JFrame janela = new JFrame("Meu jogo");
        janela.add(new GameController());

        janela.setSize(720, 600);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setVisible(true);
    }    
}
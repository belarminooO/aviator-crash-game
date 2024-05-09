import Inputs.KeyboardInputs;
import Inputs.MouseInputs;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class GamePanel extends JPanel {
    private MouseInputs mouseinputs;
    private BufferedImage backgroundImage;
    private JButton button;

    public GamePanel() {
        mouseinputs = new MouseInputs();
        addKeyListener(new KeyboardInputs());
        addMouseListener(mouseinputs);

        // Load background image
        try {
            backgroundImage = ImageIO.read(new File("C:\\Users\\user\\Desktop\\MOP\\TP3\\AVIATOR-PROJECT\\AVIATOR_PROJECT\\src\\res\\BackGround.jpg")); // Coloque o caminho da imagem de fundo
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Configurar o botão
        button = new JButton("Clique aqui");
        button.setBounds(400, 300, 200, 50); // Define a posição e o tamanho do botão
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Botão clicado!");
            }
        });
        add(button); // Adiciona o botão ao painel
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Desenha a imagem de fundo
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }

        // Desenha o texto "aviator"

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        FontMetrics metrics = g.getFontMetrics();
        int x = (getWidth() - metrics.stringWidth("Aviator")) / 2;
        int y = ((getHeight() - metrics.getHeight()) / 2) + metrics.getAscent();
        g.drawString("Aviator", x, y);
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(800, 600); // Define o tamanho preferido do painel
    }
}

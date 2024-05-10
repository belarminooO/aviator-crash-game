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
    private JTextField betAmountField;
    private int userBalance = (int) Usuario.getSaldo(); // Remova a inicialização do saldo aqui

    public GamePanel() {
        mouseinputs = new MouseInputs();
        addKeyListener(new KeyboardInputs());
        addMouseListener(mouseinputs);

        // Carregar imagem de fundo
        try {
            backgroundImage = ImageIO.read(new File("C:\\Users\\user\\Desktop\\MOP\\TP3\\AVIATOR-PROJECT\\AVIATOR_PROJECT\\src\\res\\BackGround.jpg")); // Coloque o caminho da imagem de fundo
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Configurar botão
        button = new JButton("Aposta");
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Obter a quantidade de aposta do campo de texto
                String betAmountText = betAmountField.getText();
                if (!betAmountText.isEmpty()) {
                    int betAmount = Integer.parseInt(betAmountText);
                    // Implemente aqui a lógica para processar a aposta
                    // Você pode usar o valor de 'betAmount' para calcular o saldo restante

                }
            }
        });

        // Configurar campo de entrada de texto para a quantidade de aposta
        betAmountField = new JTextField();
        betAmountField.setPreferredSize(new Dimension(100, 25));

        // Adicionar componentes ao painel
        setLayout(new BorderLayout());
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.add(betAmountField);
        bottomPanel.add(button);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Desenhar imagem de fundo
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }

        // Desenhar texto "aviator"
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        FontMetrics metrics = g.getFontMetrics();
        int x = (getWidth() - metrics.stringWidth("Aviator")) / 2;
        int y = ((getHeight() - metrics.getHeight()) / 2) + metrics.getAscent();
        g.drawString("Aviator", x, y);

        // Desenhar saldo do usuário no canto superior direito
        g.drawString("Saldo: $" + userBalance, getWidth() - 150, 50);
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(800, 600); // Define o tamanho preferido do painel
    }
}

/**
 * Author - Belarmino Sacate
 */

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.sound.sampled.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public class GamePanel extends JPanel {
    private BufferedImage backgroundImage;
    private JButton betButton;
    private JButton withdrawButton;
    private JButton SaqueButton;
    private boolean withdrawButtonPressed;
    private JTextField betAmountField;
    private JLabel multiplierLabel;
    private int userBalance;
    private int betAmount;
    private float multiplier = 1.0f;
    private boolean betPlaced = false;
    private Timer timer;

    public GamePanel() {
        /**
         * Carregamento da imagem de fundo
         */
        try {
            backgroundImage = ImageIO.read(new File("C:\\Users\\user\\Desktop\\MOP\\TP3\\AVIATOR-PROJECT\\AVIATOR_PROJECT\\src\\res\\BackGround.jpg"));
        } catch (IOException e) {
            e.printStackTrace();
        }

        /**
         * Configuracao botão para a aposta
         */
        betButton = new JButton("Aposta");
        betButton.setBackground(Color.green);
        betButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!betPlaced) {
                    String betAmountText = betAmountField.getText();
                    if (!betAmountText.isEmpty()) {
                        betAmount = Integer.parseInt(betAmountText);
                        if (betAmount <= userBalance) {
                            betPlaced = true;
                            userBalance -= betAmount; // Atualizar saldo
                            updateUserBalanceInXML(userBalance); // Salvar no XML
                            betButton.setEnabled(false);
                            withdrawButton.setEnabled(true); // Habilitar o botão de retirada após a aposta
                            withdrawButtonPressed = false;
                            startMultiplierTimer();
                        } else {
                            JOptionPane.showMessageDialog(GamePanel.this, "Saldo insuficiente.");
                        }
                    }
                }
            }
        });


        SaqueButton = new JButton("Saque");
        SaqueButton.setBackground(Color.red);
        SaqueButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                WithdrawWindow withdrawWindow = new WithdrawWindow(GamePanel.this);
                withdrawWindow.setVisible(true);
            }
        });


        /**
         * configuracao botão para a retirada
         */
        withdrawButton = new JButton("Retirada");
        withdrawButton.setBackground(Color.red);
        withdrawButton.setEnabled(false);
        withdrawButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (betPlaced) {
                    withdrawButtonPressed = true;
                    determineResult();
                }
            }
        });

        JButton depositButton = new JButton("Deposito");
        depositButton.setBackground(Color.gray);
        depositButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                DepositWindow depositWindow = new DepositWindow(GamePanel.this);
                depositWindow.setVisible(true);
            }
        });

        /**
         *Configuracao campo de entrada de texto para a quantidade de aposta
         */
        betAmountField = new JTextField();
        betAmountField.setPreferredSize(new Dimension(100, 25));


        /**
         * Configuracao rótulo para o multiplicador
         */
        multiplierLabel = new JLabel("" + multiplier);
        multiplierLabel.setFont(new Font("Arial", Font.BOLD, 64)); // Tamanho aumentado para 64
        multiplierLabel.setHorizontalAlignment(JLabel.CENTER);
        multiplierLabel.setVerticalAlignment(JLabel.CENTER);
        multiplierLabel.setForeground(Color.green); // Cor alterada para verde

        /**
         * Adicionacao dos componentes ao painel
         */
        setLayout(new BorderLayout());
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new FlowLayout(FlowLayout.CENTER));

        /**
         * Adição dos botões e do espaço de aposta ao bottomPanel
         */
        bottomPanel.add(betAmountField);
        bottomPanel.add(betButton);
        bottomPanel.add(withdrawButton);
        bottomPanel.add(depositButton);
        bottomPanel.add(SaqueButton);

        add(bottomPanel, BorderLayout.SOUTH); // Adição do painel dos botões ao GamePanel
        add(multiplierLabel, BorderLayout.CENTER); // Adição do label do texto ao GamePanel
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        /**
         * Verifica se a imagem foi carregada, e depois pinta com as dimensões da janela - GamePanel
         */
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }

        /**
         * Desenhar saldo do usuário no canto superior direito
         */
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Saldo: $" + userBalance, getWidth() - 150, 50);
    }

    /**
     * metedo para inciar o multiplicador
     */
    private void startMultiplierTimer() {
        Random rand = new Random();
        /**
         * geracao do valor aletorio limite
         */
        float maxMultiplier = 1.0f + rand.nextFloat() * 9.0f;

        timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            float i = 0;

            @Override
            public void run() {
                if (!withdrawButtonPressed) {
                    multiplier += 0.1f;
                    multiplier = Math.round(multiplier * 10.0f) / 10.0f;
                    multiplierLabel.setText("" + multiplier);

                    if (multiplier >= maxMultiplier) {
                        multiplierLabel.setBackground(Color.red);
                        stopMultiplierTimer();
                        userBalance -= betAmount;
                        playSound("C:\\Users\\user\\Desktop\\MOP\\TP3\\AVIATOR-PROJECT\\AVIATOR_PROJECT\\src\\Audio\\vootwo.wav");
                        updateUserBalanceInXML(userBalance);
                        resetGame();
                    }
                }
            }
        }, 0, 500);
    }

    /**
     * metedo para atualizar o saldo do usuario
     * @param newBalance, novo saldo a ser atribuido
     */
    public void updateUserBalance(int newBalance) {
        this.userBalance = newBalance;
        repaint();
    }

    /**
     * metedo para parar o multiplicador
     */
    private void stopMultiplierTimer() {
        if (timer != null) {
            timer.cancel();
            timer = null;
        }
    }

    /**
     * metedo para determinar se o utilizador perdeu ou ganhou
     */
    private void determineResult() {
        stopMultiplierTimer();
        if (withdrawButtonPressed && betPlaced) {
            float winnings = betAmount * multiplier;
            userBalance += Math.round(winnings);
            updateUserBalanceInXML(userBalance);
            resetGame();
        }
    }

    /**
     * meteodo que para reniciar o jogo
     */
    private void resetGame() {
        betPlaced = false;
        withdrawButton.setEnabled(false);
        multiplier = 1.0f;
        multiplierLabel.setText("" + multiplier);
        repaint();
        new Timer().schedule(new TimerTask() {
            @Override
            public void run() {
                betButton.setEnabled(true);
            }
        }, 2000);
    }

    /**
     * metedo para tocar o som
     * @param soundFile, diretorio onde se encontra o ficheiro que contem o som
     */
    private void playSound(String soundFile) {
        try {
            File audioFile = new File(soundFile);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }

    private void updateUserBalanceInXML(int newBalance) {
        try {
            File file = new File("usuarios.xml");
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(file);

            NodeList nodeList = doc.getElementsByTagName("usuario");
            for (int i = 0; i < nodeList.getLength(); i++) {
                Element usuarioElement = (Element) nodeList.item(i);
                String userPhoneNumber = usuarioElement.getElementsByTagName("phoneNumber").item(0).getTextContent();
                if (userPhoneNumber.equals(String.valueOf(Usuario.getPhoneNumber()))) {
                    usuarioElement.getElementsByTagName("saldo").item(0).setTextContent(String.valueOf(newBalance));

                    /**
                     * Salvar as alterações de volta no arquivo XML
                     */
                    TransformerFactory transformerFactory = TransformerFactory.newInstance();
                    Transformer transformer = transformerFactory.newTransformer();
                    transformer.setOutputProperty(OutputKeys.INDENT, "yes");
                    DOMSource source = new DOMSource(doc);
                    StreamResult result = new StreamResult(file);
                    transformer.transform(source, result);

                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro ao atualizar saldo no XML.");
        }
    }
}
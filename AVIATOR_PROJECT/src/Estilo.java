/**
 * Author - Belarmino Sacate
 */

import javax.swing.*;
import java.awt.*;

/**
 * Cores e componentes comuns a todas as janelas
 */
public class Estilo {
    public static final Color FUNDO = new Color(20, 24, 38);
    public static final Color VERDE = new Color(40, 167, 69);
    public static final Color VERMELHO = new Color(208, 48, 60);
    public static final Color CINZENTO = new Color(84, 92, 116);

    public static JButton botao(String texto, Color cor) {
        JButton botao = new JButton(texto) {
            @Override
            public void setEnabled(boolean ativo) {
                super.setEnabled(ativo);
                setBackground(ativo ? cor : new Color(52, 57, 74));
            }
        };
        botao.setBackground(cor);
        botao.setForeground(Color.WHITE);
        botao.setFont(new Font("Arial", Font.BOLD, 15));
        botao.setOpaque(true);
        botao.setBorderPainted(false);
        botao.setFocusPainted(false);
        botao.setPreferredSize(new Dimension(120, 38));
        return botao;
    }

    public static JLabel rotulo(String texto) {
        JLabel rotulo = new JLabel(texto);
        rotulo.setForeground(Color.WHITE);
        rotulo.setFont(new Font("Arial", Font.PLAIN, 16));
        return rotulo;
    }

    /**
     * Painel de formulario com o titulo em cima e margens a volta
     */
    public static JPanel formulario(JFrame janela, String titulo, int linhas) {
        JPanel campos = new JPanel(new GridLayout(linhas, 2, 12, 18));
        campos.setOpaque(false);

        JLabel nome = new JLabel(titulo, JLabel.CENTER);
        nome.setForeground(VERMELHO);
        nome.setFont(new Font("Arial", Font.BOLD, 34));

        JPanel fundo = new JPanel(new BorderLayout(0, 30));
        fundo.setBackground(FUNDO);
        fundo.setBorder(BorderFactory.createEmptyBorder(30, 35, 35, 35));
        fundo.add(nome, BorderLayout.NORTH);
        fundo.add(campos, BorderLayout.CENTER);
        janela.setContentPane(fundo);
        return campos;
    }
}

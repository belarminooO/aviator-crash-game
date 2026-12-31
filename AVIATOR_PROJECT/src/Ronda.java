/**
 * Author - Belarmino Sacate
 */

import java.util.Random;

/**
 * Regras de uma ronda, separadas da janela para poderem ser testadas.
 */
public class Ronda {
    private final Usuario usuario;
    private final double aposta;
    private final float limite;
    private float multiplicador = 1.0f;
    private boolean terminada = false;

    /**
     * A aposta sai do saldo uma unica vez, no inicio da ronda
     */
    public Ronda(Usuario usuario, double aposta, Random random) {
        usuario.levantar(aposta);
        this.usuario = usuario;
        this.aposta = aposta;
        this.limite = 1.0f + random.nextFloat() * 9.0f;
    }

    /**
     * metodo para subir o multiplicador 0.1
     * @return false quando o aviao foge e a aposta e perdida
     */
    public boolean subir() {
        if (terminada) {
            return false;
        }

        multiplicador = Math.round((multiplicador + 0.1f) * 10.0f) / 10.0f;
        terminada = multiplicador >= limite;
        return !terminada;
    }

    /**
     * metodo para retirar os ganhos antes de o aviao fugir
     * @return o valor ganho, ou 0 se a ronda ja terminou
     */
    public double retirar() {
        if (terminada) {
            return 0;
        }

        terminada = true;
        double ganhos = Math.round(aposta * multiplicador * 100.0) / 100.0;
        usuario.depositar(ganhos);
        return ganhos;
    }

    public float getMultiplicador() {
        return multiplicador;
    }

    public boolean isTerminada() {
        return terminada;
    }
}

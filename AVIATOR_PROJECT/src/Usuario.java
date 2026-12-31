/**
 * Author - Belarmino Sacate
 */

public class Usuario extends Pessoa implements AccountOperations {
    private double saldo;

    public Usuario(String username, String phoneNumber, double saldo) {
        super(username, phoneNumber);
        this.saldo = saldo;
    }

    /**
     *
     * @return, retorna o saldo do usuario
     */
    public double getSaldo() {
        return saldo;
    }

    @Override
    public void depositar(double valor) {
        validar(valor);
        saldo = arredondar(saldo + valor);
    }

    @Override
    public void levantar(double valor) {
        validar(valor);
        if (valor > saldo) {
            throw new IllegalArgumentException("Saldo insuficiente.");
        }
        saldo = arredondar(saldo - valor);
    }

    private static void validar(double valor) {
        if (!(valor > 0) || Double.isInfinite(valor)) {
            throw new IllegalArgumentException("Insira um valor maior do que zero.");
        }
    }

    private static double arredondar(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }
}

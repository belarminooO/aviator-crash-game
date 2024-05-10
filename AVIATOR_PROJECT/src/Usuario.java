public class Usuario extends Pessoa {
    private static double saldo;

    public Usuario(String username, String password, String phoneNumber, double saldo) {
        super(username, password, Integer.parseInt(phoneNumber));
        this.saldo = saldo;
    }

    public static double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
}

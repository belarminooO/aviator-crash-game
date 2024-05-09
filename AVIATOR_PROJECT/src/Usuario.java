public class Usuario extends Pessoa {
    public Usuario(String username, String password, String phoneNumber) {
        super(username, password, Integer.parseInt(phoneNumber));
    }
}
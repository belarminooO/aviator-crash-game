/**
 * Author - Belarmino Sacate
 */

public abstract class Pessoa {
    private final String phoneNumber;
    private final String username;

    public Pessoa(String username, String phoneNumber) {
        this.username = username;
        this.phoneNumber = phoneNumber;
    }

    /**
     *
     * @return, retorna o numero de telefone do usuario
     */
    public String getPhoneNumber() {
        return phoneNumber;
    }

    /**
     *
     * @return,retorna o nome do usuario
     */
    public String getUsername() {
        return username;
    }
}

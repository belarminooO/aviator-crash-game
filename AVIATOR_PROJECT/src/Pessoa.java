/**
 * Author - Belarmino Sacate
 */

public abstract class Pessoa {
    private static int phoneNumber;
    private String username;
    private String password;

    public Pessoa(String username, String password, int phoneNumber) {
        this.username = username;
        this.password = password;
        this.phoneNumber = phoneNumber;
    }

    /**
     *
     * @return, retorna o numero de telefone do usuario
     */
    public static int getPhoneNumber() {
        return phoneNumber;
    }

    /**
     *
     * @return, retorna a password do usuario
     */
    public String getPassword() {
        return password;
    }

    /**
     *
     * @return,retorna o nome do usuario
     */
    public String getUsername() {
        return username;
    }
}
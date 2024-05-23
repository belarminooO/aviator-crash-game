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

    public static int getPhoneNumber() {
        return phoneNumber;
    }

    public String getPassword() {
        return password;
    }

    public String getUsername() {
        return username;
    }
}
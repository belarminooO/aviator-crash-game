/**
 * Author - Belarmino Sacate
 */

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.swing.*;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;

public class Usuario extends Pessoa {
    private double saldo;

    public Usuario(String username, String password, String phoneNumber, double saldo) {
        super(username, password, Integer.parseInt(phoneNumber));
        this.saldo = saldo;
    }

    /**
     *
     * @return, retorna o saldo do usuario
     */
    public double getSaldo() {
        return saldo;
    }

    /**
     *
     * @param saldo, define o saldo do usuario
     */
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    /**
     *
     * @param phoneNumber, numero do usuario ao qual queremos obter o saldo
     * @return, retorna o saldo do mesmo
     */
    public static double getSaldoFromXML(String phoneNumber) {
        try {
            File file = new File("usuarios.xml");
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(file);
            NodeList nodeList = doc.getElementsByTagName("usuario");
            for (int i = 0; i < nodeList.getLength(); i++) {
                Element usuarioElement = (Element) nodeList.item(i);
                String userPhoneNumber = usuarioElement.getElementsByTagName("phoneNumber").item(0).getTextContent();
                if (userPhoneNumber.equals(phoneNumber)) {
                    return Double.parseDouble(usuarioElement.getElementsByTagName("saldo").item(0).getTextContent());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erro ao buscar saldo do XML.");
        }
        return -1;
    }
}

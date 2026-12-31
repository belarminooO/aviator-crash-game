/**
 * Author - Belarmino Sacate
 */

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

/**
 * Leitura e escrita dos usuarios no ficheiro XML.
 * Antes este codigo estava repetido em LoginMenu, SignMenu, GamePanel e Usuario.
 */
public class UsuarioXML {
    private static final int ITERACOES = 120000;
    private final File file;

    public UsuarioXML(File file) {
        this.file = file;
    }

    /**
     * metodo para registar um novo usuario, com saldo 0
     * @throws IllegalArgumentException se algum campo for invalido ou o numero ja existir
     */
    public void registar(String username, String password, String phoneNumber) throws Exception {
        if (username.trim().isEmpty() || password.isEmpty()) {
            throw new IllegalArgumentException("Preencha todos os campos.");
        }
        if (!phoneNumber.matches("\\d{9}")) {
            throw new IllegalArgumentException("O número de telefone deve ter 9 dígitos.");
        }

        Document doc = file.exists() ? ler() : novoDocumento();

        if (procurar(doc, phoneNumber) != null) {
            throw new IllegalArgumentException("Já existe uma conta com esse número.");
        }

        Element usuario = doc.createElement("usuario");
        adicionar(doc, usuario, "username", username.trim());
        adicionar(doc, usuario, "password", cifrar(password));
        adicionar(doc, usuario, "phoneNumber", phoneNumber);
        adicionar(doc, usuario, "saldo", "0.0");
        doc.getDocumentElement().appendChild(usuario);
        guardar(doc);
    }

    /**
     * metodo para validar o login
     * @return o usuario, ou null se os dados estiverem errados
     */
    public Usuario login(String username, String password, String phoneNumber) throws Exception {
        if (!file.exists()) {
            return null;
        }

        Element usuario = procurar(ler(), phoneNumber);

        if (usuario == null || !texto(usuario, "username").equals(username.trim())
                || !verificar(password, texto(usuario, "password"))) {
            return null;
        }
        return new Usuario(texto(usuario, "username"), phoneNumber, Double.parseDouble(texto(usuario, "saldo")));
    }

    /**
     * metodo para guardar o saldo do usuario
     */
    public void guardarSaldo(Usuario usuario) throws Exception {
        Document doc = ler();
        Element elemento = procurar(doc, usuario.getPhoneNumber());

        if (elemento == null) {
            throw new IllegalStateException("Usuário não encontrado.");
        }
        elemento.getElementsByTagName("saldo").item(0).setTextContent(String.valueOf(usuario.getSaldo()));
        guardar(doc);
    }

    /**
     * A password nunca e guardada em texto: guarda-se "salt:hash" (PBKDF2)
     */
    private static String cifrar(String password) throws Exception {
        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);
        return Base64.getEncoder().encodeToString(salt) + ":" + Base64.getEncoder().encodeToString(hash(password, salt));
    }

    private static boolean verificar(String password, String guardada) throws Exception {
        String[] partes = guardada.split(":");
        if (partes.length != 2) {
            return false;
        }
        byte[] salt = Base64.getDecoder().decode(partes[0]);
        return MessageDigest.isEqual(hash(password, salt), Base64.getDecoder().decode(partes[1]));
    }

    private static byte[] hash(String password, byte[] salt) throws Exception {
        PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, ITERACOES, 256);
        return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
    }

    private static Element procurar(Document doc, String phoneNumber) {
        NodeList lista = doc.getElementsByTagName("usuario");
        for (int i = 0; i < lista.getLength(); i++) {
            Element usuario = (Element) lista.item(i);
            if (texto(usuario, "phoneNumber").equals(phoneNumber)) {
                return usuario;
            }
        }
        return null;
    }

    private static String texto(Element elemento, String tag) {
        return elemento.getElementsByTagName(tag).item(0).getTextContent();
    }

    private static void adicionar(Document doc, Element pai, String tag, String valor) {
        Element elemento = doc.createElement(tag);
        elemento.appendChild(doc.createTextNode(valor));
        pai.appendChild(elemento);
    }

    private static DocumentBuilder builder() throws Exception {
        return DocumentBuilderFactory.newInstance().newDocumentBuilder();
    }

    private static Document novoDocumento() throws Exception {
        Document doc = builder().newDocument();
        doc.appendChild(doc.createElement("usuarios"));
        return doc;
    }

    private Document ler() throws Exception {
        return builder().parse(file);
    }

    private void guardar(Document doc) throws Exception {
        Transformer transformer = TransformerFactory.newInstance().newTransformer();
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
        doc.normalize();
        transformer.transform(new DOMSource(doc), new StreamResult(file));
    }
}

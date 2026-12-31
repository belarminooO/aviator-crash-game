import java.io.File;
import java.nio.file.Files;
import java.util.Random;

/**
 * Testes de validacao sem bibliotecas externas. Termina com erro se algum falhar.
 */
public class AviatorTest {
    private static int total = 0;

    public static void main(String[] args) throws Exception {
        contas();
        saldo();
        ronda();
        System.out.println(total + " verificacoes com sucesso");
    }

    private static void contas() throws Exception {
        File file = File.createTempFile("usuarios", ".xml");
        file.delete();
        file.deleteOnExit();
        UsuarioXML usuarios = new UsuarioXML(file);

        verificar(usuarios.login("Ana", "segredo", "912345678") == null, "sem ficheiro nao ha login");
        usuarios.registar("Ana", "segredo", "912345678");
        usuarios.registar("Rui", "outra", "012345678");

        verificar(usuarios.login("Ana", "segredo", "912345678") != null, "login certo");
        verificar(usuarios.login("Ana", "errada", "912345678") == null, "password errada");
        verificar(usuarios.login("Rui", "segredo", "912345678") == null, "nome errado");
        verificar(usuarios.login("Rui", "outra", "012345678") != null, "numero que comeca por zero");
        verificar(!Files.readString(file.toPath()).contains("segredo"), "password nao fica em texto");

        falha(() -> usuarios.registar("Eva", "x", "912345678"), "numero repetido");
        falha(() -> usuarios.registar("Eva", "x", "abc"), "numero invalido");
        falha(() -> usuarios.registar(" ", "x", "911111111"), "nome vazio");

        Usuario ana = usuarios.login("Ana", "segredo", "912345678");
        ana.depositar(50.5);
        usuarios.guardarSaldo(ana);
        verificar(usuarios.login("Ana", "segredo", "912345678").getSaldo() == 50.5, "saldo guardado");
        verificar(usuarios.login("Rui", "outra", "012345678").getSaldo() == 0, "outro saldo intacto");
    }

    private static void saldo() {
        Usuario usuario = new Usuario("Ana", "912345678", 100);

        falha(() -> usuario.levantar(100.01), "saldo insuficiente");
        falha(() -> usuario.depositar(-5), "deposito negativo");
        falha(() -> usuario.levantar(0), "levantar zero");
        falha(() -> usuario.depositar(Double.NaN), "valor que nao e numero");
        verificar(usuario.getSaldo() == 100, "saldo nao muda com erros");
    }

    private static void ronda() {
        for (int semente = 0; semente < 500; semente++) {
            Usuario perde = new Usuario("Ana", "912345678", 100);
            Ronda ronda = new Ronda(perde, 10, new Random(semente));
            while (ronda.subir()) {
                verificar(ronda.getMultiplicador() < 10.1f, "multiplicador dentro do limite");
            }
            verificar(perde.getSaldo() == 90, "a aposta so e descontada uma vez");
            verificar(ronda.retirar() == 0, "nao ha ganhos depois de perder");
        }

        Usuario ganha = new Usuario("Ana", "912345678", 100);
        Ronda ronda = new Ronda(ganha, 10, new Random(1));
        ronda.subir();
        verificar(ronda.retirar() == 11.0, "ganhos = aposta x multiplicador");
        verificar(ganha.getSaldo() == 101, "saldo depois de ganhar");
        verificar(ronda.retirar() == 0, "nao se retira duas vezes");
        falha(() -> new Ronda(ganha, 500, new Random()), "aposta maior do que o saldo");
        falha(() -> new Ronda(ganha, -10, new Random()), "aposta negativa");
    }

    private interface Acao {
        void executar() throws Exception;
    }

    private static void falha(Acao acao, String nome) {
        try {
            acao.executar();
        } catch (IllegalArgumentException e) {
            total++;
            return;
        } catch (Exception e) {
            throw new AssertionError(nome, e);
        }
        throw new AssertionError("devia falhar: " + nome);
    }

    private static void verificar(boolean condicao, String nome) {
        if (!condicao) {
            throw new AssertionError(nome);
        }
        total++;
    }
}

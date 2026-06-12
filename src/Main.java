/**
 * @author Lucas Maximiano
 * @version 1.0
 */
public class Main {
    public static void main(String[] args) {
        Gato gato = new Gato ("Farinha ", "branco");
        Passarinho passarinho = new Passarinho("Trinca ", "amarelo");

        gato.exibirInfo();
        gato.miar();
        gato.arranhar();

        System.out.println("--------------------------------");

        passarinho.exibirInfo();
        passarinho.cantar();
        passarinho.voar();
    }
}

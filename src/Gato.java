public class Gato extends Animal {
    public Gato(String nome, String cor) {
        super(nome, cor);
    }

    public void miar() {
        System.out.println(nome + "está miando: Miau Miau!");
    }

    public void arranhar() {
        System.out.println(nome + "está arranhando o sofá.");
    }
}

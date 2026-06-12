public class Passarinho extends Animal {
    public Passarinho(String nome, String cor) {
        super(nome, cor);
    }

    public void cantar() {
        System.out.println(nome + "está cantando: Fiu Fiu Fiu!");
    }

    public void voar() {
        System.out.println(nome + "está voando livremente");
    }
}

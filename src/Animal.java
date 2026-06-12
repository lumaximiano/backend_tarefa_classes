public class Animal {
    protected String nome;
    protected String cor;

    public Animal(String nome, String cor) {
        this.nome = nome;
        this.cor = cor;
    }

    public void exibirInfo() {
        System.out.println("Nome: " + nome);
        System.out.println("Cor: " + cor);
    }
}
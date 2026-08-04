public class Item {

    String nome;
    int quantidade;

    public Item(String nome, int quantidade) {
        this.nome = nome;
        this.quantidade = quantidade;
    }

    public void mostrar() {
        System.out.println(nome + " - " + quantidade);
    }
}
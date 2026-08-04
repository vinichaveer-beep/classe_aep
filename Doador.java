public class Doador {

    String nome;
    String telefone;

    public Doador(String nome, String telefone) {
        this.nome = nome;
        this.telefone = telefone;
    }

    public void mostrar() {
        System.out.println("Doador: " + nome);
        System.out.println("Telefone: " + telefone);
    }
}
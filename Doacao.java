public class Doacao {

    Doador doador;
    Item item;

    public Doacao(Doador doador, Item item) {
        this.doador = doador;
        this.item = item;
    }

    public void mostrar() {
        System.out.println("Doacao");
        doador.mostrar();
        item.mostrar();
    }
}
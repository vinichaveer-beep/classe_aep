public class Estoque {

    Item item;

    public Estoque(Item item) {
        this.item = item;
    }

    public void mostrar() {
        System.out.println("Estoque:");
        item.mostrar();
    }
}
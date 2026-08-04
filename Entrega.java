public class Entrega {

    Instituicao instituicao;
    Item item;

    public Entrega(Instituicao instituicao, Item item) {
        this.instituicao = instituicao;
        this.item = item;
    }

    public void mostrar() {
        System.out.println("Entrega");
        instituicao.mostrar();
        item.mostrar();
    }
}
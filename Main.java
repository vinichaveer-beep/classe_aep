public class Main {

    public static void main(String[] args) {

        Doador d = new Doador("Edenilson", "43 99954-8001");

        Item i = new Item("Arroz", 5);

        Instituicao inst = new Instituicao("Casa de Apoio Unicesumar");

        Doacao doacao = new Doacao(d, i);

        Estoque estoque = new Estoque(i);

        Entrega entrega = new Entrega(inst, i);

        doacao.mostrar();

        System.out.println();

        estoque.mostrar();

        System.out.println();

        entrega.mostrar();
    }
}
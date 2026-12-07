package poo.composicao;

public class TestePedido {
    static void main(String[] args){

        Produto notebook = new Produto("Notebook", 3500);

        Pedido pedido = new Pedido(notebook);

        pedido.exibirPedido();
    }
}

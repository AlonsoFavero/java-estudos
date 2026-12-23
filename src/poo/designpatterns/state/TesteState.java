package poo.designpatterns.state;

public class TesteState {
    public static void main(String[] args){

        Pedido pedido = new Pedido();

        pedido.pagarPedido();
        pedido.enviarPedido();
        pedido.pagarPedido();
        pedido.consultarPedido();
    }
}

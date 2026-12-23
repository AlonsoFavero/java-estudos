package poo.designpatterns.state;

public class PedidoEnviado implements EstadoPedido{

    @Override
    public void pagarPedido() {
        System.out.println("Pedido enviado não pode ser pago novamente");
    }

    @Override
    public void enviarPedido() {
        System.out.println("Pedido enviado");
    }

    @Override
    public void consultarPedido() {
        System.out.println("Pedido esta enviado");
    }

    public PedidoEnviado(Pedido pedido) {
    }

}

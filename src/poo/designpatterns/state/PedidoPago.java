
package poo.designpatterns.state;

public class PedidoPago implements EstadoPedido {

    private Pedido pedido;

    public PedidoPago(Pedido pedido) {
        this.pedido = pedido;
    }

    @Override
    public void pagarPedido() {
        System.out.println("O pedido já foi pago.");
    }

    @Override
    public void enviarPedido() {
        pedido.setEstado(new PedidoEnviado(pedido));
        System.out.println("Pedido enviado com sucesso!");
    }

    @Override
    public void consultarPedido() {
        System.out.println("Pedido pago.");
    }
}

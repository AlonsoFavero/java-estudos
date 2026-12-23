package poo.designpatterns.state;

public class PedidoPendente implements EstadoPedido{

    private Pedido pedido;

    public PedidoPendente(Pedido pedido) {
        this.pedido = pedido;
    }

    @Override
    public void pagarPedido() {
        pedido.setEstado(new PedidoPago(pedido));
        System.out.println("Pedido pago com sucesso!");
    }

    @Override
    public void enviarPedido() {
        System.out.println("Não é possível enviar: pedido ainda não foi pago.");
    }

    @Override
    public void consultarPedido() {
        System.out.println("Pedido pendente de pagamento.");
    }
}

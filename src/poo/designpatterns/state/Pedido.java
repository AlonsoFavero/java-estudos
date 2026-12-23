
package poo.designpatterns.state;

public class Pedido {

    private EstadoPedido estadoPedido;

    public Pedido() {
        this.estadoPedido = new PedidoPendente(this);
    }

    public void setEstado(EstadoPedido estadoPedido) {
        this.estadoPedido = estadoPedido;
    }

    public void pagarPedido() {
        estadoPedido.pagarPedido();
    }

    public void enviarPedido() {
        estadoPedido.enviarPedido();
    }

    public void consultarPedido() {
        estadoPedido.consultarPedido();
    }
}

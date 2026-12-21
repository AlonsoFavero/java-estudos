package poo.solid.revisao.projeto_final;

public class TestePedido {
    public static void main(String[] args) {

        Pedido pedido = new Pedido("Alonso", 500.0);

        NotificadorEmail notificador = new NotificadorEmail();

        PedidoService pedidoService = new PedidoService(notificador);

        pedidoService.processar(pedido);
    }
}

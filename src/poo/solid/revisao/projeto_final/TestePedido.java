package poo.solid.revisao.projeto_final;

public class TestePedido {
    public static void main(String[] args) {

        // Cliente comum
        Pedido pedido = new Pedido("Alonso", 500.0);

        NotificadorEmail notificador = new NotificadorEmail();
        DescontoComum descontoComum = new DescontoComum();

        PedidoService pedidoService = new PedidoService(notificador, descontoComum);
        pedidoService.processar(pedido);

        // Cliente VIP
        Pedido pedidoVIP = new Pedido("Carlos", 500.0);

        NotificadorSMS notificadorSMS = new NotificadorSMS();
        DescontoVip descontoVip = new DescontoVip();

        PedidoService pedidoServiceVIP = new PedidoService(notificadorSMS, descontoVip);
        pedidoServiceVIP.processar(pedidoVIP);
    }
}
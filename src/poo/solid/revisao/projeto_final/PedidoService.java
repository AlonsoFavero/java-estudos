package poo.solid.revisao.projeto_final;

public class PedidoService {

    private Notificador notificador;
    private Desconto desconto;

    public PedidoService(Notificador notificador, Desconto desconto) {
        this.notificador = notificador;
        this.desconto = desconto;
    }

    public void processar(Pedido pedido ){

        double valorOriginal = pedido.getValor();

        double valorFinal = desconto.calcular(valorOriginal);

        notificador.enviar("Cliente: " + pedido.getCliente() + " | Total: R$ " + valorFinal);
    }
}

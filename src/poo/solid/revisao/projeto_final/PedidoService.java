package poo.solid.revisao.projeto_final;

public class PedidoService {

    private Notificador notificador;

    public PedidoService(Notificador notificador) {
        this.notificador = notificador;
    }

    public void processar(Pedido pedido){

        notificador.enviar("Pedido processado: R$ " + pedido.getValor());
    }
}

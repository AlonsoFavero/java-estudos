package poo.solid.revisao.projeto_final;

public class GeradorRelatorio {

    public String gerar(Pedido pedido){

        return "Cliente: " + pedido.getCliente() + " | Valor: R$ " + pedido.getValor();
    }
}

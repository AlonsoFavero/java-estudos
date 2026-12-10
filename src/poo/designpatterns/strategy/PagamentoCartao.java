package poo.designpatterns.strategy;

public class PagamentoCartao implements Pagamento{

    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento realizado via cartao: R$" + valor);

    }
}

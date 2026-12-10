package poo.designpatterns.strategy;

public class PagamentoPix implements Pagamento{

    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento realizado via pix: R$" + valor);
    }
}

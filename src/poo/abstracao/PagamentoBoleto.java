package poo.abstracao;

public class PagamentoBoleto implements Pagamento{

    @Override
    public void pagar(double valor) {

        System.out.println("Pagamento via Boleto: R$" + valor);
    }
}

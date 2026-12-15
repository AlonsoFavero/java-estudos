package poo.abstracao;

public class TestePagamento {
    public static void main(String[] args){

     Pagamento paga = new PagamentoPix();
     Pagamento pagaNoCartao = new PagamentoCartao();

     processarPagamento(paga, 100);

     processarPagamento(pagaNoCartao, 200);

    }
    public static void processarPagamento(Pagamento pagamento, double valor) {

        pagamento.pagar(valor);
    }

}

package poo.abstracao;

public class TestePagamento {
    public static void main(String[] args){

     Pagamento paga = new PagamentoPix();
     Pagamento pagaNoCartao = new PagamentoCartao();
     Pagamento pagaNoBoleto = new PagamentoBoleto();

     processarPagamento(paga, 100);

     processarPagamento(pagaNoCartao, 200);

     processarPagamento(pagaNoBoleto, 300);

    }
    public static void processarPagamento(Pagamento pagamento, double valor) {

        pagamento.pagar(valor);
    }

}

package poo.abstracao;

public class TestePagamento {
    public static void main(String[] args){

     Pagamento paga = new PagamentoPix();
     Pagamento pagaNoCartao = new PagamentoCartao();

     paga.pagar(100);
     pagaNoCartao.pagar(200);

    }
}

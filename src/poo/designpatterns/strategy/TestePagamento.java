package poo.designpatterns.strategy;

public class TestePagamento {
    public static void main(String[] args){

        PagamentoPix pagamentoPix = new PagamentoPix();
        PagamentoCartao pagamentoCartao = new PagamentoCartao();
        ProcessadorPagamento processadorPagamento = new ProcessadorPagamento(pagamentoPix);
        ProcessadorPagamento processadorPagamentoCartao = new ProcessadorPagamento(pagamentoCartao);

        processadorPagamento.processar(100);
        processadorPagamentoCartao.processar(200);
    }
}

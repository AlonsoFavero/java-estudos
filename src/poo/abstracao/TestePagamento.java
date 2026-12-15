package poo.abstracao;

import java.util.ArrayList;
import java.util.List;

public class TestePagamento {
    public static void main(String[] args){

        List<Pagamento> pagamentos = new ArrayList<>();

        pagamentos.add(new PagamentoPix());
        pagamentos.add(new PagamentoCartao());
        pagamentos.add(new PagamentoBoleto());

        processarPagamentos(pagamentos, 100);

    }
    public static void processarPagamento(Pagamento pagamento, double valor) {

        pagamento.pagar(valor);
    }

    public static void processarPagamentos(List<Pagamento> pagamentos, double valor) {

        for (Pagamento pagamento : pagamentos) {

            processarPagamento(pagamento, valor);
        }
    }

}

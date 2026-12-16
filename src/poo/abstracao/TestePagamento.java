package poo.abstracao;

import java.util.ArrayList;
import java.util.List;

public class TestePagamento {
    public static void main(String[] args){

        List<Pagamento> pagamentos = new ArrayList<>();
        List<Double> valores = new ArrayList<>();

        valores.add(100.0);
        valores.add(200.0);
        valores.add(300.0);

        pagamentos.add(new PagamentoPix());
        pagamentos.add(new PagamentoCartao());
        pagamentos.add(new PagamentoBoleto());

        double total = calcularTotal(valores);

        System.out.println("Total dos pagamentos: R$ " + total);

        for (int i = 0; i < pagamentos.size(); i++) {

            processarPagamento(pagamentos.get(i), valores.get(i));
        }

        processarPagamento(new PagamentoPix(), 50);
        processarPagamento(new PagamentoPix(), 0);

    }
    public static void processarPagamento(Pagamento pagamento, double valor) {

        try {
            validarPagamento(valor);
            pagamento.pagar(valor);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

    }

    public static void processarPagamentos(List<Pagamento> pagamentos, double valor) {

        for (Pagamento pagamento : pagamentos) {

            processarPagamento(pagamento, valor);
        }
    }

    public static double calcularTotal(List<Double> valores ){

        double total = 0;

        for (Double valor : valores){

            total = total + valor;
        }

        return total;
    }

    public static void validarPagamento(double valor){

        if(valor <= 0){

            throw new IllegalArgumentException("Valor de pagamento invalido");
        }
    }

}

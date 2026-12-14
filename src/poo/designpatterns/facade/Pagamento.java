package poo.designpatterns.facade;

public class Pagamento {

    public boolean processarPagamento(double valor){
        System.out.println("Pagamento esta sendo processado" + valor);

        return true;
    }
}

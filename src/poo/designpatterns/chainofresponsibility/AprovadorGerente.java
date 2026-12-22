package poo.designpatterns.chainofresponsibility;

public class AprovadorGerente extends Aprovador{

    @Override
    public void aprovar(double valor) {
        if (valor <= 1500) {
            System.out.println("Despesa aprovada pelo gerente.");
        } else if (proximo != null) {
            proximo.aprovar(valor);
        }
    }
}

package poo.designpatterns.chainofresponsibility;

public class AprovadorBasico extends Aprovador{

    @Override
    public void aprovar(double valor) {

        if (valor <= 300) {
            System.out.println("Despesa aprovada pelo aprovador básico.");
        } else if (proximo != null) {
            proximo.aprovar(valor);
        }
    }
}

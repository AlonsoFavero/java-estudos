package poo.designpatterns.chainofresponsibility;

public class AprovadorDiretor extends Aprovador{

    @Override
    public void aprovar(double valor) {
        if (valor <= 5000) {
            System.out.println("Despesa aprovada pelo diretor.");
        }
    }
}

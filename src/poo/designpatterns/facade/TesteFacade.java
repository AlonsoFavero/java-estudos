package poo.designpatterns.facade;

public class TesteFacade {
    public static void main(String[] args) {

        CompraFacade compra = new CompraFacade();

        compra.finalizarCompra("Notebook", 2500.0);
    }
}

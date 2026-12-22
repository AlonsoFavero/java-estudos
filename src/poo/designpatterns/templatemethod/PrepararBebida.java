package poo.designpatterns.templatemethod;

public abstract class PrepararBebida {

    public final void preparar(){

       ferverAgua();
       adicionarIngrediente();
       servir();
    }

    public void ferverAgua(){
System.out.println("Fervendo agua");
    }

    protected abstract void adicionarIngrediente();

    public void servir(){
        System.out.println("Servindo bebida");
    }
}

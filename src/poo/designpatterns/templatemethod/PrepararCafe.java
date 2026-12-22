package poo.designpatterns.templatemethod;

public class PrepararCafe extends PrepararBebida {

    @Override
    protected void adicionarIngrediente() {
        System.out.println("Adicionar café a agua");
    }
}

package poo.designpatterns.templatemethod;

public class PrepararCha extends PrepararBebida {

    @Override
    protected void adicionarIngrediente() {
        System.out.println("Adicionando chá a agua");
    }
}

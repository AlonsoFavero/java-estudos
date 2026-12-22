package poo.designpatterns.templatemethod;

public class TesteTemplateMethod {
    public static void main(String[] args){

        PrepararCafe prepararCafe  = new PrepararCafe();
        PrepararCha prepararCha = new PrepararCha();

        prepararCafe.preparar();
        prepararCha.preparar();
    }
}

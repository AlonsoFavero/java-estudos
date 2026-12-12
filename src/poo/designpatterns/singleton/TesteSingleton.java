package poo.designpatterns.singleton;

public class TesteSingleton {
    public static void main(String[] args){

      Configuracao configuracao1 = Configuracao.getInstance();
       Configuracao configuracao2 =   Configuracao.getInstance();

        System.out.println(configuracao1 == configuracao2);

        configuracao1.exibirMensagem();
    }
}

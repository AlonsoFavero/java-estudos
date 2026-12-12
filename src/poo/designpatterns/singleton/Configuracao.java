package poo.designpatterns.singleton;

public class Configuracao {

    private static Configuracao instancia;

    private Configuracao() {
    }

    public static Configuracao getInstance(){

        if(instancia == null){

            instancia = new Configuracao();
        }

        return instancia;
    }

    public void exibirMensagem(){
        System.out.println("Instanci unica funcionando!");
    }
}

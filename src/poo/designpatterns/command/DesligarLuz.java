package poo.designpatterns.command;

public class DesligarLuz implements Comando{

    private Luz luz;

    public DesligarLuz(Luz luz) {
        this.luz = luz;
    }

    @Override
    public void executar() {
        luz.desligar();
    }
}

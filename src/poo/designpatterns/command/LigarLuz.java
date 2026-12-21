package poo.designpatterns.command;

public class LigarLuz implements Comando{

    private Luz luz;

    public LigarLuz(Luz luz) {
        this.luz = luz;
    }

    @Override
    public void executar() {
        luz.ligar();
    }
}

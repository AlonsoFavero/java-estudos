package poo.designpatterns.bridge;

public class ControleRemoto {

    private Dispositivo dispositivo;

    public ControleRemoto(Dispositivo dispositivo) {
        this.dispositivo = dispositivo;
    }

    public void ligar(){

        dispositivo.ligar();
    }

    public void desligar(){

        dispositivo.desligar();
    }

    public void aumentarVolume(){

        dispositivo.definiVolume(10);
    }
}

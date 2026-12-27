package poo.designpatterns.bridge;

public class TesteBridge {
    public static void main(String[] args){

        Televisao televisao = new Televisao();
        ControleRemoto controleRemoto = new ControleRemoto(televisao);

        controleRemoto.ligar();
        controleRemoto.aumentarVolume();
        controleRemoto.desligar();
    }
}

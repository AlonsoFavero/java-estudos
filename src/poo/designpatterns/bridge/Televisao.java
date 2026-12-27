package poo.designpatterns.bridge;

public class Televisao implements Dispositivo{

    private int volume;

    @Override
    public void ligar() {
        System.out.println("aparelho Ligado!");
    }

    @Override
    public void definiVolume(int volume) {
        System.out.println("volume alterado  !");
    }

    @Override
    public void desligar() {
        System.out.println("aparelho Desligado!");
    }
}

package poo.solid.revisao;

public class Pinguim implements Ave{

    @Override
    public void comer() {
        System.out.println("Pinguim esta comendo");
    }

    @Override
    public void dormir() {
        System.out.println("Pinguim esta dormindo");
    }
}

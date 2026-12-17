package poo.solid.revisao;

public class Passaro implements AveVoadora{

    @Override
    public void comer() {
        System.out.println("Passaro esta  comendo");
    }

    @Override
    public void dormir() {
        System.out.println("Passaro esta  dormindo");
    }

    @Override
    public void voar() {
        System.out.println("Passaro esta  voando");
    }
}

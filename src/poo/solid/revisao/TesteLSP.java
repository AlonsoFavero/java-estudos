package poo.solid.revisao;

public class TesteLSP {
    public static void main(String[] args) {
        Passaro passaro = new Passaro();
        Pinguim pinguim = new Pinguim();

        passaro.comer();
        passaro.dormir();
        passaro.voar();

        pinguim.comer();
        pinguim.dormir();
    }

}

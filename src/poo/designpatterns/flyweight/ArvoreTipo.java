package poo.designpatterns.flyweight;

public class ArvoreTipo {

    private String tipo;
    private String  cor;

    public ArvoreTipo(String tipo, String cor) {
        this.tipo = tipo;
        this.cor = cor;
    }

    public void desenhar(int x, int y){

        System.out.println("Árvore: " + tipo + " | Cor: " + cor + " | Posição: " + x + ", " + y);
    }
}

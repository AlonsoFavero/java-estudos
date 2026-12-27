package poo.designpatterns.flyweight;

public class TesteFlyweight {
public static void main(String[] args){

    Floresta floresta = new Floresta();

    floresta.plantarArvore("Carvalho", "Verde", 10, 20);
    floresta.plantarArvore("Carvalho", "Verde", 30, 40);
    floresta.plantarArvore("Carvalho", "Verde", 50, 60);
    floresta.plantarArvore("Pinheiro", "Escura", 70, 80);
}
}

package poo.designpatterns.flyweight;

import java.util.HashMap;
import java.util.Map;


public class Floresta {
    Map<String, ArvoreTipo> arvore = new HashMap<>();

    public ArvoreTipo getArvoreTipo(String tipo, String cor) {

        if (arvore.containsKey(tipo)) {
            return arvore.get(tipo);
        }

        ArvoreTipo novaArvore = new ArvoreTipo(tipo, cor);

        arvore.put(tipo, novaArvore);

        return novaArvore;
    }

    public void plantarArvore(String tipo, String cor, int x, int y) {

        ArvoreTipo arvoreTipo = getArvoreTipo(tipo, cor);

        arvoreTipo.desenhar(x, y);
    }
}

package poo.designpatterns.interator;

import java.util.List;

public class InteradorPlayList implements interador{

    private List<String> musicas;
    private int posicao = 0;

    public InteradorPlayList(List<String> musicas) {
        this.musicas = musicas;
    }

    @Override
    public boolean temProximo() {
        return posicao < musicas.size();
    }

    @Override
    public String proximo() {
      String musica =  musicas.get(posicao);
        posicao++;
        return musica;
    }
}

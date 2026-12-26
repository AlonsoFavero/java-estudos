package poo.designpatterns.interator;

import java.util.ArrayList;
import java.util.List;

public class PlayList implements ColecaoMusicas{

    private List<String> musicas = new ArrayList<>();

    public void adicionarMusica(String musica){

        musicas.add(musica);
    }

    @Override
    public interador criarIterador() {
        return new InteradorPlayList(musicas);
    }
}

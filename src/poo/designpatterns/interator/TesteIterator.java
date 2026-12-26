package poo.designpatterns.interator;

public class TesteIterator {
    public static void main(String[] args){

        PlayList playlist = new PlayList();

        playlist.adicionarMusica("Música 1");
        playlist.adicionarMusica("Música 2");
        playlist.adicionarMusica("Música 3");

        interador iterador = playlist.criarIterador();

        while (iterador.temProximo()) {

            System.out.println(iterador.proximo());
        }
    }
}

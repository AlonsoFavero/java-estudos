package poo.designpatterns.memento;

public class Memento {

    private String conteudo;

    public Memento(String conteudo) {
        this.conteudo = conteudo;
    }

    public String getConteudo() {
        return conteudo;
    }
}

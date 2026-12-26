package poo.designpatterns.memento;

public class TesteMemento {
    public static void main(String[] args){

        Texto texto = new Texto();

        texto.setConteudo("Primeira versao");

        Memento memento = texto.salvar();

        texto.setConteudo("Segunda versao");

        System.out.println(texto.getConteudo());

        texto.restaurar(memento);

        System.out.println(texto.getConteudo());
    }
}

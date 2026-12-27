package poo.designpatterns.composite;

public class Arquivo implements Componente{

    private String nome;

    public Arquivo(String nome) {
        this.nome = nome;
    }

    @Override
    public void exibir() {
        System.out.println("esse e o nome do arquivo:" + nome);
    }
}

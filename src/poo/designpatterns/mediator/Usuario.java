package poo.designpatterns.mediator;

public class Usuario {

    private String nome;
    private Mediador mediador;

    public Usuario(String nome, Mediador mediador) {
        this.nome = nome;
        this.mediador = mediador;
    }

    public void enviarMensagem(String mensagem){

        mediador.enviarMensagem(mensagem, this);
    }

    public void receberMensagem(String mensagem){

        System.out.println(nome + " recebeu: " + mensagem);
    }
}

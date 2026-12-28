package poo.designpatterns.decorator.notificacoes;

public class NotificacaoEmail implements Notificacao{

    @Override
    public void enviar(String mensagem) {
        System.out.println("Enviei essa mensagem pelo seu email");
    }
}

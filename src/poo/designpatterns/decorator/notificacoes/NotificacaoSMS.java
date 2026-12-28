package poo.designpatterns.decorator.notificacoes;

public class NotificacaoSMS extends NotificacaoDecorator{

    public NotificacaoSMS(Notificacao notificacao) {
        super(notificacao);
    }

    @Override
    public void enviar(String mensagem) {
        super.enviar(mensagem);

        System.out.println("SMS enviado: " + mensagem);
    }
}

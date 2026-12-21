package poo.designpatterns.factorymethod;

public class NotificacaoSMS implements Notificacao{

    @Override
    public void enviar(String mensagem) {
        System.out.println("SMS enviado: " + mensagem);
    }
}

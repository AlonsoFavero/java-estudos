package poo.designpatterns.nullobject;

public class NotificacaoEmail implements Notificacao{

    @Override
    public void enviar(String mensagem) {
        System.out.println("Email enviado!" + mensagem);
    }
}

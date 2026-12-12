package poo.designpatterns.factory;

public class NotificacaoFactory {

    public Notificacao criarNotificacao(String tipo) {

        if (tipo.equals("EMAIL")) {

            return new EmailNotificacao();
        }else if(tipo.equals("SMS")){

            return new SmsNotificacao();
        }else {
            throw new IllegalArgumentException("Tipo de notificação inválido");
        }
    }
}

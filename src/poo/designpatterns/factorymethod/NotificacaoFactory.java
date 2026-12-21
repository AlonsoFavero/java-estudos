package poo.designpatterns.factorymethod;

public class NotificacaoFactory {

    public static Notificacao criar(String tipo){

        if (tipo.equalsIgnoreCase("email")) {
            return new NotificacaoEmail();
        } else if (tipo.equalsIgnoreCase("sms")) {
            return new NotificacaoSMS();
        } else {
            throw new IllegalArgumentException("Tipo de notificação inválido");
        }
    }
}

package poo.designpatterns.factory;

public class TesteNotificacao {
    public static void main(String[] args){

        NotificacaoFactory notificacaoFactory = new NotificacaoFactory();

        Notificacao email = notificacaoFactory.criarNotificacao("EMAIL");
        email.enviar("Seu pedido foi aprovado!");

        Notificacao sms = notificacaoFactory.criarNotificacao("SMS");
        sms.enviar("Seu pedido saiu para entrega!");
    }
}

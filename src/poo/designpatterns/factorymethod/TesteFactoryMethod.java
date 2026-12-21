package poo.designpatterns.factorymethod;

public class TesteFactoryMethod {
    public static void main(String[] args){

        Notificacao email = NotificacaoFactory.criar("email");
        email.enviar("Olá, teste de e-mail!");

        Notificacao sms = NotificacaoFactory.criar("sms");
        sms.enviar("Olá, teste de SMS!");
    }
}

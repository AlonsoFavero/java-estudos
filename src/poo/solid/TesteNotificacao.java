package poo.solid;

public class TesteNotificacao {
    public static void main(String[] args){

        Notificacao notificacaoEmail = new EmailNotificacao();
        Notificacao notificacaoSms = new SmsNotificacao();

        notificacaoEmail.enviar();
        notificacaoSms.enviar();
    }
}

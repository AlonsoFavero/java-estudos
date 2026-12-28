package poo.designpatterns.decorator.notificacoes;

public class TesteNotificacao {
    public static void main(String[] args){

        Notificacao notificacao = new NotificacaoSMS(
                new NotificacaoEmail()
        );

        notificacao.enviar("Olá, teste!");
    }
}

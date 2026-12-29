package poo.designpatterns.nullobject;

public class TesteNullObject {
    public static void main(String[] args){

        NotificacaoEmail notificacaoEmail = new NotificacaoEmail();
        NotificacaoNula notificacaoNula = new NotificacaoNula();

        notificacaoEmail.enviar("Email enviado!");
        notificacaoNula.enviar("Mensagem nula");
    }
}

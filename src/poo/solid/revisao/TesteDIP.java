package poo.solid.revisao;

public class TesteDIP {

    public static void main(String[] args){

        Notificador notificador = new NotificadorEmail();
        NotificadorSMS notificadorSMS = new NotificadorSMS();

        notificador.enviar("Emaail enviado");
        notificadorSMS.enviar("SMS enviado");
    }
}

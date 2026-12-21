package poo.solid.revisao.projeto_final;

public class NotificadorSMS implements Notificador{

    @Override
    public void enviar(String mensagem) {
        System.out.println("SMS enviado: " + mensagem);
    }
}

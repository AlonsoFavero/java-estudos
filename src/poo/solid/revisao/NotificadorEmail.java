package poo.solid.revisao;

public class NotificadorEmail implements Notificador{

    @Override
    public void enviar(String mensagem) {
        System.out.println("Email enviado");
    }
}

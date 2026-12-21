package poo.solid.revisao.projeto_final;

public class NotificadorEmail implements Notificador{

    @Override
    public void enviar(String mensagem) {
        System.out.println("Email enviado: " + mensagem);
    }
}

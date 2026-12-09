package poo.solid;

public class EmailNotificacao implements Notificacao{

    @Override
    public void enviar() {
        System.out.println("Enviando notificação por e-mail");
    }
}

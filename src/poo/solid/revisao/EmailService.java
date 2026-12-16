package poo.solid.revisao;

public class EmailService {

    public void enviar(String mail, String texto){

        System.out.println("Relatório enviado para: " + mail);

        System.out.println("Conteúdo: " + texto);
    }
}

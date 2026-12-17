package poo.solid.revisao;

public class ImpressoraMultifuncional implements Imprimivel, Faxavel, Digitalizavel{

    @Override
    public void imprimir() {
        System.out.println("Imprimindo documento");
    }

    @Override
    public void digitalizar() {
        System.out.println("Digitalizando documento");
    }

    @Override
    public void enviarFax() {
        System.out.println("Enviando fax");
    }
}

package poo.solid;

public class TesteImpressora {
    public static void main(String[] args){

        Impressora simples = new ImpressoraSimples();
        Multifuncional multifuncional = new Multifuncional();

        simples.imprimir();

        multifuncional.imprimir();
        multifuncional.digitalizar();
        multifuncional.enviarFax();
    }
}

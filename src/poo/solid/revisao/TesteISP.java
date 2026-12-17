package poo.solid.revisao;

public class TesteISP {
    public static void main(String[] args){

        ImpressoraSimples impressoraSimples = new ImpressoraSimples();
        ImpressoraMultifuncional impressoraMultifuncional = new ImpressoraMultifuncional();

        impressoraSimples.imprimir();

        impressoraMultifuncional.digitalizar();
        impressoraMultifuncional.enviarFax();
        impressoraMultifuncional.imprimir();
    }
}

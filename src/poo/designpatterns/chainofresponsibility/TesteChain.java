package poo.designpatterns.chainofresponsibility;

public class TesteChain {
    public static  void main(String[] args){

        AprovadorBasico basico = new AprovadorBasico();
        AprovadorGerente gerente = new AprovadorGerente();
        AprovadorDiretor diretor = new AprovadorDiretor();

        basico.setProximo(gerente);
        gerente.setProximo(diretor);

        basico.aprovar(300);
        basico.aprovar(1500);
        basico.aprovar(5000);
    }
}

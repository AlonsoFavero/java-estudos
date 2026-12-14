package poo.designpatterns.facade;

public class Estoque {

    public boolean verificarDisponibilidade(String produto){
        System.out.println("Verificando estoque do produto" + produto);
        return true;
    }
}

package poo.designpatterns.specification;

public class IdadeMinima implements Especificacao{

    private int IdadeMinima;

    public IdadeMinima(int idadeMinima) {
        IdadeMinima = idadeMinima;
    }

    @Override
    public boolean testar(Candidato candidato) {

        if(candidato.getIdade() >= IdadeMinima){
            return true;
        }

        return false;
    }
}

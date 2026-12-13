package poo.designpatterns.decorator;

public class Leite extends Adicional{

    public Leite(Cafe cafe){
        super(cafe);
    }

    @Override
    public String getDescricao() {
        return getCafe().getDescricao() + " + leite";
    }

    @Override
    public double getPreco() {
        return getCafe().getPreco() + 2.0;
    }
}

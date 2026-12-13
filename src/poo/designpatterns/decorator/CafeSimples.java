package poo.designpatterns.decorator;

public class CafeSimples implements Cafe {

    @Override
    public String getDescricao() {
        return "Café simples";
    }

    @Override
    public double getPreco() {
        return 5.0;
    }
}
package poo.designpatterns.visitor;

public class CalculadoraImposto {


    public double calcular(ProdutoEletronico produtoEletronico){

        return produtoEletronico.getPreco() * 0.15;
    }

    public double calcular(ProdutoAlimenticio produtoAlimenticio){

        return produtoAlimenticio.getPreco() * 0.05;
    }
}

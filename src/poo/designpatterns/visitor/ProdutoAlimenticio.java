package poo.designpatterns.visitor;

public class ProdutoAlimenticio implements Produto{

    private String nome;
    private int preco;


    public ProdutoAlimenticio(String nome, int preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public int getPreco() {
        return preco;
    }

    @Override
    public double aceitar(CalculadoraImposto calculadora) {

       return calculadora.calcular(this);
    }
}

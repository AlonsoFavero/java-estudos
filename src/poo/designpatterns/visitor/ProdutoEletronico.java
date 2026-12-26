package poo.designpatterns.visitor;

public class ProdutoEletronico implements Produto{

    private String nome;
    private int preco;

    public ProdutoEletronico(String nome, int preco) {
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

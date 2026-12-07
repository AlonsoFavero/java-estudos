package poo.composicao;

public class Pedido {

    private Produto produto;

    public Pedido(Produto produto) {
        this.produto = produto;
    }

    public void exibirPedido(){

        System.out.println("Produto: " + produto.getNome());
        System.out.println("Preço: R$ " + produto.getPreco());
    }
}

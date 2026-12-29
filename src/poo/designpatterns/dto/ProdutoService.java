package poo.designpatterns.dto;

public class ProdutoService {

    public Produto criarProduto(String nome, double preco, int quantidade){

        Produto produto = new Produto("Teclado", 100, 2);

        return produto;
    }

    public ProdutoDTO converterParaDTO(Produto produto) {

        return new ProdutoDTO(
                produto.getNome(),
                produto.getPreco(),
                produto.getQuantidade()
        );
    }
}

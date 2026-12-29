package poo.designpatterns.dto;

public class TesteDTO {
    public static void main(String[] args) {

        ProdutoService produtoService = new ProdutoService();

        Produto produto1 = produtoService.criarProduto("Mouse", 50, 1);

        ProdutoDTO produtoDTO = produtoService.converterParaDTO(produto1);

        System.out.println(produtoDTO);
    }
}
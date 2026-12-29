package poo.designpatterns.repository;

public class TesteRepository {

    public static void main(String[] args){

        ProdutoRepositoryMemoria produtoRepositoryMemoria  = new ProdutoRepositoryMemoria();


        Produto produto = new Produto("Teclado", 200);
        Produto produto2 = new Produto("mouse", 100);

        produtoRepositoryMemoria.salvar(produto);
        produtoRepositoryMemoria.salvar(produto2);

        System.out.println("Na busca de um produto: " + produtoRepositoryMemoria.buscarPorNome("Teclado"));

        for (Produto item : produtoRepositoryMemoria.listarTodos()) {
            System.out.println(item);
        }
    }
}

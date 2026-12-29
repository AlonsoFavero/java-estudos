package poo.designpatterns.repository;

import java.util.List;

public interface ProdutoRepository {

    void salvar(Produto produto);
    Produto buscarPorNome(String nome);
    List<Produto> listarTodos();
}

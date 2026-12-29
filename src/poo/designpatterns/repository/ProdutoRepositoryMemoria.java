package poo.designpatterns.repository;

import java.util.ArrayList;
import java.util.List;

public class ProdutoRepositoryMemoria implements ProdutoRepository{

    List<Produto> produtos = new ArrayList<>();

    @Override
    public void salvar(Produto produto) {
        produtos.add(produto);
    }

    @Override
    public Produto buscarPorNome(String nome) {
        for (Produto produto : produtos) {
            if (produto.getNome().equals(nome)) {
                return produto;
            }
        }

        return null;
    }

    @Override
    public List<Produto> listarTodos() {
        return produtos;
    }
}

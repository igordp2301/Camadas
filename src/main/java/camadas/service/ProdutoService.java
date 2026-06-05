package camadas.service;

import java.math.BigDecimal;
import java.util.List;

import camadas.model.Produto;
import camadas.repository.ProdutoRepository;

public class ProdutoService {
    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    public Produto cadastrarProduto(int id, String nome, BigDecimal preco) {
        if (repository.buscarPorId(id).isPresent()) {
            throw new IllegalArgumentException("Ja existe um produto com o id " + id + ".");
        }

        var produto = new Produto(id, nome, preco);
        return repository.salvar(produto);
    }

    public List<Produto> listarProdutos() {
        return repository.listarTodos();
    }

    public Produto buscarProduto(int id) {
        return repository.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Produto nao encontrado: " + id));
    }
}

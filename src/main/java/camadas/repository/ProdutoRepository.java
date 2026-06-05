package camadas.repository;

import java.util.List;
import java.util.Optional;

import camadas.model.Produto;

public interface ProdutoRepository {
    Produto salvar(Produto produto);

    Optional<Produto> buscarPorId(int id);

    List<Produto> listarTodos();
}

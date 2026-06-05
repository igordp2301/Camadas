package camadas.model;

import java.util.List;
import java.util.Optional;

public interface ProdutoRepository {
    Produto salvar(Produto produto);

    Optional<Produto> buscarPorId(int id);

    List<Produto> listarTodos();
}

package camadas.infraestrutura;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import camadas.model.Produto;
import camadas.model.ProdutoRepository;

public class ProdutoRepositoryMemoria implements ProdutoRepository {
    private final Map<Integer, Produto> produtos = new LinkedHashMap<>();

    @Override
    public Produto salvar(Produto produto) {
        produtos.put(produto.getId(), produto);
        return produto;
    }

    @Override
    public Optional<Produto> buscarPorId(int id) {
        return Optional.ofNullable(produtos.get(id));
    }

    @Override
    public List<Produto> listarTodos() {
        return new ArrayList<>(produtos.values());
    }
}

package camadas.model;

import java.math.BigDecimal;

public class Produto {
    private final int id;
    private final String nome;
    private final BigDecimal preco;

    public Produto(int id, String nome, BigDecimal preco) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do produto e obrigatorio.");
        }

        if (preco == null || preco.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O preco deve ser maior que zero.");
        }

        this.id = id;
        this.nome = nome;
        this.preco = preco;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    @Override
    public String toString() {
        return "Produto{id=%d, nome='%s', preco=R$ %s}".formatted(id, nome, preco);
    }
}

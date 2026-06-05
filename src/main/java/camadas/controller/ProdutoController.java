package camadas.controller;

import java.math.BigDecimal;

import camadas.service.ProdutoService;

public class ProdutoController {
    private final ProdutoService service;

    public ProdutoController(ProdutoService service) {
        this.service = service;
    }

    public void executarDemonstracao() {
        System.out.println("Sistema de Produtos - Arquitetura em Camadas");
        System.out.println();

        cadastrar(1, "Notebook", "3500.00");
        cadastrar(2, "Mouse", "89.90");
        cadastrar(3, "Teclado", "149.90");

        System.out.println("Produtos cadastrados:");
        service.listarProdutos().forEach(produto -> System.out.println("- " + produto));

        System.out.println();
        System.out.println("Busca pelo produto 2:");
        System.out.println(service.buscarProduto(2));
    }

    private void cadastrar(int id, String nome, String preco) {
        service.cadastrarProduto(id, nome, new BigDecimal(preco));
        System.out.println("Produto cadastrado: " + nome);
    }
}

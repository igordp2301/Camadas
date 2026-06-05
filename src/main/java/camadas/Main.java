package camadas;

import camadas.controller.ProdutoController;
import camadas.infraestrutura.ProdutoRepositoryMemoria;
import camadas.service.ProdutoService;

public class Main {
    public static void main(String[] args) {
        var repository = new ProdutoRepositoryMemoria();
        var service = new ProdutoService(repository);
        var controller = new ProdutoController(service);

        controller.executarDemonstracao();
    }
}

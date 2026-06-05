# Exemplo: Padrao Arquitetural em Camadas

Este projeto demonstra uma implementacao simples do padrao arquitetural em camadas usando Java.

## Estrutura de pastas

```text
src/main/java/camadas
+-- Main.java
+-- controller
|   +-- ProdutoController.java
+-- service
|   +-- ProdutoService.java
+-- model
|   +-- Produto.java
|   +-- ProdutoRepository.java
+-- infraestrutura
    +-- ProdutoRepositoryMemoria.java
```

## Camadas do exemplo

- Apresentacao/Controller: `ProdutoController`, responsavel por receber a acao do usuario e exibir resultados.
- Aplicacao/Service: `ProdutoService`, responsavel pelas regras de uso do sistema.
- Dominio/Model: `Produto` e `ProdutoRepository`, responsaveis pela entidade e pelo contrato de persistencia.
- Infraestrutura: `ProdutoRepositoryMemoria`, responsavel por armazenar os dados em memoria.

## Conectores

- Chamadas de metodo entre as camadas.
- Interface `ProdutoRepository`, que separa a regra de negocio da forma de armazenamento.
- Injecao de dependencia manual no `Main`, conectando controller, service e repository.

## Fluxo de funcionamento

```text
Main
  -> ProdutoController
      -> ProdutoService
          -> ProdutoRepository
              -> ProdutoRepositoryMemoria
```

A camada de apresentacao nao acessa diretamente a infraestrutura. Ela chama a camada de aplicacao, que usa o contrato do dominio para persistir ou buscar dados.

## Como executar

```bash
mvn compile
java -cp target/classes camadas.Main
```

## Como explicar na apresentacao

Este exemplo implementa o padrao em camadas porque cada parte do sistema tem uma responsabilidade separada. O controller cuida da interacao com o usuario, o service concentra as regras de negocio, o model representa os dados e contratos principais, e a infraestrutura implementa o armazenamento. Assim, seria possivel trocar o armazenamento em memoria por banco de dados sem alterar o controller.

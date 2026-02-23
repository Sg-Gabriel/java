package br.com.alura.gerenciador_pedidos.principal;

import br.com.alura.gerenciador_pedidos.model.Categoria;
import br.com.alura.gerenciador_pedidos.model.Fornecedor;
import br.com.alura.gerenciador_pedidos.model.Pedido;
import br.com.alura.gerenciador_pedidos.model.Produto;
import br.com.alura.gerenciador_pedidos.repository.CategoriaRepository;
import br.com.alura.gerenciador_pedidos.repository.FornecedorRepository;
import br.com.alura.gerenciador_pedidos.repository.PedidoRepository;
import br.com.alura.gerenciador_pedidos.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;


@Component
public class Principal {
    private Scanner leitura = new Scanner(System.in);

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private FornecedorRepository fornecedorRepository;



    public void exibirMenu() {
        var opcao = -1;
        while (opcao!=0){
            var menu = """
                
                
                1 - Retorna todos os produtos com o nome exato fornecido.
                2 - Retorna todos os produtos associados a uma categoria específica.
                3 - Retorna produtos com preço maior que o valor fornecido.
                4 - Retorna produtos com preço menor que o valor fornecido.
                5 - Retorna produtos cujo nome contenha o termo especificado.
                6 - Retorna pedidos que ainda não possuem uma data de entrega.
                7 - Retorna pedidos com data de entrega preenchida.
                8 - Retorna produtos de uma categoria ordenados pelo preço de forma crescente.
                9 - Retorna produtos de uma categoria ordenados pelo preço de forma decrescente.
                10 - Retorna a contagem de produtos em uma categoria específica.
                11 - Retorna a contagem de produtos cujo preço seja maior que o valor fornecido.
                12 - Retorna produtos com preço menor que o valor fornecido ou cujo nome contenha o termo especificado.
                13 - Retorna pedidos feitos após uma data específica.
                14 - Retorna pedidos feitos antes de uma data específica.
                15 - Retorna pedidos feitos em um intervalo de datas.
                16 - Retorna os três produtos mais caros.
                17 - Retorna os cinco produtos mais baratos de uma categoria.
                18 - Adicionar categoria
                19 - Escolher fornecedor
                20 - Adicionar Produto
                21 - Fazer Pedido
               
                0 - Sair
                
                """;

            System.out.println(menu);

            opcao = leitura.nextInt();
            leitura.nextLine();

            switch (opcao) {

                case 1 -> {
                    System.out.println("Digite o nome do produto para buscar");
                    var nome = leitura.nextLine();
                    List<Produto> produtoPorNome = produtoRepository.findByNomeEquals(nome);
                    produtoPorNome.forEach(System.out::println);
                }
                case 2 -> {
                    categoriaRepository.findAll().forEach(c -> System.out.println(c.getNome()));
                    System.out.println("Digite o nome do categoria para buscar");
                    var categoria = leitura.nextLine();
                    System.out.println("Produtos nessa categoria: " );
                    List<Produto> produtoPorCategoria = produtoRepository.findByCategoriaNomeIgnoreCase(categoria);
                    produtoPorCategoria.forEach(p -> System.out.println(p.getNome()));
                }
                case 3 -> {
                    System.out.println("Digite o valor para buscar os produtos:");
                    var valor = leitura.nextDouble();

                    List<Produto> produtos = produtoRepository.findByPrecoGreaterThan(valor);
                    produtos.forEach(p -> System.out.println(p.getNome() + " Preço: " + p.getPreco()));
                }
                case 4 -> {
                    System.out.println("Digite o valor para buscar os produtos:");
                    var valor = leitura.nextDouble();

                    List<Produto> produtos = produtoRepository.findByPrecoLessThan(valor);
                    produtos.forEach(p -> System.out.println("[" + p.getNome() + "]" + " Preço: " + p.getPreco()));
                }
                case 5 -> {
                    System.out.println("Digite um trecho do nome do produto que quer buscar:");
                    var nome = leitura.nextLine();
                    List<Produto> produtoPorNome = produtoRepository.findByNomeContainingIgnoreCase(nome);
                    produtoPorNome.forEach(System.out::println);
                }
                case 6 -> {
                    System.out.println("Produtos sem data de entrega: \n");
                    List<Pedido> pedidosSemData = pedidoRepository.findByDataEntregaIsNull();
                    pedidosSemData.forEach(p -> p.getProdutos()
                            .forEach(produto -> System.out.println("- Produto" + produto.getNome())));

                }
                case 7 -> {
                    System.out.println("Produtos com data de entrega: \n");
                    List<Pedido> pedidosComData = pedidoRepository.findByDataEntregaIsNotNull();
                    pedidosComData.forEach(pedido -> pedido.getProdutos()
                            .forEach(produto -> System.out.println("- Produto: " + produto.getNome() + " - Data de Entrega: " + pedido.getDataEntrega())));
                }
                case 8 -> {
                    categoriaRepository.findAll().forEach(p -> System.out.println(p.getNome()));

                    var nomeCategoria = leitura.nextLine();
                    List<Produto> produtosOrdenados = produtoRepository.findByCategoriaNomeIgnoreCaseOrderByPrecoAsc(nomeCategoria);
                    produtosOrdenados.forEach(produto -> System.out.println("- Produto: " + produto.getNome() + " - Preço: " + produto.getPreco()));
                }
                case 9 -> {
                    System.out.println("Selecione uma categoria: ");
                    categoriaRepository.findAll().forEach(p -> System.out.println(p.getNome()));

                    var nomeCategoria = leitura.nextLine();

                    List<Produto> produtosOrdenados = produtoRepository.findByCategoriaNomeIgnoreCaseOrderByPrecoDesc(nomeCategoria);
                    produtosOrdenados.forEach(produto -> System.out.println("- Produto: " + produto.getNome() + " - Preço: " + produto.getPreco()));
                }
                case 10 -> {
                    System.out.println("Selecione uma categoria para verificar a quantidade de itens: ");
                    categoriaRepository.findAll().forEach(p -> System.out.println(p.getNome()));
                    var nomeCategoria = leitura.nextLine();
                    Long total = produtoRepository.countByCategoriaNomeIgnoreCase(nomeCategoria);
                    System.out.println("Total de produtos: " + total);
                }
                case 11 -> {
                    System.out.println("Selecione uma categoria para verificar a quantidade de itens: ");
                    categoriaRepository.findAll().forEach(p -> System.out.println(p.getNome()));
                    var nomeCategoria = leitura.nextLine();
                    System.out.println("Digite um valor para filtrar itens a partir de um preço:");
                    Double valor = leitura.nextDouble();
                    Long total = produtoRepository.countByCategoriaNomeIgnoreCaseAndPrecoGreaterThan(nomeCategoria, valor);
                    System.out.println("Total de produtos: " + total);
                }
                case 12 -> {
                    System.out.println("Digite o preço máximo:");
                    double preco = leitura.nextDouble();
                    leitura.nextLine();

                    System.out.println("Digite parte do nome do produto:");
                    String trecho = leitura.nextLine();
                    List<Produto> produtosPorPrecoOuCategoria = produtoRepository.findByPrecoLessThanOrNomeContainingIgnoreCase(preco, trecho);

                    produtosPorPrecoOuCategoria.forEach(p -> System.out.println(p.getNome() + " Preço: " + p.getPreco()));
                }
                case 13 -> {
                    System.out.println("Digite a data (yyyy-MM-dd):");

                    String dataString = leitura.nextLine();
                    LocalDate data = LocalDate.parse(dataString);

                    List<Pedido> pedidos = pedidoRepository.findByDataCompraGreaterThan(data);

                    if (pedidos.isEmpty()){
                        System.out.println("não há pedidos feitos depois dessa data.");
                    } else {
                        System.out.println("Pedidos feitos a partir dessa data: ");
                        pedidos.forEach(pedido -> pedido.getProdutos()
                                .forEach(produto -> System.out.println(produto.getNome() + " data: " + pedido.getDataCompra())));
                     }
                }
                case 14 -> {
                    System.out.println("Digite a data (yyyy-MM-dd):");

                    String dataString = leitura.nextLine();
                    LocalDate data = LocalDate.parse(dataString);

                    List<Pedido> pedidos = pedidoRepository.findByDataCompraLessThan(data);

                    if (pedidos.isEmpty()){
                        System.out.println("não há pedidos feitos antes dessa data.");
                    } else {
                        System.out.println("Pedidos feitos antes dessa data: ");
                        pedidos.forEach(pedido -> pedido.getProdutos()
                              .forEach(produto -> System.out.println(produto.getNome() + " data: " + pedido.getDataCompra())));
                     }
                }
                case 15 -> {
                    System.out.println("Digite a data Inicial (yyyy-MM-dd):");

                    String dataString = leitura.nextLine();
                    LocalDate dataInicial = LocalDate.parse(dataString);

                    System.out.println("Digite a data Final (yyyy-MM-dd):");

                    dataString = leitura.nextLine();
                    LocalDate dataFinal = LocalDate.parse(dataString);

                    List<Pedido> pedidos = pedidoRepository.findByDataCompraBetween(dataInicial, dataFinal);

                    if (pedidos.isEmpty()){
                        System.out.println("não há pedidos feitos entre as datas: [" + dataInicial + "]" + " - " + "[" + dataFinal + "]");
                    } else {
                        System.out.println("Pedidos feitos entre as datas: [" + dataInicial + "]" + " - " + "[" + dataFinal + "]");
                        pedidos.forEach(pedido -> pedido.getProdutos()
                                .forEach(produto -> System.out.println(produto.getNome() + " data " + pedido.getDataCompra())));
                    }
                }
                case  16 -> {
                    System.out.println("Produtos mais caros: ");
                    List<Produto> top3Produtos = produtoRepository.findTop3ByOrderByPrecoDesc();
                    top3Produtos.forEach(p -> System.out.println(p.getNome() + " Preço: " + p.getPreco()));
                }
                case 17 -> {
                    categoriaRepository.findAll().forEach(c -> System.out.println(c.getNome()));
                    System.out.println("Selecione a categoria:");
                    var categoria = leitura.nextLine();
                    System.out.println("Os 5 produtos mais baratos dessa categoria: ");
                    List<Produto> top5Produtos = produtoRepository.findTop5ByCategoriaNomeIgnoreCaseOrderByPrecoAsc(categoria);
                    top5Produtos.forEach(p -> System.out.println(p.getNome() + " Preço: " + p.getPreco()));
                }
                case 18 -> adicionarCategoria();
                case 19 -> adicionarFornecedor();
                case 20 -> adicionarProduto();
                case 21 -> adicionarPedido();
                case 22 -> testes();
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida");


            }
        }
    }

    public void adicionarCategoria() {

        // Criando categorias
        var opcao = -1;
        do {
            System.out.println("Selecione o fornecedor: ");
        fornecedorRepository.findAll()
                .forEach(f -> System.out.println(f.getNome()));
        var nomeFornecedor = leitura.nextLine();
        System.out.println("Digite o nome da categoria que quer adicionar: ");

        var nomeCategoria = leitura.nextLine();

        Fornecedor fornecedor = fornecedorRepository.findByNomeIgnoreCase(nomeFornecedor)
                .orElseThrow(() -> new RuntimeException("Fornecedor não encontrada"));

            Categoria categoria = new Categoria(nomeCategoria, fornecedor);
            categoriaRepository.saveAll(List.of(categoria));

            System.out.println("""
                    1 - Deseja adicionar outra categoria? 
                   
                    0 - sair
                    """);

            opcao = leitura.nextInt();
        } while (opcao!=0);


    }

    public void adicionarFornecedor(){
        // Criando fornecedores
        System.out.println("Digite o nome do fornecedor que quer adicionar: ");
        var nomeFornecedor = leitura.nextLine();
        Fornecedor fornecedor = new Fornecedor(nomeFornecedor);
        fornecedorRepository.saveAll(List.of(fornecedor));
    }

    public void adicionarProduto(){
        // Criando produtos

        System.out.println("Categorias disponíveis: \n");
        categoriaRepository.findAll()
                .forEach(c -> System.out.println(c.getNome()));
        System.out.println("Digite o nome da categoria que quer adicionar o produto: ");
        var nomeCategoria = leitura.nextLine();
        Categoria categoria = categoriaRepository.findByNomeIgnoreCase(nomeCategoria)
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada"));

        System.out.println("Digite o nome do produto que quer adicionar: ");
        var nomeProduto = leitura.nextLine();

        System.out.println("Digite o preço do produto ");
        var preco = leitura.nextDouble();

        Produto produto = new Produto(nomeProduto, preco, categoria);
        produtoRepository.save(produto);
    }

    public void adicionarPedido() {
        // Criando pedidos e associando produtos
        produtoRepository.findAll()
                        .forEach(p -> System.out.println(p.getNome()));
        System.out.println("Selecione o nome do produto que deseja adicionar ao pedido");
        var nomeProduto = leitura.nextLine();
        Produto produto = produtoRepository.findByNomeIgnoreCase(nomeProduto)
                .orElseThrow(() -> new RuntimeException("Produto não encontrada"));

        Pedido pedido = new Pedido(LocalDate.now(), LocalDate.now().plusWeeks(1));
        pedido.getProdutos().add(produto);
        pedidoRepository.save(pedido);
    }



    public void testes(){
    // Testando consultas e verificando os relacionamentos
    System.out.println("Produtos dessa categoria");
    categoriaRepository.findById(1L).ifPresent(categoria ->
            categoria.getProdutos().forEach(produto ->
                    System.out.println(" - " + produto.getNome())
            )
    );

    System.out.println("\nPedidos e seus produtos:");
    pedidoRepository.findAll().forEach(pedido -> {
        System.out.println("Pedido " + pedido.getId() + ":");
        pedido.getProdutos().forEach(produto ->
                System.out.println(" - " + produto.getNome())
        );
    });

    System.out.println("Produtos e seus fornecedores:");
    categoriaRepository.findAll().forEach(produto ->
            System.out.println("Produto: " + produto.getNome() +
                    ", Fornecedor: " + produto.getFornecedor())
        );
    }
}

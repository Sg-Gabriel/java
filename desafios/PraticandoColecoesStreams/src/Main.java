void main(String[] args) {
//    List<String> funcionarios = new ArrayList<>();
//    funcionarios.add("João");
//    funcionarios.add("Maria");
//    funcionarios.add("João");
//    System.out.println(funcionarios.get(1));
//
//    Set<String> produtos = new HashSet<>();
//    produtos.add("Água");
//    produtos.add("Coca-cola");
//    produtos.add("Água");
//    System.out.println(produtos);
//
//    Map<Integer, String> clientes = new HashMap<>();
//    clientes.put(1, "Maria");
//    clientes.put(2, "Marcos");
//    clientes.put(3, "Ana");
//    System.out.println(clientes.get(2));

//

//    List<String> funcionarios = new ArrayList<>(List.of("João", "Maria", "Vitor", "Ana", "Joana", "Lucas", "Pedro", "Antônio"));
//    System.out.println("Lista de funcionários: " + funcionarios);
//
//    Boolean remover = funcionarios.remove("Pedro");
//    System.out.println(funcionarios);

//    List<String> funcionarios = new ArrayList<>();
//    funcionarios.add("João");
//    funcionarios.add("Maria");
//    funcionarios.add("Ana");
//    funcionarios.add("Pedro");
//    funcionarios.add("Antônio");
//
//    System.out.println("A segunda pessoa da lista é: " + funcionarios.get(1));
//    System.out.println("Total de funcionários: " + funcionarios.size());
//
//    List<String> eventos = new ArrayList<>();
//    eventos.add("IA Conference Brasil");
//    eventos.add("AI Summit");
//    eventos.add("DevFest");
//    eventos.add("Cloud Expo");
//    eventos.add("IA Conference Brasil");
//    eventos.add("DevFest");
//
//    List<String> eventosFiltrados = eventos.stream()
//            .distinct()
//            .collect(Collectors.toList());
//    System.out.println("Lista de eventos: " + eventosFiltrados);

//    Set<String> eventos = new HashSet<>();
//    eventos.add("IA Conference Brasil");
//    eventos.add("AI Summit");
//    eventos.add("DevFest");
//    eventos.add("Cloud Expo");
//    eventos.add("IA Conference Brasil");
//    eventos.add("DevFest");
//
//    System.out.println(eventos);

//    Map<Integer, String> clientes = new HashMap<>();
//    clientes.put(1, "Paulo");
//    clientes.put(2, "Marcos");
//    clientes.put(3, "Pedro");
//
//    System.out.println("O nome do cliente com ID 2 é: " + clientes.get(2));

//    Map<Integer, String> clientes = new HashMap<>();
//
//    clientes.put(1, "Maria");
//    clientes.put(2, "Marcos");
//    clientes.put(3, "Ana");
//    clientes.put(4, "Joana");
//    clientes.put(5, "Karen");
//
//    Scanner input = new Scanner(System.in);
//
//    System.out.println("Digite um Id para buscar: ");
//    Integer id = input.nextInt();
//
//    if (clientes.containsKey(id)){
//        System.out.println("O nome do cliente com ID " + id + " é: " + clientes.get(id));
//    } else {
//        System.out.println(" Cliente com ID " + id + " não encontrado.");
//    }

//    List<String> funcionarios = List.of("Ana", "Bruno", "Carlos", "Amanda", "Alice", "Daniel", "Caroline");
//
//    List<String> funcionariosFiltrados = funcionarios.stream()
//            .filter(f -> f.length() <= 5 )
//            .collect(Collectors.toList());
//    System.out.println(funcionariosFiltrados);
//
//
//    List<Integer> numeros = List.of(2, 3, 5, 7, 11);
//    System.out.println("Números: " + numeros);
//
//    List<Integer> numerosAoQuadrado = numeros.stream()
//            .map(n -> n * n)
//            .collect(Collectors.toList());
//    System.out.println("Quadrado dos números: " + numerosAoQuadrado);


//    List<Double> precosProdutos = List.of(29.99, 49.50, 15.75, 99.99);

//    Double valorTotal = precosProdutos.stream()
//            .peek(v -> System.out.println(v))
//            .mapToDouble(Double::doubleValue).sum();
//    System.out.println("Valor total antes do imposto: " + valorTotal);



//
//    Double valorTotal = precosProdutos.stream()
//            .peek(v -> System.out.println(v))
//            .reduce(0.0, (a , b) -> a + b);
//    System.out.println(valorTotal);
//
//    Double valorComImposto = valorTotal + valorTotal * 0.08;
//    System.out.println("Valor total antes do imposto: " + String.format("%.2f", valorTotal));
//    System.out.println("Valor total com imposto de 8%: " + String.format("%.2f", valorComImposto));

    List<Double> notas = List.of(7.5, 8.0, 6.5, 9.0, 10.0);
    int alunos = notas.size();

    Double mediaDosAlunos = notas.stream()
            .reduce(0.0, Double::sum);

    Double media = mediaDosAlunos / alunos;

    Double menorNota = notas.stream()
                    .min(Double::compareTo).get();

    Double maiorNota = notas.stream()
                    .max(Double::compareTo).get();


    System.out.println(media);
    System.out.println("A média das notas é: " + media);
    System.out.println("A menor nota foi: " + menorNota);
    System.out.println("A maior nota foi: " + maiorNota);
}

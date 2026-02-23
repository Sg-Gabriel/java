package br.com.alura.tabelafipe.principal;

import br.com.alura.tabelafipe.model.*;
import br.com.alura.tabelafipe.service.ConsumoApi;
import br.com.alura.tabelafipe.service.ConverteDados;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Principal {
    private Scanner input = new Scanner(System.in);
    private ConsumoApi consumo = new ConsumoApi();
    private ConverteDados conversor = new ConverteDados();
    private final String URL = "https://parallelum.com.br/fipe/api/v1/";

    public void exibirMenu(){
        System.out.println("\n***** OPÇÕES *****");

        System.out.println("""
                        ***** OPÇÕES *****
                        Carro
                        Moto
                        Caminhão
                        
                        Digite uma das opções para consultar:
                        """);
        String endereco = null;
        while(endereco == null){
            var opcao = input.nextLine().toLowerCase();

            if (opcao.toLowerCase().contains("carr")){
                endereco = URL + "carros/marcas";
                break;
            } else if (opcao.toLowerCase().contains("mot")) {
                endereco = URL + "motos/marcas";
                break;
            } else if (opcao.toLowerCase().contains("caminh")){
                endereco = URL + "caminhoes/marcas";
                break;
            } else {
                endereco = null;
                System.out.println("\n Verifique se o que foi digitado está correto: ");

            }
        }

        var json = consumo.obterDados(endereco);



        List<Dados> marcas = conversor.obterLista(json, Dados.class);
        marcas.stream()
                .sorted(Comparator.comparing(Dados::codigo))
                        .forEach(System.out::println);

//        System.out.println("Digite nome da marca: ");
//        var trechoMarca = input.nextLine();
//
//            List<Dados> buscarMarca = marcas.stream()
//                            .filter(m -> m.nome().toLowerCase().contains(trechoMarca))
//                                    .toList();
//            buscarMarca.forEach(m -> System.out.println("Cód: " + m.codigo() + " - " + "Descrição: " + m.nome()));

        System.out.println("Informe o código da marca para consulta: \n");
        var codMarca = input.nextLine();
        json = consumo.obterDados(endereco + "/" + codMarca + "/modelos");

        Modelo modelo = conversor.obterDados(json, Modelo.class);

        modelo.modelos().stream()
                        .sorted(Comparator.comparing(Dados::codigo))
                                .forEach(System.out::println);


        System.out.println("Digite um trecho do nome do veículo para consulta");
        var trechoVeiculo = input.nextLine();


         List<Dados> buscarModelos = modelo.modelos().stream()
                .filter(m -> m.nome().toLowerCase().contains(trechoVeiculo.toLowerCase()))
                .collect(Collectors.toList());
        System.out.println("\nModelos filtrados");
        buscarModelos.forEach(System.out::println);

        System.out.println("Digite o código do modelo para consultar valores: ");
        var codModelo = input.nextLine();
        json = consumo.obterDados(endereco + "/" + codMarca + "/modelos/" + codModelo + "/anos");

       List<Dados> anos = conversor.obterLista(json, Dados.class);
       List<Veiculo> veiculos = new ArrayList<>();

        for (int i = 0; i < anos.size(); i++) {
            var enderecoAnos = endereco + "/" + codMarca + "/modelos/" + codModelo + "/anos/" + anos.get(i).codigo();
            json = consumo.obterDados(enderecoAnos);
            Veiculo veiculo = conversor.obterDados(json, Veiculo.class);
            veiculos.add(veiculo);
        }


        System.out.println("\n Todos os veículos filtrados com avaliações por ano: ");
        veiculos.forEach(System.out::println);








    }

}

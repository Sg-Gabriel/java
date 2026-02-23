package br.com.alura.desafios;

import br.com.alura.desafios.desafio01.service1.*;
import br.com.alura.desafios.desafio01.service2.IConverteString;
import br.com.alura.desafios.desafio01.service2.IMultiplicando;
import br.com.alura.desafios.desafio01.service2.IVerificar;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.util.function.Function;

@SpringBootApplication
public class DesafiosApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(DesafiosApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {

        // 1...
//        Tarefa tarefa = new Tarefa("Tirar o lixo", true, "João");
//        ObjectMapper mapper = new ObjectMapper();
//
//        var jsonString = mapper.writeValueAsString(tarefa);
//
//        FileWriter writer = new FileWriter("tarefa.json");
//        writer.write(jsonString);
//        writer.close();
//
//        File arquivoJson = new File("tarefa.json");
//
//
//
//
//        try {
//            Tarefa tarefaDesserializada = mapper.readValue(arquivoJson, Tarefa.class);
//
//            System.out.println(tarefaDesserializada.toString());
//
//        } catch (IOException e) {
//            e.printStackTrace();
//            System.err.println("Erro ao ler o arquivo JSON: " + e.getMessage());
//        }
//
//        Produto produto = new Produto("celular");
//        Servico servico = new Servico("limpeza");
//        Assinatura assinatura = new Assinatura("Netflix");
//
//
//        Avaliacao<Produto> avaliacaoProduto = new Avaliacao<>(produto, 8, "muito bom");
//        Avaliacao<Servico> avaliacaoServico = new Avaliacao<>(servico, 10, "limpeza completa");
//        Avaliacao<Assinatura> avaliacaoAssinatura = new Avaliacao<>(assinatura, 7, "bom");
//
//        System.out.println(avaliacaoProduto.toString());
//        System.out.println(avaliacaoServico);
//        System.out.println(avaliacaoAssinatura);

        // 2...

//        IMultiplicando multiplicacao = ((a, b) -> a * b);
//        System.out.println(multiplicacao.multiplicacao(5,5));

//        IConverteString converte = texto -> texto.toUpperCase();
//        System.out.println(converte.converteTexto("java"));
//
//        Function<String, String> paraMaiusculas =
//                texto -> texto.toUpperCase();
//        System.out.println(paraMaiusculas.apply("java"));


        Scanner input = new Scanner(System.in);
        Integer sair = 1;
        while (!sair.equals(0)){

            if (sair == 0){
                break;
            }
            int n = input.nextInt();
            System.out.println("Digite um número para saber se é primo");
            sair = n;
            

            IVerificar verificarPrimo = num -> {
                if (num <= 1) return false;
                for (int i = 2; i < Math.sqrt(num); i++) {
                    if (num % i == 0) return false;
                }
                return true;
            };

            System.out.println(verificarPrimo.verificar(n));
        }




    }
}

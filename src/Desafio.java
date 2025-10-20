import java.util.Random;
import java.util.Scanner;

public class Desafio {
    static void main(String[] args) {
        int contador = 0;
        int tentativas = 5;
        Random aleatorio = new Random();
        int numAleatorio = aleatorio.nextInt(101);
        int resposta = 0;
        Scanner entradaValor = new Scanner(System.in);

        System.out.println("Tente adivinhar o número! Você têm 5 tentativas");


            while (resposta != numAleatorio && tentativas != 0){
                System.out.println("Tentativas: " + tentativas);
                System.out.println("Digite um número:");

                resposta = entradaValor.nextInt();

                if (resposta < numAleatorio){
                    System.out.println("O número aleatório é maior que " + resposta);
                } else if (resposta > numAleatorio) {
                    System.out.println("O número aleatório é menor que " + resposta);
                }else {
                    System.out.println("Você acertou! O Número é: " + resposta );
                    break;
                }tentativas--;


            }






    }
}

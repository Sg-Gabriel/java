import java.util.Scanner;

public class LoopWhile {
    static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        double mediaAvaliacao = 0;
        double nota = 0;
        int totalDeNotas = 0;


        while (nota != -1) {
            System.out.println("qual sua avaliação para o Filme --Digite -1 para encerrar--");
            nota = leitura.nextDouble();
            if (nota != -1){
                mediaAvaliacao += nota;
                totalDeNotas++;
            }
        }

        System.out.println("Média de Avalição " + mediaAvaliacao / totalDeNotas);
    }
}
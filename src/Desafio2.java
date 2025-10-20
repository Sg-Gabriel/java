import java.util.Scanner;

public class Desafio2 {
    static void main(String[] args) {
        double saldo = 2500.00;
        String nome = "Gabriel Guimarâes";
        String conta = "Corrente";

        int operacao = 0;
        Scanner entradaDados = new Scanner(System.in);

        System.out.printf("""
                ******************************************
                Dados iniciais do cliente:
                
                Nome:             %s
                Tipo de conta:    %s
                Saldo inicial:    R$ %.2f
                ******************************************
                
                
                
                """, nome, conta, saldo);

        while(operacao != 4){
            System.out.println("""
                
                Operações
                
                1- Consultar saldos
                2- Receber valor
                3- Transferir valor
                4- Sair
                
                Digite a opção desejada:
                """);

            operacao = entradaDados.nextInt();

            switch (operacao){
                case 1:
                    System.out.println(saldo);
                    break;
                case 2:
                    System.out.println("Informe o valor a receber: ");
                    double valorReceber = entradaDados.nextDouble();
                    saldo += valorReceber;
                    System.out.println("Valor Atualizado RS " + saldo);
                    break;
                case 3:
                    System.out.println("Informe o valor que deseja transferir: ");
                    double valorTransferir = entradaDados.nextDouble();
                    if (saldo < valorTransferir){
                        System.out.println("Não há saldo suficiente para fazer essa transferência");
                    } else {
                        saldo -= valorTransferir;
                        System.out.println("Valor Atualizado RS " + saldo);
                    }
                    break;
                default:
                    if (operacao != 4){
                        System.out.println("Operação inválida");
        }
                    break;
            }

        }





    }
}

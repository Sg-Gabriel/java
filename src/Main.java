public class Main {
    public static void main(String[] args){
        System.out.println("Esse é o screen Match");
        System.out.println("Filme: Top Gun: Maverick");

        int anoDeLancamento = 2022;
        System.out.println("Ano de Lançamento: " + anoDeLancamento);
        boolean incluidoNoPlano = true;
        double notaDoFilme = 8.1;

        // Média calculada das notas
        double media = 9.8 + 6.3 + 8.0 / 3;
        System.out.println(media);
        String sinopse = """
                         Filme Top Gun
                         Filme de Aventura dos anos 80
                         Muito Bom!
                         Ano de Lançamento
                         """ + anoDeLancamento;
        System.out.println(sinopse);

        /*String senha = "12345";
        if (senha.equals("12345")) {
            System.out.println("Acesso autorizado!");
        } else {
            System.out.println("Senha incorreta.");
        }

        String nome = "Maria";
        int idade = 30;
        double valor = 55.9999;
        System.out.println(String.format("Meu nome é %s, eu tenho %d anos e hoje gastei %.2f reais", nome, idade, valor));

        String nome = "João";
        int aulas = 4;

        String mensagem = """
                  Olá, %s!
                  Boas vindas ao curso de Java.
                  Teremos %d aulas para te mostrar o que é preciso para você dar o seu primeiro mergulho na linguagem!
                  """.formatted(nome, aulas);

        System.out.println(mensagem);*/

        int classificacao = (int) (media/2);
        System.out.println(classificacao);


        double temperaturaG = 28.4;
        double temperaturaF = temperaturaG * 1.8 + 32;
        System.out.println("Temperatura em Graus Celsius: " + temperaturaG);
        System.out.println("Temperartura em Fahrenheit: " + temperaturaF);

        char letra = 'O';
        String palavra = "lá!";
        System.out.println(letra + palavra);

        double valorEmDolares = 5;
        double valorEmReais = valorEmDolares * 4.94;
        System.out.printf("$" + valorEmDolares + " é igual á R$%.2f", valorEmReais);

        double precoOriginal = 19.99;
        double percentualDesconto = 20 ;
        double precoComDesconto = precoOriginal - percentualDesconto * precoOriginal / 100;
        System.out.println("");
        System.out.println("Preço original: " + precoOriginal );
        System.out.println("Desconto: " + 10 +"%");
        System.out.printf("Preço com Desconto: %.2f", precoComDesconto);








    }


}
package br.com.alura.tabelafipe.service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsumoApi {
    public String obterDados(String endereco){
        HttpClient client = HttpClient.newHttpClient(); // cliente
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(endereco)) // uri recebe o endereço da api
                .build();
        HttpResponse<String> response = null;

        try {
            response = client // envia a requisição
                    .send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        String json = response.body();
        return json;

    }
}

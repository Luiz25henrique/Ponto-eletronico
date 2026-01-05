package br.com.desafiosextra;

import com.google.gson.GsonBuilder;
import com.google.gson.Gson;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest;
import java.net.http.HttpClient;
import java.net.URI;
import java.io.IOException;
import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.FileWriter;

public class Estrutura {
    private String nomeDaSerie;
    private String numeroDeTemporada;

    public Estrutura() {}

    public String getNomeDaSerie() {
        return nomeDaSerie;
    }

    public void setNomeDaSerie(String nomeDaSerie) {
        this.nomeDaSerie = nomeDaSerie;
    }

    public String getNumeroDeTemporada() {
        return numeroDeTemporada;
    }

    public void setNumeroDeTemporada(String numeroDeTemporada) {
        this.numeroDeTemporada = numeroDeTemporada;
    }

    public static String buscaSerie(String busca)  {
        HttpClient client = HttpClient.newBuilder().build();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(busca))
                .build();

        try() {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        }catch (IOException e) {
            System.out.println(e.getMessage());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }


    }

}

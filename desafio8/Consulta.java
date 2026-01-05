package br.com.desafio8;

import java.util.Scanner;
import java.util.function.Supplier;
import java.util.logging.Logger;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.util.List;
import java.util.ArrayList;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest;

public class Consulta {
    public static void main(String[] args) throws IOException, InterruptedException {
        Scanner scanner = new Scanner(System.in);
        final Logger logger = Logger.getLogger(Consulta.class.getName());
        List<String> armazemDeCep = new ArrayList<>();

        //Criando o arquivo JSON
        String arquivoJson = "arquivos_de_cep.json";
        logger.info("Informe um CEP");
        String buscarCep = scanner.nextLine();
        String consultaCep = "https://viacep.com.br/ws/"+buscarCep+"/json/";

        HttpClient client = HttpClient.newHttpClient(); //Porque nessas clases não precisa colocar o new, eles não estão criando um objeto de uma classe?

        HttpRequest requisicao = HttpRequest.newBuilder()
                .uri(URI.create(consultaCep))
                .build();

        HttpResponse<String> response = client.send(
                requisicao,
                HttpResponse.BodyHandlers.ofString()
        );

        armazemDeCep.add(response.body());

        //Tratando o formato do JSON
        Gson gson = new GsonBuilder().
                setPrettyPrinting().
                serializeNulls().
                create();

        try(FileWriter criar = new FileWriter(arquivoJson);
            BufferedWriter tratar = new BufferedWriter(criar);){
            tratar.write(response.body());
            tratar.newLine();
            gson.toJson(armazemDeCep);

        }catch (IOException e) {
            logger.info(e.getMessage());
        }
        System.out.println(armazemDeCep);
        scanner.close();

    }
}

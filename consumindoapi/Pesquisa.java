package br.com.consumindoapi;

import java.io.File;
import java.io.IOException;
import java.net.http.HttpRequest;
import java.net.http.HttpClient;
import java.net.http.HttpResponse;
import java.net.URI;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Objects;
import java.util.logging.Logger;
public class Pesquisa{
    private static final Logger logger = Logger.getLogger(Pesquisa.class.getName());

    static String arquivoJson = "Arquivo.json";

    public static void buscarFilme(String nomeDoFilme) throws IOException, InterruptedException {
        final HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(nomeDoFilme))
                .build();

        try(FileWriter arquivo = new FileWriter(arquivoJson);
            BufferedWriter tratar = new BufferedWriter(arquivo);
        ){
            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                logger.info("status code: " + response.statusCode());
            } else if (response.statusCode() == 401) {
                logger.severe("Chavve da API invalida: " + response.statusCode());
                return;
            } else if (response.statusCode() == 400) {
                logger.severe("O servidor não consegue encontrar o recurso solicitado: " + response.statusCode());
                return;
            } else if(response.statusCode() == 500) {
                logger.severe("erro interno no servidor impede a execução da solicitação. Isso pode ser causado por problemas no código do servidor, banco de dados ou outras dependências: " + response.statusCode());
                return;
            }

            /**
            *  - Confiduração do GsonBuilder para formatação bonita:
            *  - setPrettyPrinting(): formata com indentação e quebra de linha
            *  - serializaNulls(): inclui campos nilos no JSON
            *  - disableHtmlEscaping(): desativa escape de caracteres HTML
            */
            Gson gson = new GsonBuilder()
                    .serializeNulls()// Mostra campos com valor null, mantém campos nulos no output
                    .setPrettyPrinting()// Ativa formatação bonita, essa é a chave para o JSON bonito
                    .disableHtmlEscaping()// Permite caracteres especiais, evita que caracteres como < > sejam escapados
                    .create();// Cria a instância do Gson, finaliza a construção

            Filme filme = gson.fromJson(response.body(), Filme.class);

            logger.info("\n Informação do filem: \n" + filme + "\n");
            // Converte o JSON da response para um objeto JsonElement
            JsonElement quebraLinha = JsonParser.parseString(response.body());

            // Converte o objeto quebraLinha de volta para String, mas agora está formatado.
            String jsonFormatado = gson.toJson(quebraLinha);

            /*
             * Escreve o JSON formatado no arquivo:
             * - Files.writeString() é o método moderno para escreta em arquivos
             * - Paths.get() cpnverte o caminho string para Path
             * - StandardCharsets.UTF_8 garante codificação correta
             */

            Files.writeString(
                    Paths.get(arquivoJson), // Caminho do arquivo
                    jsonFormatado, // Conteudo a ser escrito
                    StandardCharsets.UTF_8 // Codificação
            );

            // Log informativo mostrando onde o arquivo foi salvo
            logger.info("Arquivo JSON salvo em: " +
                    Paths.get(arquivoJson).toAbsolutePath());

            logger.info(response.body());

        } catch (IOException e) {
            logger.severe("Erro ao escrever arquivo " + e.getMessage());
            throw e; //Re-lança a exerção ou trata adequadamente
        }catch (RuntimeException e) {
            logger.severe("O servidor não consegue encontrar o recurso solicitado: "+ e.getMessage());
        }

    }

}

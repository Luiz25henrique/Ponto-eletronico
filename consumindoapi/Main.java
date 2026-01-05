package br.com.consumindoapi;
import br.com.consumindoapi.Pesquisa;

import java.net.URI;
import java.net.http.HttpResponse;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.logging.Logger;

public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        Scanner scanner = new Scanner(System.in);
        final Logger logger = Logger.getLogger(Main.class.getName());

        logger.info("Informe o nome de um filme para ser buscado");
        String busca = scanner.nextLine();

        String apyKay = "http://www.omdbapi.com/?t="+busca +"&apikey=57070e93";
        if (busca.isBlank()) {
            logger.info("Nome do filme está em branco, preencha corretamente para procurar o filme");
            return;
        } else if(Pesquisa.arquivoJson == null) {
            logger.info("Filme não encontrado.");
            return;
        } else {}
        Pesquisa.buscarFilme(apyKay);

    }
}

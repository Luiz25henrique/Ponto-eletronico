//package br.com.desafioapiiniciante;
//
//import javax.print.DocFlavor;
//import java.io.IOException;
//import java.net.URI;
//import java.net.http.HttpClient;
//import java.net.http.HttpRequest;
//import java.net.http.HttpResponse;
//import java.util.InputMismatchException;
//import java.util.logging.Logger;
//import java.util.Scanner;
//public class Main {
//    public static void main(String[] args) throws IOException, InterruptedException{
//        final Logger logger = Logger.getLogger(Main.class.getName());
//
//        try(Scanner scanner = new Scanner(System.in)){
//
//            logger.info("Informe o nome do filme");
//            String nomeFilme = scanner.nextLine();
//            if (nomeFilme.isBlank()) {
//                logger.severe("Nome do filme vázio.");
//            }
//        }
//
//
//
//        /*
//         * Aqui Não se coloca a palavra "new" para se criar um objeto
//         * isso acontece porque tem a extenção de criação do propjeto objeto quando se faz
//         * .newHttpClient();
//         */
//        HttpClient client = HttpClient.newHttpClient();
//
////        HttpRequest request = HttpRequest.newBuilder()
////                .uri(URI.create("http://www.omdbapi.com/?t=" + nomeFilme + "&apikey=57070e93"))
////                .build();
//
//
//        try {
//            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
//            if (response.statusCode() == 200){
//                logger.info("Status do filme: \n" + response.body());
//            } else {
//                switch (response.statusCode()) {
//                    case 401:
//                        logger.severe("Erro: chave de API invalida.");
//                        break;
//                    case 404:
//                        logger.severe("Aviso: filme não encontrado.");
//                        break;
//                    default:
//                        logger.warning("Erro inesperado: " + response.statusCode());
//                }
//            }
//        }catch (IOException ex) {
//            logger.severe("Falha na conecxão: " + ex.getMessage());
//
//        }catch (InterruptedException ex) {
//            logger.severe("Requisição interrompida.");
//            Thread.currentThread().interrupt(); // Boa pratica para threads
//        }
//
//    }
//}

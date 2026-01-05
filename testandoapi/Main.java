package br.com.desafios1;
import java.util.Scanner;
import java.util.logging.Logger;
import java.io.*;

public class Main {
    public static void main(String[] args) {

        final Logger logger = Logger.getLogger(Main.class.getName());

        String nomeArquivo = "Arquivo.txt";


        /**
         * ANOTAÇÕES
         *
         *  Utilizar o bloco 'try-with-resources' para garantir o fechamento automático
         *  os recursos (nossos escritores) são declarados dentro dos parênteses do try
         *
         * Pelo meu entendimento essa aula essa linha FileWriter formandoArquivo = new FileWriter(nomeArquivo)
         * cria o arquivo com o nome que a gente passa em alguma variável ou dentro dos parenteses.
         *
         *  BufferedWriter armazenarArquivo = new BufferedWriter(formandoArquivo)) Essa outra linha é responsavel
         *  pelo tratamento dos dados, como foi falado na explicação, ele armazena as informaçãoes que vamos escrever
         *  e quando quiser com a memoria quase cheia ela armazena no disco, assim é um processo mais rápido.
         *
         *  armazenarArquivo.write(conteudoArquivo = scanner.nextLine()); nessa linha .write é responsavel por
         *  escrever os conteudos que queremos armazenar no documento que criamos.
         *
         *  armazenarArquivo.newLine(); aqui vimos que podemos tratar os dados melhor usando o .newLine();
         *  assim podemos fazer uma quebra de linha toda vez que colocarmos alguma nova mensagem.
         *
         *  MINHAS AUTERAÇÕES
         *
         *  Coloquei o armazenarArquivo.write(conteudoArquivo = scanner.nextLine()); dentro de um while
         *  assim podemos criar uma lista de várias coisas. Também coloquei if (conteudoArquivo.toLowerCase().equals("sair")) {
         *                     break;
         *                 }
         *                 para que possa controlar o loop, assim quando a pessoa quiser sair do ela digita a palavra "sair"
         *                 também coloquei conteudoArquivo.toLowerCase().equals assim tanto faz o usuario digitar com
         *                 letras maisculas ou minusculas
         *
         *
         */

        try (FileWriter formandoArquivo = new FileWriter(nomeArquivo);
            BufferedWriter armazenarArquivo = new BufferedWriter(formandoArquivo);
            Scanner scanner = new Scanner(System.in);
        ){

            while (true) {
                logger.info("Informe o conteudo a ser gravado");

               String conteudoArquivo = scanner.nextLine();

                if (conteudoArquivo.equalsIgnoreCase("sair")) {
                    break;
                }
                armazenarArquivo.write(conteudoArquivo);
                armazenarArquivo.newLine();
            }


        } catch (IOException e) {
            logger.info("Ocorreu um erro ao tentar gravar arquivo " + e.getMessage());
            e.printStackTrace();
        }
        logger.info("Arquivo " + nomeArquivo + " criado com sucesso.");
    }
}

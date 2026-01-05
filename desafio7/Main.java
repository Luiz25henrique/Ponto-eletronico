package br.com.desafio7;

import br.com.desafio7.Veiculo;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.logging.Logger;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final Logger logger = Logger.getLogger(Main.class.getName());
        List<Veiculo> garagem = new ArrayList<>();
        String creatArquivo = "arquivo.json";

        Gson gson = new GsonBuilder().
                serializeNulls().
                setPrettyPrinting().
                create();

        logger.info("Registrar veiculo");

        boolean continuar = true;

        while (continuar) {

            logger.info("Informe o modelo do veiculo:");
            String modelo = scanner.nextLine();

            logger.info("Informe o ano do veiculo:");
            int ano = scanner.nextInt();
            scanner.nextLine();

            logger.info("Informe a marca:");
            String marca = scanner.nextLine();

            logger.info("Informe a quilometragem:");
            double quilometragem = scanner.nextDouble();
            scanner.nextLine();

            logger.info("Está diponivel para retirada?");
            boolean disponivel = scanner.nextBoolean();

            Veiculo veiculo = new Veiculo(modelo, ano, marca, quilometragem, disponivel);
            garagem.add(veiculo);

            logger.info("Deseja cadastrar outro veiculo?");
            logger.info("Digite [1] para sim [2] para não.");
            int newVeiculo = scanner.nextInt();
            scanner.nextLine();

            if (newVeiculo == 1){
                continuar = true;
            } else {
                break;
            }
        }

        String arquivoJson = gson.toJson(garagem);

        try(FileWriter criar = new FileWriter(creatArquivo);
            BufferedWriter tratandoArquivo = new BufferedWriter(criar);
        ){
            tratandoArquivo.write(arquivoJson);
            tratandoArquivo.newLine();

        }catch (IOException e) {
            logger.warning("Alguma coisa deu errado " + e.getMessage());
        }

       scanner.close();

    }
}

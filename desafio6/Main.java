package br.com.desafio6;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        Titulo filme = new Titulo("Todo mundo em pânico", 1992, "Luiz Henrique", true, 120);
        String nomeArquivo = "arquivo.json";

        Gson gson = new GsonBuilder().
                setPrettyPrinting().
                create();

        String arquivoJson = gson.toJson(filme);

        try(FileWriter arquivo = new FileWriter(nomeArquivo);
            BufferedWriter tratamento = new BufferedWriter(arquivo)) {
            tratamento.write(arquivoJson);


        }catch (IOException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
        /**
         * ENTENDIMENTO DO CÓDIGO.
         *
         * String nomeArquivo = "arquivo.txt"; Como já vimos essa linha de código é responsavel por criar o arquivo que vamos incplementar
         * informações, talto faz ser uma String, int ou um arquivo JSON.
         * É uma boa pratica colocar o nome do arquivo em uma várivel porque assim fica melhor de se ler o código e também fica melhor de fazer
         * a manutenção do código.
         *
         * Gson gson = new GsonBuilder().
         *                 setPrettyPrinting().
         *                 create();
         * Aqui nessa primeira linha de código saber que se usar o GsonBuilder()
         * podemos fazer formatações no arquivo JSON, um exemplo bem claro vai ser a próxima linha
         * setPrettyPring() esse comando é responsavel por fazer a formatação do arquivo JSON é ficar mais
         * legivel para o ser humano ser.
         * Essa última minha indica que encerramos a nossa equalização do arquivo JSON e que se pode criar ele da forma que
         * passamos.
         *
         * String arquivoJson = gson.toJson(filme);
         * Aqui como aprendi ontem, quando for cirar um aquivo JSON sempre atribuir ele a uma variável
         * se não fizer isso ele se perde, é uma coisa básica mas sempre bom lembrar.
         * toJson é para serializar os atributos passamos no objeto que criamos da classe Titulo.
         * OBS: fromJson é para deserializar um arquivo JSON, ou seja, pega na linguagem da API e franforma na linguagem que o Java pode ler.
         *
         *  try(FileWriter arquivo = new FileWriter(nomeArquivo);
         *             BufferedWriter tratamento = new BufferedWriter(arquivo)) {
         *             tratamento.write(arquivoJson);
         *Aqui usamos o try para identificar alguma exeção e tratar ela.
         * dentro do try colocar a "Caixa de ferramentas que é o FileWrite que gera um arquivo para futuramente quardarmos informações.
         * Depois colocamos BufferdWriter que faz o tratamento desse arquivo, apartir da variável que atribuimos a ele que é tratamento
         * podemos escrever e fazer algumas formatações. Também vale lembrar que usando ele quando passamos alguma informação ele armazena na mémoria e depois
         * quando fica cheio ou termina o programa ele armazena essas informa~ções no disco, assim sendo mais rápido.
         * Como falei, usando o tratamento.write ele escreve todo o conteudo que passamos no construtor da classe Titulo.
         * Eu não me recordo qual foi o nome do tratamento quando colocamos os objetos de FileErite e BufferedWrite dentro dos parênteses do try
         * mas sei é uma boa pratica em java fazer isso porque fazendo isso se der algum erro o try encerra esses objetos que estão dentro dos parenteses.
         *
         *catch (IOException e) {
         *             System.out.println(e.getMessage());
         *             e.printStackTrace();
         *         }
         *Aqui temos o catch padão para fazer o tratamento das exerções.
         * Em alguma conversa nossa aprendi que e.printStackTrace() não é uma boa pratica, no lugar de usar isso é bem mais produtivo usar o logger, já que ele especifica o caminho de onde aconteceu o erro.
         *
         *
         * Essa é meu entendimento desse assunto, pode avaliar meu código e as coisas que comentei aqui nesse Javadoc para saber se meu entendimento desse assunto está concreto?
         *
         *
         **/
    }
}

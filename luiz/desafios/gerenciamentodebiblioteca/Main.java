package br.com.luiz.desafios.gerenciamentodebiblioteca;

import br.com.luiz.desafios.gerenciamentodebiblioteca.ebook.Ebook;
import br.com.luiz.desafios.gerenciamentodebiblioteca.livros.Livro;
import br.com.luiz.desafios.gerenciamentodebiblioteca.revista.Revista;

public class Main {
    public static void main(String[] args) {

        Livro livro = new Livro("O Guia do Mochileiro das Galáxias", 1979, "Douglas Adams");
        Revista revista = new Revista("National Geographic", 2023, "245");
        Ebook ebook = new Ebook("Clean Code", 2008, "PDF");

        System.out.println(livro.gerarCodigoIdentificador());
        System.out.println(revista.gerarCodigoIdentificador());
        System.out.println(ebook.gerarCodigoIdentificador());
    }
}

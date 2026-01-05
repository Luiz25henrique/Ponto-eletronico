package br.com.luiz.desafios.gerenciamentodebiblioteca.livros;
import br.com.luiz.desafios.gerenciamentodebiblioteca.midia.Midia;
public class Livro extends Midia {

    private final String autor;

    public Livro(String titulo, int anoPublicacao, String autor) {
        super(titulo, anoPublicacao);
        this.autor = autor;
    }

    public String getAutor() {
        return autor;
    }

    @Override
    public String gerarCodigoIdentificador() {
        String prefixoFixo = "LIB-";
        String parteDoTitulo;

        if (getTitulo().length() >= 3) {
            parteDoTitulo = getTitulo().substring(0, 3);
        } else {
            parteDoTitulo = getTitulo();
        }
         return "Código: " + prefixoFixo + parteDoTitulo + getAnoPublicacao() + " | " + getTitulo() + " | " + "Autor: " + getAutor();

    }

}

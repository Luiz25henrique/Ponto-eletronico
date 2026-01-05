package br.com.luiz.desafios.gerenciamentodebiblioteca.midia;

public abstract class Midia {

    //ATRIBUTOS
    private final String titulo;
    private final int anoPublicacao;

    //CONSTRUTOR
    protected Midia(String titulo, int anoPublicacao) {
        this.titulo = titulo;

        this.anoPublicacao = anoPublicacao;
    }

    //GETS
    public String getTitulo() {
        return titulo;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }


    /**
     * Este método abstrato é responsável por gerar um código identificar único.
     * O formato exato do código deve ser definido pelas subclasses.
     *
     * @return Uma String contendo o código identificador gerado,
     * geralmente no formato "LIB- + três primeiros caracteres do título + ano de publicação".
     */
    //LOGICA PARA GERAR O CODIGO LIB
    public abstract String gerarCodigoIdentificador();
}

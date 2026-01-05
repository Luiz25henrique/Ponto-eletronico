package br.com.luiz.desafios.gerenciamentodebiblioteca.revista;

import br.com.luiz.desafios.gerenciamentodebiblioteca.midia.Midia;

public class Revista extends Midia {

    private final String edicao;

    public Revista(String titulo, int anoPublicacao, String edicao) {
        super(titulo, anoPublicacao);
        this.edicao = edicao;
    }

    public String getEdicao() {
        return edicao;
    }

    @Override
    public String gerarCodigoIdentificador() {
        String prefixoFixo = "LIB-";
        String parteDaEdicao;

        if (getEdicao().length() >= 3) {
            parteDaEdicao = getEdicao().substring(0, 3);
        } else {
            parteDaEdicao = getEdicao();
        }

        return prefixoFixo + parteDaEdicao + getAnoPublicacao() + " | " + "Revista: " + getTitulo() + " | " + "Edição: " + getEdicao();
    }




}

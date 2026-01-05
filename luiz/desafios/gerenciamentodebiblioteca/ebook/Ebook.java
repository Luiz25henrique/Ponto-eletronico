package br.com.luiz.desafios.gerenciamentodebiblioteca.ebook;
import br.com.luiz.desafios.gerenciamentodebiblioteca.midia.Midia;

public class Ebook extends Midia {

    private final String formato;

    public Ebook (String titulo, int anoPublicacao, String formato) {
        super(titulo, anoPublicacao);
        this.formato = formato;
    }

    public String getFormato() {
        return formato;
    }

    @Override
    public String gerarCodigoIdentificador() {
        String prefixoFixo = "LIB-";
        String parteDoFormato;

        if (getFormato().length() >= 3) {
            parteDoFormato = getFormato().substring(0,3);
        } else {
            parteDoFormato = getFormato();
        }

        return "Código: " + prefixoFixo + parteDoFormato + getAnoPublicacao() + " | " + "Título: " + getTitulo() + " | " + "Formato: " + getFormato();
    }

}

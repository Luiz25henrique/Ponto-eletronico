package br.com.consumindoapi;

import com.google.gson.annotations.SerializedName;

public class Filme {
    @SerializedName("Title")
    private String title;
    @SerializedName("Year")
    private String year;
    @SerializedName("Actors")
    private String actors;
    @SerializedName("Released")
    private String released;
    @SerializedName("Runtime")
    private String runtime;

    public Filme() {

    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public String getActors() {
        return actors;
    }

    public void setActors(String actors) {
        this.actors = actors;
    }

    public String getReleased() {
        return released;
    }

    public void setReleased(String released) {
        this.released = released;
    }

    public String getRuntime() {
        return runtime;
    }

    public void setRuntime(String untime) {
        this.runtime = untime;
    }

    @Override
    public String toString() {
      return "Nome do filme: " + getTitle() + "\n" +
      "Ano de lançamento: " + getYear() + "\n" +
      "Ator: " + getActors() + "\n" +
      "Lançado: " + getReleased() + "\n" +
      "Tempo de duração: " + getRuntime();
    };
}

package br.com.exerciciotrycath2;
import java.util.Scanner;
public class ConversorNumerico {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String pega = scanner.nextLine();

        try {
            long i = Long.parseLong(pega);
            System.out.println("Convertido: " + i);
        }catch (NumberFormatException ex) {
            System.out.println("Número com formato errado");
            System.out.println("Erro " + ex.getMessage());
        } finally {
            scanner.close();

        }


    }
}

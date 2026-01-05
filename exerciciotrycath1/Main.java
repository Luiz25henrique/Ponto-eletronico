package br.com.exerciciotrycath1;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Informe o primeiro número para ser dividido.");
        int numero1 = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Informe o segundo número para ser dividido");
        int numero2 = scanner.nextInt();
        scanner.nextLine();

        try{
            double resultado = numero1 / numero2;
            System.out.println("A divisão dos 2 números " + resultado);
        } catch (ArithmeticException _) {
            System.out.println("Erro!!! Divisão por zero");
        } finally {
            System.out.println("Programa encerrado");
        }


    }
}

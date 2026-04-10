package Questao8;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Digite um numero: ");
        String numero = input.nextLine();

        try {
            int valor = Integer.parseInt(numero);
            System.out.println("numero depois da conversão: " + valor);
        }catch (NumberFormatException ex){
            System.out.println("Valor inválido!");
        }

    }
}

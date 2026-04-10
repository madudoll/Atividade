package Questao2;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        try {
            var sc = new Scanner(System.in);
            System.out.println("digite um numero: ");
            var numero = sc.nextLine();
            var resultado = Integer.parseInt(numero); //converte String em numero "52" = 52 int
            System.out.println("numero: " + resultado);
        }catch (NumberFormatException e){ //pode ser qualquer coisa no lugar desse E
            System.out.println("valor inválido " + e.getMessage());
        }
    }
}

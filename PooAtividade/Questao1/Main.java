package Questao1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Calculadora calculadora = new Calculadora();

        try {
            System.out.println("digite o primeiro numero: ");
            int num1 = input.nextInt();
            System.out.println("digite o segundo numero: ");
            int num2 = input.nextInt();

            int resultado = calculadora.divisao(num1 , num2);

            System.out.println(num1 + "/" + num2 + " = " +resultado );
        }catch (ArithmeticException ex){
            System.out.println("Não existe divisão por zero!");
        }
    }
}

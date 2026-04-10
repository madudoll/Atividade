package Questao9;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("escreva uma String: ");
        String texto = sc.nextLine();

       texto = null;

       try {
           int tamanho = texto.length();
           System.out.println("tamanho: " + tamanho);
       }catch (NullPointerException ex){
           System.out.println("A string não pode ser vazia!");
       }

    }
}

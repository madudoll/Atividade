package Questao4;

import Questao4.ExemploArray;

public class Main {
    public static void main(String[] args) {

        try {
            var exemploArray = new ExemploArray();
            System.out.println(exemploArray.getValor(9));
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println(e.getMessage());
        }

    }
}
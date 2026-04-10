package Questao10;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
import java.text.ParseException;

public class SimpleDate {
    public static void main(String[] args) {


        try{
            var input = new Scanner(System.in);
            System.out.print("Digite uma data: dd/MM/aaaa ");
            String data = input.nextLine();

            SimpleDateFormat Format = new SimpleDateFormat("dd/MM/aaaa");
            Format.setLenient(false);
            Date dateformatada = Format.parse(data);

            System.out.println("Data:" + dateformatada);

        } catch (ParseException e) {
            System.out.println("Data digitada Inválida! " + e.getMessage());
        }
    }
}
package Questao11;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        try {
            var sc = new Scanner(System.in);
            System.out.print("Digite uma data: dd/MM/aaaa ");
            String d = sc.nextLine();
            DateTimeFormatter formate = DateTimeFormatter.ofPattern("dd/MM/yyyy").withResolverStyle(ResolverStyle.STRICT);
            LocalDate localDate = LocalDate.parse(d, formate);

            System.out.println("Data: " + localDate);

        }catch (DateTimeParseException e){
            System.out.println("Data inválida! " + e.getMessage());
        }
    }
}
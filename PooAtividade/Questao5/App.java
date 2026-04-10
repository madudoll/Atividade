package Questao5;

public class App {
    public static void main(String[] args) {

        var validadorDeIdade = new ValidadorDeIdade();

        try {
            validadorDeIdade.maiorDeIdade(9);
        }catch (MenorDeIdadeException ex){
            System.out.println(ex.getMessage());
        }


    }
}

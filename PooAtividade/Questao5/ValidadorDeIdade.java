package Questao5;

public class ValidadorDeIdade {

    private int idade;

    public void maiorDeIdade(int idade){
        if(idade < 18){
            throw new MenorDeIdadeException("Menor de idade");
        }
        System.out.println("maior de idade");
    }
}

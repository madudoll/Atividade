package Questao6;

public class Main {
    public static void main(String[] args) {

        ContaBancaria conta = new ContaBancaria("Camila", 500, 123);


        try {
            conta.sacar(600);
        } catch (SaldoInsuficienteException e) {
            System.out.println( e.getMessage());
        }

        conta.depositar(200);

        try {
            conta.sacar(300);
        } catch (SaldoInsuficienteException e) {
            System.out.println(e.getMessage());
        }
    }
}
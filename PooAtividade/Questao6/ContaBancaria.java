package Questao6;

public class ContaBancaria {

    private String nome;
    private double saldo;
    private int numeroDaConta;

    public ContaBancaria(String nome, double saldo, int numeroDaConta) {
        this.nome = nome;
        this.saldo = saldo;
        this.numeroDaConta = numeroDaConta;
    }



    public void sacar(int saque) {
        if (saque > saldo) {
            throw new SaldoInsuficienteException("seu saque foi maior do que o valor que você tem na conta: Saldo insuficiente");
        }

        System.out.println("saldo antes do saque: " + saldo);
        saldo = saldo - saque;
        System.out.println("saldo depois do saque: " + saldo);
    }

    public void depositar (int deposito){
        System.out.println("saldo antes do deposito: " + saldo);
        saldo = saldo + deposito;
        System.out.println("saldo depois do deposito: " + saldo);

    }
}

package br.com.tratamentoexcecoes.questao6;

public class Banco {

    private String cliente;
    private double saldo;
    private int numeroDaConta;

    public Banco(String cliente, double saldo, int numeroDaConta) {
        this.cliente = cliente;
        this.saldo = saldo;
        this.numeroDaConta = numeroDaConta;
    }

    public void depositar(int valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito realizado com sucesso");
        } else {
            System.out.println("Valor inválido para depósito");
        }
    }

    public void sacar(int valor) throws SaldoInsuficienteException {
        if (valor > saldo) {
            throw new SaldoInsuficienteException("Saldo insuficiente");
        }
        saldo -= valor;
        System.out.println("Saque realizado com sucesso");
    }

    public String getCliente() {
        return cliente;
    }

    public double getSaldo() {
        return saldo;
    }

    public int getNumeroDaConta() {
        return numeroDaConta;
    }
}

package br.com.tratamentoexcecoes.questao6;

public class Main {
    public static void main() {

        Banco b = new Banco("Jamile", 1000, 876);

        b.depositar(600);

        try{
            b.sacar(3000);
        } catch(Exception e){
            System.out.println(e.getMessage());
        }

        System.out.println("Saldo atual: " + b.getSaldo());

    }
}

package br.com.tratamentoexcecoes.questao1;

import java.util.Scanner;

public class Appy {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculadora1 calc = new Calculadora1();

        try{
            System.out.println("Digite o primeiro numero: ");
            int num1 = scanner.nextInt();
            System.out.println("Digite o segundo numero: ");
            int num2 = scanner.nextInt();

            int resul = calc.dividir(num1, num2);

            System.out.println("Resultado da divisão: " + resul);
        } catch(ArithmeticException e){
            System.out.println("Digite um número diferente de zero!Pls" + e.getMessage());
        }
    }
}

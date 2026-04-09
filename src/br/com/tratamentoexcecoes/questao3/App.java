package br.com.tratamentoexcecoes.questao3;

import java.util.InputMismatchException;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        var sc = new Scanner(System.in);
        System.out.println("Digite o primeiro número: ");
        var num1 = sc.nextInt();
        System.out.println("Digite o segundo número: ");
        var num2 = sc.next();
        var resultado = Integer.parseInt(num2);
        System.out.println("Selecione uma operação: ");
        System.out.println("+, -, /,*");
        var operacao = sc.next();

        try {
            switch (operacao) {
                case "+" -> System.out.println("Resultado" + (num1 + num2));
                case "-" -> System.out.println("Resultado" + (num1 + num2));
                case "*" -> System.out.println("Resultado" + (num1 + num2));
                case "/" -> System.out.println("Resultado" + (num1 + num2));
            }
            }
            catch(InputMismatchException e){
                System.out.println("Valor digitado inválido");
            }catch(ArithmeticException ex){
                System.out.println("Não pode dividir por zero");
            }finally{
                System.out.println("Operação finalizada");
            }
        }
    }

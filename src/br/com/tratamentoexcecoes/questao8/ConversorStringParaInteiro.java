package br.com.tratamentoexcecoes.questao8;

import java.util.Scanner;

public class ConversorStringParaInteiro {
    public static void main(String[] args) {

        try{
            var sc = new Scanner(System.in);
            System.out.println("Digite a string: ");
            String stryng = sc.nextLine();
            var resultado = Integer.parseInt(stryng);
            System.out.println("String digitado: " + resultado);
        } catch(NumberFormatException ex){
            System.out.println("Valor Inválido" + ex.getMessage());
        }
    }
}

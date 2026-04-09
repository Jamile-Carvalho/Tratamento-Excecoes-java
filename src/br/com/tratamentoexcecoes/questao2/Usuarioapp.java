package br.com.tratamentoexcecoes.questao2;

import java.util.Scanner;

public class Usuarioapp {
    public static void main(String[] args) {

        try{
            var sc = new Scanner(System.in);
            System.out.println("Digite um número: ");
            var numero = sc.nextLine();
            var resultado = Integer.parseInt(numero);
            System.out.println("Número: " + resultado);
        }catch(NumberFormatException ex){
            System.out.println("Valor Inválido" + ex.getMessage());
        }
    }
}

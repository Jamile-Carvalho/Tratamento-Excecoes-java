package br.com.tratamentoexcecoes.questao5;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        var scanner  = new Scanner(System.in);

        var validadorIdade = new ValiDadosIdade();
        try{
            int idadeDigitada = scanner.nextInt();
            //validadorIdade.maiorDeIdade(idadeDigitada);
        }catch(Exception ex){
            System.out.println(ex.getMessage());
        }
    }
}

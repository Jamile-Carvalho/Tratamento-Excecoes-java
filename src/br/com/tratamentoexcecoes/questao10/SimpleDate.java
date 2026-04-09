package br.com.tratamentoexcecoes.questao10;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
import java.text.ParseException;

public class SimpleDate {
    public static void main(String[] args) {


    try{
        var sc = new Scanner(System.in);
        System.out.print("Digite uma data: dd/MM/aaaa ");
        String data = sc.nextLine();

        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/aaaa");
        dateFormat.setLenient(false);
        Date dateformatada = dateFormat.parse(data);

        System.out.println("Data Convertida:" + dateformatada);

    } catch (ParseException e) {
        System.out.println("Data Inválida" + e.getMessage());
    }
    }
}

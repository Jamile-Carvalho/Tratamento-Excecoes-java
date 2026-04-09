package br.com.tratamentoexcecoes.questao4;

public class Main {
    public static void main(String[] args) {

        try {
            var exemploArray = new ExemploArray();
            System.out.println(exemploArray.getValor(5));
        } catch (ArrayIndexOutOfBoundsException ex) {
            System.out.println(ex.getMessage());
        }
    }
}


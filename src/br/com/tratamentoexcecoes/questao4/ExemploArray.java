package br.com.tratamentoexcecoes.questao4;

public class ExemploArray {

    private int[] numeros  = new int[] {5, 4,2,8};

    public int getValor(int posicao) {
        try{
            return numeros[posicao];
        } catch(Exception e){
            throw new ArrayIndexOutOfBoundsException("Valor Inválido");
        }
    }
}

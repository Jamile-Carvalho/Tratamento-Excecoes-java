package br.com.tratamentoexcecoes.questao9;

public class StringNull {
    public static void main(String[] args) {

        try{
            String word = null;
            mostrarString(word);
        } catch (Exception e) {
            System.out.println("A String digitada é nula,ela não pode ser nula.Digite algo válido dessa vez");
        }
    }

    public static void mostrarString(String word){
        System.out.println("Word" + word.length());
    }
}

package br.com.tratamentoexcecoes.questao5;

public class ValiDadosIdade {
    public void maiorDeIdade(int idade) throws MenorDeIdadeException {
        if (idade < 18) {
            throw new MenorDeIdadeException("Menor de idade. Acesso negado");
        }
        System.out.println("Maior de idade");
    }
}

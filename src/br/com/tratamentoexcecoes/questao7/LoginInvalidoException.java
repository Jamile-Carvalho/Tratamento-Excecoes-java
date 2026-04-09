package br.com.tratamentoexcecoes.questao7;

public class LoginInvalidoException extends RuntimeException {
    public LoginInvalidoException(String mensage) {
        super(mensage);
    }
}

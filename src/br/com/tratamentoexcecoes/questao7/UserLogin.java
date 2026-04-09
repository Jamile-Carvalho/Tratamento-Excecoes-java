package br.com.tratamentoexcecoes.questao7;

import java.util.Objects;

public class UserLogin {
    public void validate(String usario, String senha){
        if(Objects.isNull(usario)){
            throw new LoginInvalidoException("O usuário não pode ser nulo");
        }
        validateSizeSenha(senha);
        validateUppercase(senha);
        containsNumericValue(senha);
    }
    public void validateSizeSenha(String senha){
        if(senha.length() < 8){
            throw new LoginInvalidoException("A senha deve conter no minimo 8 caracteres");
        }
    }

    public void validateUppercase(String senha){
        var existUpperCase = false;

        for(int i =0; i < senha.length(); i++){
            char c = senha.charAt(i);
            char upper = Character.toUpperCase(senha.charAt(i));
            if(upper == c &&  Character.isDigit(c)){
                existUpperCase = true;
                break;
            }
        }
        if(!existUpperCase){
            throw new LoginInvalidoException("A senha deve conter pelo menos uma letra em maiuscula");
        }
    }

    public void containsNumericValue(String senha){
        var isDigit = false;
        for(int i = 0; i < senha.length(); i++){

            char c = senha.charAt(i);
            if (Character.isDigit(c)){
                isDigit = true;
                break;
            }
        }
        if(!isDigit){
            throw new LoginInvalidoException("A senha deve conter pelo menos um número");
        }
    }
}
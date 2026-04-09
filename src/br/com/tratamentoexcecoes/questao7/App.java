package br.com.tratamentoexcecoes.questao7;

public class App {
    public static void main(String[] args) {

        var UserLogin = new UserLogin();

        try{
            //UserLogin.validate(null, "1Akdkiddkkd");
            UserLogin.validate("user", "3skkskksdefrr");
        }catch(LoginInvalidoException e){
            System.out.println(e.getMessage());

        }
    }
}

package Questao7; // PARA CADA EXCEPTION UM CATH !!!!!!!!!!

import java.util.Objects;

public class UserLogin {

    public void validate (String usuario , String senha){
        if(Objects.isNull(usuario)){ // verificar se o usuario esta vazio = null
            throw new LoginInvalidoException("O usuário não pode ser nulo"); // uso isso toda vez q eu crio uma execção e ela vai mandar uma msg
        }
        validateSizeSenha(senha); //chama o metodo, p quando for no main deixar mais limpo
        validateUppercase(senha);
        containsNumericValue(senha);
    }

    public void validateSizeSenha(String senha){ //faz uma função/metodo para reutilizar em outras partes do codigo
        if(senha.length() < 8){
            throw new LoginInvalidoException("A senha deve conter no minimo 8 caracteres");
        }
    }

    public void validateUppercase(String senha){
        var existUpperCase = false;

        for(int i = 0; i < senha.length(); i++){
            Character c = senha.charAt(i);
            Character upper = Character.toUpperCase(senha.charAt(i));
            if(upper == c && !Character.isDigit(c)) { // esse toUpperCase passa a letra para maiuscula e compara com a letra original q passou pelo for
                existUpperCase = true;
                break;

            }

        }

        if(!existUpperCase){
            throw new LoginInvalidoException("A senha deve conter pelo menos uma letra  maiuscula");
        }
    }

    public void containsNumericValue(String senha){
        var isDigit = false;

        for(int i = 0; i < senha.length() ; i++){

            char c = senha.charAt(i);
            if(Character.isDigit(c)){
                isDigit = true;
                break;
            }
        }
        if(!isDigit){
            throw new LoginInvalidoException("A senha deve conter pelo menos um numero");
        }
    }



}

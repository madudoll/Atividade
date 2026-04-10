package Questao7;

public class Main {
    public static void main(String[] args) {
        var userLogin = new UserLogin();

        try {
            //userLogin.validate(null, "camila21g");
            userLogin.validate("camila", "camildsaa2");

        }catch (LoginInvalidoException ex){
            System.out.println(ex.getMessage());
        }


    }
}

import java.util.Scanner;
public class LoginInvalidoExceptionMain {
    public static void main(String[] args) {
        try{
         logar();
        }catch(LoginInvalidoException e){
        e.printStackTrace();
        }
   
    }
    private static void logar() throws LoginInvalidoException {
        Scanner sc = new Scanner(System.in);
        System.out.println("Usuario: ");
        String username = sc.nextLine();
        System.out.println("Senha: ");
        String senha = sc.nextLine();
        String userDB = "Goku";
        String senhaDB = "ssj";

        if(!userDB.equals(username) || !senhaDB.equals(senha)){
            throw new LoginInvalidoException("Usuario ou senha estao errados");
        }
        System.out.println("Usuario logado com sucesso!");
        sc.close();
    }
}

public class LoginInvalidoException extends java.lang.Exception {
  public LoginInvalidoException(){
      super("Login Invalido");
  }

  public LoginInvalidoException(String message){
    super(message);
  }

}
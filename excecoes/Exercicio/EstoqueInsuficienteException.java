public class EstoqueInsuficienteException extends java.lang.RuntimeException {
    public EstoqueInsuficienteException(){
        super("Estoque insuficiente");
    }

    public EstoqueInsuficienteException(String message){
        super(message);
    }
}

public class EstoqueMain {
    public static void main(String[] args) {
        ProdutoEstoque produto = new ProdutoEstoque("Teclado Mecânico", 200, 5);

        

        try{
         produto.vender(8);
        }catch(EstoqueInsuficienteException e){
            System.out.println("Erro de estoque: " +e.getMessage());
        }catch(IllegalArgumentException e){
            System.out.println("Erro de dado: " +e.getMessage());
        }
        System.out.println("Programa rodando...");
    }
}

package revisao_construtores;

public class DesenhoMain {
    public static void main(String[] args) {
      Desenho desenho = new Desenho("Dragon Ball", "Luta", 100); 
      Desenho desenho2 = new Desenho("One Piece", "Luta", 1000, 2000);
      desenho.imprimir();
      System.out.println("===================");
      desenho2.imprimir();
    }


}

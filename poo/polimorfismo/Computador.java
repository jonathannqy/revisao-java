package poo.polimorfismo;

public class Computador extends Produto {
  public Computador(String nome, double valor){
    super(nome, valor);
  }

  

  @Override
  public double calcularImposto() {
    System.out.println("Calculando imposto do Computador...");
    return this.valor * 0.21;
  }
  
} 
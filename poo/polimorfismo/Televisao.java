package poo.polimorfismo;

public class Televisao extends Produto {
    private int polegadas;
    public  Televisao(String nome, double valor, int polegadas){
        super(nome, valor);
        this.polegadas = polegadas;
        
    }
      
    public int getPolegadas(){
        return this.polegadas;
    }

    public void setPolegadas(int polegadas){
        this.polegadas = polegadas;
    }
    
    @Override
    public double calcularImposto(){
        System.out.println("Calculando imposto da televisao");
    
    return this.valor * 0.21;
}

}
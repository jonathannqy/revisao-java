package poo.polimorfismo;

public class Tomate extends Produto {

    public Tomate(String nome, double valor){
        super(nome, valor);
    }

    @Override
    public double calcularImposto(){
        System.out.println("Calculando imposto da tomate...");
        return this.valor * 0.06;
    }
    
}

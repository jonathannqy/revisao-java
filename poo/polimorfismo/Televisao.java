package poo.polimorfismo;

public class Televisao extends Produto {
    public  Televisao(String nome, double valor){
        super(nome, valor);
        
    }

    @Override
    public double calcularImposto(){
        System.out.println("Calculando imposto da televisao");
    
    return this.valor * 0.21;
}

}
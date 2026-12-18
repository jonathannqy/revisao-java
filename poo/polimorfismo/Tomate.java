package poo.polimorfismo;

public class Tomate extends Produto {
    private String DataValidade;

    public Tomate(String nome, double valor){
        super(nome, valor);
    }

    public String getDataValidade(){
        return this.DataValidade;
    }

    public void setDataValidade(String DataValidade){
        this.DataValidade = DataValidade;
    }

    @Override
    public double calcularImposto(){
        System.out.println("Calculando imposto da tomate...");
        return this.valor * 0.06;
    }
    
}

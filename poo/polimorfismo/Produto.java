package poo.polimorfismo;

public abstract class Produto implements Taxavel{
    protected String nome;
    protected double valor;

    public Produto(String nome, double valor){
        this.nome = nome;
        setValor(valor);
    }

    public void setValor(double valor){
        if(valor < 0){
            return;
        }
    
        this.valor = valor;
    
    }

    public String getNome(){
        return this.nome;
    }

    public double getValor(){
        return this.valor;
    }
}
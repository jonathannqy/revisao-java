package poo.polimorfismo;

public class ProdutoFisico implements Tributavel {
    private String nome;
    private double preco;

    public ProdutoFisico(String nome, double preco){
        this.nome = nome;
        setPreco(preco);
    }

    public String getNome(){
        return this.nome;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public double getPreco(){
        return this.preco;
    }

    public void setPreco(double preco){
        if(preco < 0){
            System.out.println("Não é permitido numero negativo.");
            return;
        }

        this.preco = preco;
    }

    @Override
    public double calcularImposto(){
        return this.preco * 0.15;
    }
    

    @Override
    public String toString(){
        return "Nome: " + this.nome + " Preço: " + this.preco + " Imposto: " + calcularImposto();
    }
}

package poo.polimorfismo;

public class LicencaDigital implements Promocional, Tributavel {
    private String nome;
    private double preco;

    public LicencaDigital(String nome, double preco){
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
    public void aplicarDesconto(double percentual) {
        if(percentual <= 0 || percentual > 50){
            System.out.println("Use entre 1% e 50%");
            return;
        }
        
        double desconto = this.preco * (percentual/100);
        this.preco = this.preco - desconto;
       
    }

    @Override
    public double calcularImposto(){
        return this.preco * 0.05;
    }
    

    @Override
    public String toString(){
        return "Licenca:  " + this.nome + " Preço: " + this.preco + " Imposto: " + calcularImposto();

}

}

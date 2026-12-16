package poo.encapsulamento;

public class Item {
    private int id;
    private String nome;
    private int quantidade;
    private double preco;

    public int getId(){
        return this.id;
    }

    public void setId(int id){
        this.id = id;
    }

    public String getNome(){
        return this.nome;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public int getQuantidade(){
        return this.quantidade;
    }

    public void setQuantidade(int  quantidade){
        if(quantidade < 0){   
    System.out.println("Quantidade inválida");
    return;
}    
    this.quantidade = quantidade;
    }

    public double getPreco(){
        return this.preco;
    }
   
    public void setPreco(double preco){
      if(preco < 0){
        System.out.println("Preco invalido");
        return;
      }

      this.preco = preco;
    }
}

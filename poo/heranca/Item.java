package poo.heranca;

public class Item {
    private int id;
    private String nome;
    private int quantidade;
    private double preco;

    public Item(int id, String nome, int quantidade, double preco){
        this.id = id;
        this.nome = nome;
        setPreco(preco);
        setQuantidade(quantidade);
         
    }

        public int getId(){
            return this.id;
        }
        
        public String getNome(){
            return this.nome;
        }

        public int getQuantidade(){
            return this.quantidade;
        }

        public double getPreco(){
            return this.preco;
        }

        public void setId(int id){
          this.id = id;
        }

        public void setNome(String nome){
            this.nome = nome;
        }

        public void setQuantidade(int quantidade){
            if(quantidade < 0){
                return;
            }

            this.quantidade = quantidade;
        }

        public void setPreco(double preco){
            if(preco < 0){
                return;
            }
            this.preco = preco;
        }

        @Override
        public String toString(){
            return "ID: " + this.id + "| Nome: " + this.nome + "| Quantidade: " + this.quantidade + "| Preco: " + this.preco + " R$";
        }

    }


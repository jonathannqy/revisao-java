package collections;

public class ItemEstoque {
    private int id;
    private String nome;
    private double preco;

    public ItemEstoque(int id, String nome, double preco){
        this.id = id;
        this.nome = nome;
        setPreco(preco);
    }

    public void setPreco(double preco) {
        if(preco < 0 ){
            throw new IllegalArgumentException("Preço não pode ser negativo");
        }
        this.preco = preco;
    }

    @Override
    public String toString(){
        return "ID: " +this.id + " | " + " Nome: " + this.nome + " | " + " Preco: " + this.preco;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + id;
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        ItemEstoque other = (ItemEstoque) obj;
        if (id != other.id)
            return false;
        return true;
    }

    

    
}

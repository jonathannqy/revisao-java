package poo.heranca;

public class ItemPerecivel extends Item {
    private String dataValidade;
    
    public ItemPerecivel(int id, String nome, int quantidade, double preco, String dataValidade){
        super(id, nome, quantidade, preco);
        this.dataValidade = dataValidade;
    }

    public String getDataValidade(){
        return this.dataValidade;
    }

    public void setDataValidade(String dataValidade){
        this.dataValidade = dataValidade;
    }

    @Override
    public String toString(){
        return super.toString() + " | " + "Data de validade: " + this.dataValidade;
    }
}

package poo.heranca;

public class ItemDigital extends Item{
    private double TamanhoEmMB;
    
    public ItemDigital(int id, String nome, int quantidade, double preco, double TamanhoEmMB){
        super(id, nome, quantidade, preco);
        setTamanhoEmMB(TamanhoEmMB);
    }

    public double getTamanhoEmMB(){
        return this.TamanhoEmMB;
    }

    public void setTamanhoEmMB(double TamanhoEmMB){
        if(TamanhoEmMB <= 0){
            return;
        }

        this.TamanhoEmMB = TamanhoEmMB;
    }

    @Override
    public String toString(){
        return super.toString() + " | " + "Tamanho: " + this.TamanhoEmMB + "MB";
    }


}

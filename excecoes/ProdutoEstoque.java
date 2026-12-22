public class ProdutoEstoque {
    private String nome;
    private double preco;
    private int quantidade;

    public ProdutoEstoque(String nome, double preco, int quantidade){
        this.nome = nome;
        setPreco(preco);
        setQuantidade(quantidade);
    }

    public void setPreco(double preco){
        if(preco <= 0){
            throw new IllegalArgumentException("Preco tem que ser maior que zero");
        }
            this.preco = preco;
        }

        public void setQuantidade(int quantidade){
            if(quantidade < 0){
                throw new IllegalArgumentException("Quantidade nao pode ser negativa");
            }
            this.quantidade = quantidade;
    }

    public void vender(int quantidadeVendida){
        if(quantidadeVendida <= 0){
            throw new IllegalArgumentException("Quantidade negativa");
        }

        else if(quantidadeVendida > this.quantidade){
            throw new EstoqueInsuficienteException("Estoque insuficiente. Disponivel: " + this.quantidade + "  Solicitado: " + quantidadeVendida);
        }
        
        else{
            this.quantidade -= quantidadeVendida;
        }
    
    }


}

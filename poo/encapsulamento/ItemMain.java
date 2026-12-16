package poo.encapsulamento;

public class ItemMain {
    public static void main(String[] args) {
        Item item = new Item();
        item.setId(1);
        item.setNome("Escova");
        item.setQuantidade(3);
        item.setPreco(10.00);

        ItemResumo resumo = new ItemResumo(item.getNome(), item.getPreco());

        System.out.println("Produto: " +  resumo.nome());
        System.out.println("Preco: " + resumo.preco());
        System.out.println(resumo);
    }
}

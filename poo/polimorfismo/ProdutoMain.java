package poo.polimorfismo;

public class ProdutoMain {
    public static void main(String[] args) {
        Computador computador = new Computador("Positivo", 1700);
        Tomate tomate = new Tomate("Ciciliano", 13);
        Produto produto = new Computador("Ryzen 7", 1300);
        
        CalculadoraImposto.CalculadoraImpostoComputador(computador);
        System.out.println("==============");
        CalculadoraImposto.CalculadoraImpostoTomate(tomate);
        System.out.println("===============");

        System.out.println(produto.calcularImposto());
        Produto produto2 = new Tomate("Novo", 14);
        System.out.println(produto2.calcularImposto());

    }
}

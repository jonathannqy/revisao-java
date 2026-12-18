package poo.polimorfismo;

public class ProdutoMain {
    public static void main(String[] args) {
        Computador computador = new Computador("Positivo", 1700);
        Tomate tomate = new Tomate("Ciciliano", 13);
        CalculadoraImposto.CalculadoraImpostoComputador(computador);
        System.out.println("==============");
        CalculadoraImposto.CalculadoraImpostoTomate(tomate);
        

    }
}

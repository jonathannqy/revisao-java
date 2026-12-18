package poo.polimorfismo;

public class ProdutoMain {
    public static void main(String[] args) {
        Computador computador = new Computador("Positivo", 1700);
        Tomate tomate = new Tomate("Siciliano", 13);
        Produto produto = new Computador("Ryzen 7", 1300);
        Televisao tv = new Televisao("Smart TV", 2300);
         
        
        CalculadoraImposto.CalculadoraImposto(computador);
        System.out.println("==============");
        CalculadoraImposto.CalculadoraImposto(tomate);
        System.out.println("===============");
        CalculadoraImposto.CalculadoraImposto(tv);

        

    }
}

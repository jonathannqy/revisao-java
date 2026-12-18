package poo.polimorfismo;

import poo.polimorfismo.Servico.CalculadoraImposto;

public class ProdutoMain {
    public static void main(String[] args) {
        Computador computador = new Computador("Positivo", 1700);
        Tomate tomate = new Tomate("Siciliano", 13);
        Televisao tv = new Televisao("Smart TV", 2300, 55);
        tomate.setDataValidade("13/08/2026");
        
        CalculadoraImposto.CalculadoraImposto(computador);
        System.out.println("==============");
        CalculadoraImposto.CalculadoraImposto(tomate);
        System.out.println("===============");
        CalculadoraImposto.CalculadoraImposto(tv);

        

    }
}

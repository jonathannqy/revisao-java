package poo.polimorfismo.Servico;

import poo.polimorfismo.Produto;
import poo.polimorfismo.Televisao;
import poo.polimorfismo.Tomate;

public class CalculadoraImposto {

    public static void CalculadoraImposto(Produto produto){
        System.out.println("Relatorio de imposto: ");
        double imposto = produto.calcularImposto();
        System.out.println("Produto: " +produto.getNome());
        System.out.println("Valor: " +produto.getValor());
        System.out.println("Imposto a ser pago: " +imposto);
 

        if(produto instanceof Tomate){
        Tomate tomate = (Tomate) produto;
        System.out.println("Data de validade: " +tomate.getDataValidade());
        }

        if(produto instanceof Televisao){
        Televisao tv = (Televisao) produto;
        System.out.println("Polegadas: " +tv.getPolegadas());
        }
    }
}

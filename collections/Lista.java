package collections;

import java.util.ArrayList;
import java.util.List;

public class Lista {
    public static void main(String[] args) {
    List<String> nomes = new ArrayList<>();
    List<String> nomes2 = new ArrayList<>();
    nomes.add("Jonathan");
    nomes.add("Souza");
    nomes2.add("Lucas");
    nomes2.add("Juan");

    nomes.addAll(nomes2);
    

    for(String nome : nomes){
    System.out.println(nome);
    }
    
    nomes.add("Pedro");
    System.out.println("============================");
    for(int i = 0; i < nomes.size(); i++){
        System.out.println(nomes.get(i));
    }

    List<Integer> numeros = new ArrayList<>();

    numeros.add(6);
    numeros.add(7);

    for(int numero : numeros){
        System.out.println(numero);
    }
    
    for(int i = 0; i < numeros.size(); i++){
        System.out.println(numeros.get(i));
    }

    }
}

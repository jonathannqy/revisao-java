package collections;

import java.util.ArrayList;
import java.util.List;

public class Lista {
    public static void main(String[] args) {
    List<String> nomes = new ArrayList<>();
    nomes.add("Jonathan");
    nomes.add("Souza");
    

    for(String nome : nomes){
    System.out.println(nome);
    }
    
    nomes.add("Pedro");
    System.out.println("============================");
    for(int i = 0; i < nomes.size(); i++){
        System.out.println(nomes.get(i));
    }
    }
}

package collections;

import java.util.ArrayList;
import java.util.List;

public class CatalogoMain {
    public static void main(String[] args) {
        ItemEstoque i1 = new ItemEstoque(1, "Teclado Mecânico", 200.0);
        ItemEstoque i2 = new ItemEstoque(2, "Monitor", 700.0);
        
        ItemEstoque i3 = new ItemEstoque(3, "Headset", 150.0);
        List<ItemEstoque> catalogo = new ArrayList<>();
        catalogo.add(i1);
        catalogo.add(i2);
        catalogo.add(i3);

        for (ItemEstoque item : catalogo) {
            System.out.println(item);
        }
        System.out.println("Tamanho da lista: " + catalogo.size());


        ItemEstoque i4 = new ItemEstoque(3, "Outro headset", 500.0);

        if (catalogo.contains(i4)) {
            System.out.println("ID já pertence a outro produto.");
        } else {
            catalogo.add(i4);
            System.out.println("ID novo adicionado: " + i4);
        }

        ItemEstoque busca = new ItemEstoque(99, "", 0.0);
        int indexBusca = catalogo.indexOf(busca);
        System.out.println("Índice do ID 99: " + indexBusca);

        if (indexBusca != -1) {
            System.out.println(catalogo.get(indexBusca));
        } else {
            System.out.println("Produto não encontrado.");
        }

        boolean removeu = catalogo.remove(new ItemEstoque(1, "", 0.0));
        System.out.println("Removeu ID 1? " + removeu);

        for (ItemEstoque item : catalogo) {
            System.out.println(item);
        }
        System.out.println("Tamanho final: " + catalogo.size());
    }
}
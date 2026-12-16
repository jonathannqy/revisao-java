package poo.heranca;

public class ItemMain {
    public static void main(String[] args) {

        Item item = new Item(1, "Teclado Mecanico", 3, 100);
        ItemPerecivel item02 = new ItemPerecivel(2, "Cafe Especial", 5, 13, 
        "14/12/2026");
        ItemDigital item03 = new ItemDigital(3, "Windows 11", 3, 130, 5400);
                
        System.out.println(item);
        System.out.println("===============================");
        System.out.println(item02);
        System.out.println("===============================");
        System.out.println(item03);  
    }
}

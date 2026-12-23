package collections;

import java.util.ArrayList;
import java.util.List;

public class SmartphoneMain {
    public static void main(String[] args) {
        Smartphone s1 = new Smartphone("Iphone", 15);
        Smartphone s2 = new Smartphone("Samsung", 10);
        Smartphone s3 = new Smartphone("Xiaomi", 13);

        List<Smartphone> smartphone = new ArrayList<>();
        smartphone.add(s1);
        smartphone.add(s2);
        smartphone.add(s3);

        for(Smartphone smartphones : smartphone){
            System.out.println(smartphones);
        }

        Smartphone s4 = new Smartphone("Iphone", 15);
       
        if(!smartphone.contains(s4)){
            System.out.println("Celular nao está na lista");
        }
        else{
            System.out.println("Celular encotrado!");
        }


        

         


        

    }
}

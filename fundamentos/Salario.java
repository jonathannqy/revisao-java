package fundamentos;
import java.util.Scanner;

public class Salario {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        float salario;
        float taxa = 0;
        
        System.out.println("Informe seu salario: ");
        salario = scanner.nextFloat();
        
        if(salario >= 0 && salario <= 34712){
        System.out.println("Sua taxa é de 9.7%");
        taxa = salario * (9.7f/100);
        salario = salario - taxa;
        }
        
        else if(salario <= 68507){
            System.out.println("Sua taxa é de 37,35%");
            taxa = salario * (37.35f/100);
            salario = salario - taxa;
        }

        else{
            System.out.println("Sua taxa é de 49,50%");
            taxa = salario * (49.50f/100);
            salario = salario - taxa;
        }

        System.out.println("Seu novo salario é de: " + salario);
        
     scanner.close();


    }
}

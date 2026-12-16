package fundamentos;
import java.util.Scanner;

public class SwitchExercicio {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int opcao;
        
        
        System.out.println("Informe a opção desejada de 1 a 7: ");
        opcao =  scanner.nextInt();
       
        switch (opcao) {
            case 1:
                System.out.println("Domingo! Fim de semana");
                break;
            case 2:
                System.out.println("Segunda-Feira! Dia util");
                break;
            case 3:
                System.out.println("Terca-Feira! Dia util");
                break;
            case 4: 
                System.out.println("Quarta-Feira! Dia util");
                break;
            case 5:
                System.out.println("Quinta-Feira! Dia util");
                break;
            case 6:
                System.out.println("Sexta-Feira! Dia util");
                break;
            case 7:
                System.out.println("Sábado! Fim de semana.");
                break;
            default:
                System.out.println("Opcao inválida");
                break;
        }
    
        scanner.close();
    }
    }

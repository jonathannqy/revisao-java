import java.time.format.SignStyle;
import java.util.Scanner;
public class RevisaoScanner {
    public static void main(String[] args){
        String nome;
        String disciplina;
        double nota;
        int frequencia;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Informe seu nome: ");
        nome = scanner.nextLine();

        System.out.println("Informe a disciplina: ");
        disciplina = scanner.nextLine();

        System.out.println("Informe sua nota: ");
        nota = scanner.nextDouble();

        System.out.println("Informe a frequencia: ");
        frequencia = scanner.nextInt();



        System.out.println("=============================");
        System.out.println("Disciplina: " +disciplina);
        System.out.println("Aluno: " +nome+ " | nota: " +nota+ " | frenquencia: " +frequencia);
        System.out.println("=============================");

        if(nota < 0 || nota > 10 || frequencia < 0 || frequencia > 10){
         System.out.println("Nota ou frenquencia inválidos");
        }

        else if(nota >= 7 && frequencia >= 75){
            System.out.println("Aprovado!");
        }

        else if(nota >= 3 && frequencia >= 75){
            System.out.println("Em recuperação!");
        }

        else{
         System.out.println("Reprovado!");
        }
     
        scanner.close();
    }

}
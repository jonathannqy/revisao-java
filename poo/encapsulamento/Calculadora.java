package poo.encapsulamento;
public class Calculadora {

    public void somardoisnumeros(int a, int b){
    System.out.println("Soma: " + (a + b));
    }

    public void subtrairdoisnumeros(int a, int b){
        System.out.println("Subtracao: " + (a-b));
    }

    public void multiplicardoisnumeros(int a, int b){
        System.out.println("Multiplicacao: " + (a*b));
    }

    // Funcoes void(sem retorno)


    //Funcao com retorno
    public float divisaodoisnumeros(float a, float b){
        
        if(b == 0){
            System.out.println("Indeterminacao. Não pode!");
            return 0;
        }

        float result = a / b;
        return result;
    }
}

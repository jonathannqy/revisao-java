package poo.encapsulamento;
public class CalculadoraMain {
    public static void main(String[] args){
        Calculadora calc = new Calculadora();

        calc.somardoisnumeros(10, 20);
        //output: 30.

        calc.subtrairdoisnumeros(50, 30);
        //output: 20

        calc.multiplicardoisnumeros(3, 5);
        //output: 15
        
       float resultado = calc.divisaodoisnumeros(10f, 3f);
       System.out.println("Valor da divisao: " + resultado);
       //output: 3.33
    }
}

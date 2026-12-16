package poo.encapsulamento;

public class CarroMain {
    public static void main(String[] args) {
        Carro carro = new Carro();
        Carro carro02 = new Carro();

        carro.nome = "Fiat";
        carro.modelo = "Palio";
        carro.ano = 2010;

        carro02.nome = "Jeep";
        carro02.modelo = "Compass";
        carro02.ano = 2027;
        
        System.out.println("Carro 01: ");
        System.out.println(carro.nome + " " + carro.modelo + " " + carro.ano);

        System.out.println("======================");
        System.out.println("Carro 02: ");
        System.out.println(carro02.nome + " " + carro02.modelo + " " + carro02.ano);
    }
}

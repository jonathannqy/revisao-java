package poo.encapsulamento;

public class FuncionarioMain {
    public static void main(String[] args){
        Funcionario func01 = new Funcionario();
        Funcionario func02 = new Funcionario();

        func01.setNome("João");
        func01.setIdade(25);
        func01.setSalario(new double[]{1200, 987.32, 2000});

        func02.setNome("Guilherme");
        func02.setIdade(25);
        func02.setSalario(new double[]{2000, 3000, 3300});
        
        func01.imprimir();
        func01.getMedia();
        
        System.out.println("==================");
        
        func02.imprimir();
        func02.getMedia();
    }
}

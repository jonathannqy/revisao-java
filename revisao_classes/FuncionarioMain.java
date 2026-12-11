package revisao_classes;

public class FuncionarioMain {
    public static void main(String[] args){
        Funcionario func01 = new Funcionario();
        Funcionario func02 = new Funcionario();

        func01.nome = "João";
        func01.idade = 25;
        func01.salario = new float[]{1234, 2553, 3515};

        func02.nome = "Guilherme";
        func02.idade = 23;
        func02.salario = new float[]{2000, 3000, 3300};
        
        func01.imprimir();
        
        System.out.println("==================");
        
        func02.imprimir();
    }
}

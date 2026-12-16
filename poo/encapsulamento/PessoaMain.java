package poo.encapsulamento;
public class PessoaMain {
    public static void main(String[] args){
        Pessoa pessoa = new Pessoa();

        pessoa.setNome("Jonathan");
        pessoa.setIdade(19);
        pessoa.imprimir();
        //uso com set

        System.out.println("=====================");
        System.out.println(pessoa.getNome());
        //uso com get


    }
    
}

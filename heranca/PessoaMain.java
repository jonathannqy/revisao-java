package heranca;

public class PessoaMain {
    public static void main(String[] args) {
        EnderecoPessoa endereco = new EnderecoPessoa();
        EnderecoPessoa endereco02 = new EnderecoPessoa();
        endereco.setCep("6700000");
        endereco.setRua("Arizona");
        endereco02.setRua("Paulista");
        endereco02.setCep("45000000");


        Pessoa pessoa = new Pessoa();
        
        pessoa.setCpf("545.104.590-67");
        pessoa.setNome("Neymar");
        pessoa.setEndereco(endereco);

        pessoa.imprimir();
        System.out.println("=================");

        Funcionario funcionario  = new Funcionario();
        funcionario.setNome("Richard");
        funcionario.setCpf("515.634.315-25");
        funcionario.setEndereco(endereco02);
        funcionario.setSalario(4200);
        funcionario.imprimir();
    }
}

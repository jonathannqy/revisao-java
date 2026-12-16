package heranca;

public class Pessoa {
    private String nome;
    private String cpf;
    private EnderecoPessoa endereco;

    
    public void imprimir(){
        System.out.println(getNome());
        System.out.println(getCpf());
        System.out.println(endereco.getRua() + " | " + endereco.getCep());
    }
    
    
    public String getNome(){
        return this.nome;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public String getCpf(){
        return this.cpf;
    }

    public void setCpf(String cpf){
        this.cpf = cpf;
    }

    public EnderecoPessoa getEndereco(){
        return this.endereco;
    }

    public void setEndereco(EnderecoPessoa endereco){
        this.endereco = endereco;
    }
}

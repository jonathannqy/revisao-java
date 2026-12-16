package poo.heranca;

public class Pessoa {
    private String nome;
    private String cpf;
    private EnderecoPessoa endereco;

    public Pessoa(String nome){
        this.nome = nome;
    }

    public Pessoa(String nome, String cpf){
        this(nome);
        this.cpf = cpf;
    }

    
    public void imprimir(){
        System.out.println("Nome: " +getNome());
        System.out.println("CPF: " +getCpf());
        System.out.println("Rua: "  + endereco.getRua() + " | " + "CEP: " + endereco.getCep());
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

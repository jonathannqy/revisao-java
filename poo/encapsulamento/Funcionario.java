package poo.encapsulamento;

public class Funcionario {
    private String nome;
    private int idade;
    private double[] salario;
    private double media = 0;

public void imprimir(){
   
    if(salario == null){
    return;
   }

    System.out.println(this.nome);
    System.out.println(this.idade);
    
    for (double salarios : salario) {
        System.out.println("Salarios: " + salarios);
    }
    mediasalario();
}

public void mediasalario(){
    
    if(salario == null){
        return;
    }

    for (double f : salario) {
        media += f;
    }
    media = media / salario.length;
    System.out.println("Media salarial: " +media);
}
public String getNome(){
    return this.nome;
}

public int getIdade(){
    return this.idade;
}

public double[] getSalario(){
    return this.salario;
}

public double getMedia(){
    return this.media;
}

public void setNome(String nome){
    this.nome = nome;
}

public void setIdade(int idade){
    if(idade < 0){
        System.out.println("Idade invalida");
        return;
    }

    this.idade = idade;
}

public void setSalario(double[] salario){
    this.salario = salario;
}



}

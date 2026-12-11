package revisao_classes;

public class Funcionario {
    public String nome;
    public int idade;
    public float[] salario;

public void imprimir(){
   
    if(salario == null){
    return;
   }

    System.out.println(this.nome);
    System.out.println(this.idade);
    
    for (float salarios : salario) {
        System.out.println("Salarios: " + salarios);
    }
    mediasalario();
}

public void mediasalario(){
    
    if(salario == null){
        return;
    }

    float soma = 0;
    float media = 0;
;
    for (float f : salario) {
        soma =+ f;
    }
    media = soma / salario.length;
    System.out.println("Media salarial: " +media);
}
}

package poo.encapsulamento;
public class EstudanteMain {
    public static void main(String[] args) {
        Estudante estudante = new Estudante(); //Instanciação de um objeto do tipo estudante
        estudante.nome = "Jonathan";
        estudante.idade = 19;
        estudante.sexo = 'M';

        System.out.println(estudante.nome);
        System.out.println(estudante.idade);
        System.out.println(estudante.sexo);
    }
}

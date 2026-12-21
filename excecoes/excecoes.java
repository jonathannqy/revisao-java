package excecoes;

public class excecoes{
    public static void main(String[] args) {
        try{

        }catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        

        System.out.println(divisao(1, 0));
    }

    public static int divisao(int a, int b){
        if(b == 0){
            throw new IllegalArgumentException("Erro. Nao pode dividir por zero");
        }
        return a/b;
    }
}
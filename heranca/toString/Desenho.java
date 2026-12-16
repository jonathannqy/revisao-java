package heranca.toString;

public class Desenho extends Object {
    private String nome;

    
    
    public Desenho(String nome){
        this.nome = nome;
    }   

    public String getNome(){
        return this.nome;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

   @Override
    public String toString(){
        return "Anime: " + getNome();
    } 
}

package revisao_construtores;

public class Desenho {
    private String nome;
    private String tipo;
    private int episodios;
    private int ano;
    
    public Desenho(String nome, String tipo, int episodios){
        this.nome = nome;
        this.tipo = tipo;
        this.episodios = episodios;
    }

    public Desenho(String nome, String tipo, int episodios, int ano){
        this(nome, tipo, episodios);
        this.ano = ano;
    }
    
    public void imprimir(){
        if(getNome() != null){
            System.out.println("Nome: " + getNome());
        }

        System.out.println("Tipo: " + getTipo());
        System.out.println("Quantidade de episodios: " + getEpisodios());

        if(getAno() != 0){
            System.out.println("Ano: " + getAno());
        }
     }

    public String getNome(){
        return this.nome;
    }

    public String getTipo(){
        return this.tipo;
    }

    public int getEpisodios(){
        return this.episodios;
    }

    public int getAno(){
        return this.ano;
    }
}

package poo.polimorfismo.Servico;

import poo.polimorfismo.repositorio.Repositorio;

public class RepositorioBancoDeDados implements Repositorio {
    @Override
    public void salvar(){
        System.out.println("Salavando no Banco de Dados");
    }
}

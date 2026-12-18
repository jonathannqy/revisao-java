package poo.polimorfismo.Servico;

import poo.polimorfismo.repositorio.Repositorio;

public class RepositorioArquivo implements Repositorio{
@Override
public void salvar(){
    System.out.println("Salvando em um arquivo");
}
}
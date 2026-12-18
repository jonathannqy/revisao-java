package poo.polimorfismo;

import poo.polimorfismo.Servico.RepositorioArquivo;
import poo.polimorfismo.Servico.RepositorioBancoDeDados;
import poo.polimorfismo.repositorio.Repositorio;

public class RepositorioMain {
    public static void main(String[] args) {
            Repositorio repositorio = new RepositorioArquivo();
            repositorio.salvar();
    }
}

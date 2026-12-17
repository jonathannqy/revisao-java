package poo.interfaces;

public class FileLoader implements DataLoader {
    @Override
    public void load(){
        System.out.println("Carregando dentro de um arquivo");
    }
}

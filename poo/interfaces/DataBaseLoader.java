package poo.interfaces;

public class DataBaseLoader implements DataLoader{
   
    @Override
   public void load(){
    System.out.println("Carregando dentro do banco de dados");
   }

}

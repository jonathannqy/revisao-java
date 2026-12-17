package poo.interfaces;

public class DataBaseLoader implements DataLoader, DataRemover{
   
    @Override
   public void load(){
    System.out.println("Carregando dentro do banco de dados");
   }

   @Override
   public void remove(){
    System.out.println("Removendo dentro do banco de dados");
   }

   @Override
   public void CheckPermission(){
    System.out.println("Checando permissoes no banco de dados");
   }

   public static void retrieveMaxDataSize(){
    System.out.println("Dentro da retrieveMaxDataSize na classe DataBaseLoader");
 }

}

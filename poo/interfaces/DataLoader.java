package poo.interfaces;

public interface DataLoader {
 public abstract void load();
 
 default void CheckPermission(){
    System.out.println("Fazendo checagem de permissoes");
 }
     
}

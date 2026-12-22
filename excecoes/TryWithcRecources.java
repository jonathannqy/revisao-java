import java.io.Reader;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TryWithcRecources{
    public static void main(String[] args) {
        ;
    }

    public static void lerArquivo(){
        try(BufferedReader reader = new BufferedReader(new FileReader("teste.txt"))){
          String linha;
            while ((linha = reader.readLine()) != null) {
            System.out.println(linha);
          }
          
        }catch(IOException e){
            System.out.println("Erro ao ler arquivo: " +e.getMessage());
        }
        

    }
}
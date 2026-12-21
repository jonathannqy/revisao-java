package excecoes;

public class RuntimeException {
    public static void main(String[] args) {
        // Checked: verificadas pelo compilador (Exception fora de RuntimeException). Se não forem tratadas (try/catch) ou declaradas (throws), o código não compila.

        // Unchecked: não são verificadas pelo compilador (RuntimeException e subclasses; Error também é unchecked).
        // Geralmente indicam erro de lógica/programação ou argumentos inválidos.

        Object object = null;
        System.out.println(object.toString());
        //Runtime Exception (NullPointerException)

        int[] nums = {1,2};
        System.out.println(nums[2]);
        //ArrayIndexException

        

        
    }
}

package fundamentos;
public class RevisaoSintaxe {
    public static void main(String[] args){
    //int, double, float, string, char, byte, short, long, boolean (variable types)

    String name = "Jonathan";
    int age = 19;
    int rammemory = 16;
    double estimatedprice = 2500.00;
    char os = 'L';
    boolean linuxuser = true;
    int newprice = (int) estimatedprice; //Casting

    String report = "Developer name: " + name + " age: " + age +
    " Setup price: " + estimatedprice + " memory ram size: " + rammemory + " OS is: " + os + " is he use Linux? " + linuxuser + " new price of computer: " + newprice; 

    System.out.println(report);
    
    }
}
 
public class RevisaoSintaxe {
    public static void main(String[] args){
    //int, double, float, string, char, byte, short, long, boolean (variable types)

    String name = "Jonathan";
    int age = 19;
    int ramMemory = 16;
    double estimatedPrice = 2500.00;
    char OS = 'L';
    boolean LinuxUser = true;
    int newPrice = (int) estimatedPrice; //Casting

    String report = "Developer name: " + name + " age: " + age +
    " Setup price: " + estimatedPrice + " memory ram size: " + ramMemory + " OS is: " + OS + " is he use Linux? " + LinuxUser + " new price of computer: " + newPrice; 

    System.out.println(report);
    
    }
}
 
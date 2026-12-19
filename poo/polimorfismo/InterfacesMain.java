package poo.polimorfismo;

public class InterfacesMain {
    public static void main(String[] args) {
        Tributavel teclado = new ProdutoFisico("Teclado Mecanico", 200);
        ExibirTributo(teclado);
        LicencaDigital ide = new LicencaDigital("IDE Pro", 100);
        ide.aplicarDesconto(80);
        ide.aplicarDesconto(20);
        ExibirTributo(ide);
    
    }

    public static void ExibirTributo(Tributavel item){
        System.out.println(item);
        System.out.println("Imposto: " + item.calcularImposto());
        System.out.println("============================");
    }
}

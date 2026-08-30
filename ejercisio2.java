package ejercisios;
import java.util.Scanner;

public class ejercisio2 {
    public static void main(String[] args) {
        final double iva=1.21;
        Scanner scanner=new Scanner(System.in);
        System.out.println("precio del producto: ");
        Double precio=Double.parseDouble(scanner.nextLine());
        double lucio= precio *iva;
        System.out.println("El precio final de tu producto es: "+lucio);
    }

}

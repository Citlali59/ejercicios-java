package ejercisios;
import java.util.Scanner;

public class Ejercisio {
   public static void main(String[] args) {
        Scanner Scanner=new Scanner(System.in);
        System.out.println("ingrese un numero");
        int numero=Integer.parseInt(Scanner.nextLine());
        if (numero % 2==0){
            System.out.println("es divicible entre 2");
        }else{
            System.out.println("no es divisible entre 2");
        } 
    }
    
}

package ejercisios;

public class Ejercisio5 {
    public static void main(String[] args) {
        int numero=1;
        while(numero<=100){
            if (numero % 2==0){
                System.out.println("el numero: "+numero +" es divisible entre 2");
            }else if  (numero%2==0){
                System.out.println("El numero: "+numero+" no es divisible entre 2");
            }else if (numero%3==0){
                System.out.println("el numero: "+ numero +" es divisible entre 3");
            }else{
                System.out.println("El numero: "+ numero +" no es divisible entre 3");
            }
            numero++;
        }
    }
    
}

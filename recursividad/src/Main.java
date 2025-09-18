import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un nùmero entero: ");
        int n = sc.nextInt();
        int resultado = factorialRec(n);
        System.out.println("El factorial es: " + resultado);
    }
    public static int factorialRec(int n){
        if (n==1){
            return 1;
        }else{
            return n * factorialRec(n-1)    ;
        }
    }
}
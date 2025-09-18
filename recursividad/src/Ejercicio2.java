import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un número entero: ");
        int n = sc.nextInt();
        int resultado = SumatoriaNum(n);
        System.out.println("La sumatoria de 1 hasta " + n + " es " + resultado );
    }
    public static int SumatoriaNum(int n){
        if (n==0){
            return 0;
        }else{
            return n + SumatoriaNum(n-1);
        }
    }
}

import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, inv = 0;
        System.out.print("Ingrese un número entero: ");
        n = sc.nextInt();
        Ejercicio4 numInv = new Ejercicio4();
        System.out.println("El número invertido es: " + numInv.Invertido(n, inv));
    }
    int Invertido(int n, int inv){
        if (n > 0){
            return Invertido(n/10, n%10 + inv*10);
        }else{
            return inv;
        }
    }
}

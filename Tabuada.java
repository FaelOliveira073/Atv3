import java.util.Scanner;

public class Tabuada {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Entrando valores
        System.out.println("Insira um número: ");
        int n = sc.nextInt();


        //Mostrando valores
        for (int m = 1; m <= 10; ++m){
            System.out.println("A tabuada do "+ n + " é: " + n * m );
        }
    sc.close();
    }
}

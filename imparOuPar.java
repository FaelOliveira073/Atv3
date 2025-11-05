import java.util.Scanner;

public class imparOuPar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Solicitando um numero ao usuario
        System.out.println("Digite um numero");
        int numero = sc.nextInt();
        // Verificando se o numero é impar ou par
        if (numero % 2 == 0) {
            System.out.println("Seu numero é par");
        }
        else
        {
            System.out.println("Seu numero é impar");
        }
        sc.close();
    }
}
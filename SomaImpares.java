import java.util.Scanner;

public class SomaImpares {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número N: ");
        int n = sc.nextInt();
        int soma = 0;

        for (int i = 1; i <= n; i++) {
            if (i % 2 != 0) soma += i;
        }

        System.out.println("Soma dos números ímpares até " + n + " = " + soma);
        sc.close();
    }
}

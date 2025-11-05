import java.util.Scanner;

public class SomaAteN {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);

       //Entrando os valores
        System.out.println("Insira um número: ");
        int n = sc.nextInt();
        int soma = 0;

        for (int m=1; m<=n; m++) {
            soma += m;
        }
        System.out.println("A soma dos números de 1 até " + n + " é igual a: " + soma);
    }
}

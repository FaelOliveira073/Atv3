import java.util.Scanner;

public class somaSimples {
    public static void main(String[] args) {
        // Importando o scanner
        Scanner sc = new Scanner(System.in);
        // Solicitando os números
        System.out.println("Digite um número: ");
        int numeroUm = sc.nextInt();
        System.out.println("Digite outro número: ");
        int numeroDois = sc.nextInt();
        // Monstrando a soma
        System.out.println("A soma dos dois números é " + (numeroUm + numeroDois));
    }
}

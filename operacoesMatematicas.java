import java.util.Scanner;

public class operacoesMatematicas {
    public static void main(String[] args) {
        // Importando o scanner
        Scanner sc = new Scanner(System.in);
        // Solicitando os números
        System.out.println("Digite um número: ");
        int numeroUm = sc.nextInt();
        System.out.println("Digite outro número: ");
        int numeroDois = sc.nextInt();
        // Monstrando as operações
        System.out.println("A soma dos dois números é " + (numeroUm + numeroDois));
        System.out.println("A subtração dos dois números é " + (numeroUm - numeroDois));
        System.out.println("A multiplicação dos dois números é " + (numeroUm * numeroDois));
        System.out.println("A divisão dos dois números é " + (numeroUm / numeroDois));
    }
}



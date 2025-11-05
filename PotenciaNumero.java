import java.util.Scanner;

public class PotenciaNumero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite a base: ");
        int base = sc.nextInt();
        System.out.print("Digite o expoente: ");
        int exp = sc.nextInt();

        int resultado = 1;
        for (int i = 1; i <= exp; i++) {
            resultado *= base;
        }

        System.out.println(base + " elevado a " + exp + " = " + resultado);
        sc.close();
    }
}
import java.util.Scanner;

public class CaixaEletronico {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o valor do saque: ");
        int valor = sc.nextInt();

        int cem = valor / 100;
        valor %= 100;
        int cinquenta = valor / 50;
        valor %= 50;
        int vinte = valor / 20;
        valor %= 20;
        int dez = valor / 10;
        valor %= 10;
        int cinco = valor / 5;

        System.out.println("Notas de 100: " + cem);
        System.out.println("Notas de 50: " + cinquenta);
        System.out.println("Notas de 20: " + vinte);
        System.out.println("Notas de 10: " + dez);
        System.out.println("Notas de 5: " + cinco);

        sc.close();
    }
}
import java.util.Scanner;

public class AnalizarNumero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Insirir número
        System.out.println("Insira um número: ");
        int n = sc.nextInt();

        //Mostrar analize do número
        if (n>0) {
            System.out.println("O número " + n + " é positivo");
        } else if (n<0) {
            System.out.println("O número " + n + " é negativo");
        } else if (n==0) {
            System.out.println("O número " + n + " é igual a 0");
        }
    }
}

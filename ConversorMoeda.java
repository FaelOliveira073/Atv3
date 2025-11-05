import java.util.Scanner;

public class ConversorMoeda {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o valor em reais: ");
        double reais = sc.nextDouble();

        double dolar = reais / 5.50;
        double euro = reais / 6.00;

        System.out.println("Em dólares: " + dolar);
        System.out.println("Em euros: " + euro);

        sc.close();
    }
}
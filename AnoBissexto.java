import java.util.Scanner;
import java.time.Year;

public class AnoBissexto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Insirir ano
        System.out.println("Insira um ano: ");
        int ano = sc.nextInt();

        //Mostrar se o ano é bissexto ou não
        if (Year.isLeap(ano)) {
            System.out.println("O ano " + ano + " é bissexto");
        } else {
            System.out.println("O ano " + ano + " não é bissexto");
        }
    }
}

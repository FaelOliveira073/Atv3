import java.awt.*;
import java.util.Scanner;
public class qualMaior {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Solitando os numeros
        System.out.println("Digite o primeiro numero");
        int n1 = sc.nextInt();
        System.out.println("Digite o segundo numero");
        int n2 = sc.nextInt();

        // Fazendo a verificação
        if (n1>n2){
            System.out.println("O primeiro numero é maior");
        }
        if (n2>n1){
            System.out.println("O segundo numero é maior");
        } else if (n1==n2) {
            System.out.println("Os numeros são iguais");
        }
sc.close();
    }
}

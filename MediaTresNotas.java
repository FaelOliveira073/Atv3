import java.util.Scanner;

public class MediaTresNotas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Insirir notas
        System.out.println("Insira o valor da primeira nota: ");
        double n1 = sc.nextDouble();
        System.out.println("Insira o valor da segunda nota: ");
        double n2 = sc.nextDouble();
        System.out.println("Insira o valor da terceira nota: ");
        double n3 = sc.nextDouble();

        //Mostrar se passou
        double media = (n1+n2+n3)/3;
        if (media < 7) {
            System.out.println("O aluno não passou. Sua média é de: " + media);
        } else if (media >= 7) {
            System.out.println("O aluno passou. Sua média é de: " + media);
        }
    }
}

import java.util.Scanner;
import java.util.Random;

public class JogoAdivinhacao {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int numeroSecreto = rand.nextInt(10) + 1; // número entre 1 e 10
        int palpite;

        System.out.print("Tente adivinhar o número (1 a 10): ");
        palpite = sc.nextInt();

        if (palpite == numeroSecreto) {
            System.out.println("Parabéns! Você acertou!");
        } else {
            System.out.println("Errado! O número era " + numeroSecreto);
        }

        sc.close();
    }
}
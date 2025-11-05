import java.util.Scanner;
public class Maior_e_menor {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int maior = 0;
    int menor = 10000;
    int valor = 0;
        System.out.println("Quantos numeros você quer colocar?");
        int n = sc.nextInt();
        for (int i = 0; i==n; i++) {
            System.out.println("Digite o valor " + (i + 1));
            valor = sc.nextInt();
            if (menor < valor) {
                menor = valor;
            }
            if (valor > maior) {
                maior = valor;
            }
        }
        System.out.println("O maior numero é: "+maior+ " E o menor é: "+menor);
            }


        }


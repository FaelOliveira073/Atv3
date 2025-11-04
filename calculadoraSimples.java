import java.util.Scanner;

public class calculadoraSimples {
    public static void main(String[] args) {
        // Importando o scanner
        Scanner sc = new Scanner(System.in);
        // Pedindo os números
        System.out.println("Digite um número: ");
        int n1 = sc.nextInt();
        System.out.println("Digite outro número: ");
        int n2 = sc.nextInt();

        // Escolhendo a operação
        System.out.println("Qual vai ser a operação");
        char operador = sc.next().charAt(0);

        if (operador == '+' ) {
            System.out.println("Você escolheu soma, logo: " + (n1 + n2));
        }
        else if (operador== '-') {
            System.out.println("Você escolheu subtração, logo: " + (n1 - n2));
        }
        else if (operador=='*') {
            System.out.println("Você escolheu multiplicação, logo: " + (n1 * n2));
        }
        else if (operador=='/'){
            System.out.println("Você escolheu divisão, logo: "+(n1/n2));
            

        }

    }
    }


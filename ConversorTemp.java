import java.util.Scanner;

public class ConversorTemp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Entrado valores de medição e tempertura
        System.out.println("Digite qual medição está usando: C para Celsius e F para Fahrenheit: ");
        char m = sc.next().toUpperCase().charAt(0);
        System.out.println("Digite qual a temperatura: ");
        Double t = sc.nextDouble();

        if (m == 'C'){
            double Fah = (t * 9/5) + 32;
            System.out.println("O valor convertido é " + Fah + "Fº");
        }
        else if (m =='F') {
            double Cel = (t -32) * 5/9;
            System.out.println("O valor convertido é "+ Cel + "Cº");
        }
    sc.close();
    }
}

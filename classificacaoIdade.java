import java.util.Scanner;

public class classificacaoIdade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Entrando valores da idade
        System.out.println("Qual é a sua idade: ");
        int i = sc.nextInt();
        if (i<12){
            System.out.println("Parabéns você é uma criança.");
        }
        if (i>=12 && i<18){
            System.out.println("Parabéns você é um adolescente.");
        }
        if (i>=18 && i<60){
            System.out.println("Parabéns você é um adulto.");
        }
        else if (i>=60){
            System.out.println("Parabéns você é um idoso.");
        }
   sc.close();
    }
}

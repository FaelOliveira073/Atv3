import java.util.Scanner;

public class SolicitaçãoSenha {
    public static <string> void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    String senha = "";
        //Solicitando a senha para o usuario
        System.out.println("Insira sua senha");
        do {
            //Verificando o tamanho da senha
            System.out.println("A senha necessita ter 6 caracteres. ");
           senha = sc.nextLine();
        }while (senha.length() < 6);
        System.out.println("Senha valida");
        sc.close();
    }
}


import java.util.Scanner;

public class Utilitarios {

    public static int lerInteiro(Scanner scanner) {
        while (true) {

            if(scanner.hasNextInt()){
                return scanner.nextInt();
            }

            System.out.println("\nValor inválido!");
            System.out.print("Digite novamente: ");
            scanner.next();
        }
    }

    public static double lerDouble(Scanner scanner) {
        while(true){
            if(scanner.hasNextDouble()){
                return scanner.nextDouble();
            }

            System.out.println("\nValor inválido!");
            System.out.print("Digite novamente: ");
            scanner.next();
        }
    }

    // para nomes, titulares, textos
    public static String lerString(Scanner scanner){
        while(true){
            String texto = scanner.nextLine().trim();

            if(texto.isEmpty()){
                System.out.println("Campo vazio.");
                System.out.print("Digite novamente: ");
                continue;
            }

            if(!texto.matches("[a-zA-ZÀ-ÿ ]+")){
                System.out.println("Digite apenas letras.");
                System.out.print("Digite novamente: ");
                continue;
            }
            return texto;
        }
    }

    // para senha NÃO valida letras
    public static String lerSenha(Scanner scanner){
        while(true){
            String senha = scanner.nextLine();

            if(senha.trim().isEmpty()){
                System.out.println("Senha inválida.");
                System.out.print("Digite novamente: ");
                continue;
            }
            return senha;
        }
    }
}
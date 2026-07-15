import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Olá, digite um número: ");
        int num1 = scanner.nextInt();
        
        int numero;

        while (true) {
            System.out.println("Digite outro numero: ");
            numero = scanner.nextInt();

            if (numero < num1){
                continue;
            }

            if (numero % num1 != 0) {
                System.out.println("O número " + numero +" não é divisível por " + num1 + "." );
                break;
            }
            System.out.println(numero + " é divisível por " + num1 +".");
        }

    }
}
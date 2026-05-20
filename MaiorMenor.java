import java.util.Scanner;
public class MaiorMenor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int maior = 0;
        int menor = 0;
        boolean primeiroNumero = true;
        System.out.println("Digite numeros inteiros (0 para parar):");

        while (true) {
            System.out.print("Numero: ");
            int numero = scanner.nextInt();
            if (numero == 0) {
                break;
            }
            if (primeiroNumero) {
                maior = numero;
                menor = numero;
                primeiroNumero = false;
            } else {
                if (numero > maior) {
                    maior = numero;
                }
                if (numero < menor) {
                    menor = numero;
                }
            }
        }

        System.out.println("Maior numero: " + maior);
        System.out.println("Menor numero: " + menor);
        scanner.close();
    }
}

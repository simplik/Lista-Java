import java.util.Scanner;

public class Impares {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o inicio do intervalo: ");
        int inicio = scanner.nextInt();
        System.out.print("Digite o fim do intervalo: ");
        int fim = scanner.nextInt();
        int total = 0;
        int i = inicio;

        while (i <= fim) {
            if (i % 2 != 0) {
                total = total + 1;
            }
            i = i + 1;
        }

        System.out.println("O total de impares entre " + inicio + " e " + fim + "é igual a: " + total);
        scanner.close();
    }
}
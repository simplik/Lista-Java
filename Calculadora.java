import java.util.Scanner;

public class Calculadora {

    double somar(double a, double b) {
        return a + b;
    }
    double subtrair(double a, double b) {
        return a - b;
    }
    double multiplicar(double a, double b) {
        return a * b;
    }
    double dividir(double a, double b) {
        if (b == 0) {
            System.out.println("Impossível dividir por zero.");
            return 0;
        }
        return a / b;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculadora calc = new Calculadora();

        System.out.println("=== Calculadora ===");
        System.out.println("1 - Somar");
        System.out.println("2 - Subtrair");
        System.out.println("3 - Multiplicar");
        System.out.println("4 - Dividir");
        System.out.print("Escolha uma opcao: ");
        int opcao = scanner.nextInt();
        System.out.print("Digite o primeiro numero: ");
        double a = scanner.nextDouble();
        System.out.print("Digite o segundo numero: ");
        double b = scanner.nextDouble();
        double resultado = 0;

        switch (opcao) {
            case 1:
                resultado = calc.somar(a, b);
                System.out.println("Resultado: " + resultado);
                break;
            case 2:
                resultado = calc.subtrair(a, b);
                System.out.println("Resultado: " + resultado);
                break;
            case 3:
                resultado = calc.multiplicar(a, b);
                System.out.println("Resultado: " + resultado);
                break;
            case 4:
                resultado = calc.dividir(a, b);
                System.out.println("Resultado: " + resultado);
                break;
            default:
                System.out.println("Opcao invalida!");
        }
        scanner.close();
    }
}

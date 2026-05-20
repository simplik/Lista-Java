import java.util.Scanner;

public class Retangulo {
    double largura;
    double altura;
    double calcularArea() {
        return largura * altura;
    }
    double calcularPerimetro() {
        return 2 * (largura + altura);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Retangulo r = new Retangulo();
        System.out.print("Digite a largura: ");
        r.largura = scanner.nextDouble();
        System.out.print("Digite a altura: ");
        r.altura = scanner.nextDouble();
        System.out.println("Area: " + r.calcularArea());
        System.out.println("Perimetro: " + r.calcularPerimetro());
        scanner.close();
    }
}
import java.util.Scanner;

public class MenuOp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Menu de Opcoes ===");
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Consultar");
        System.out.println("3 - Atualizar");
        System.out.println("4 - Excluir");
        System.out.print("Escolha uma opcao: ");
        int opcao = scanner.nextInt();

        switch (opcao) {
            case 1:
                System.out.println("Acao: Cadastrar");
                break;
            case 2:
                System.out.println("Acao: Consultar");
                break;
            case 3:
                System.out.println("Acao: Atualizar");
                break;
            case 4:
                System.out.println("Acao: Excluir");
                break;
            default:
                System.out.println("Opcao invalida!");
        }
        scanner.close();
    }
}

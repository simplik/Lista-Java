public class Aluno {
    String nome;
    double nota;

    boolean foiAprovado() {
        if (nota >= 7) {
            return true;
        } else {
            return false;
        }
    }

    String getConceito() {
        if (nota >= 9) {
            return "A";
        } else if (nota >= 7) {
            return "B";
        } else {
            return "C";
        }
    }
    public static void main(String[] args) {
        Aluno aluno = new Aluno();
        aluno.nome = "Carlos";
        aluno.nota = 8.5;

        System.out.println("Aluno: " + aluno.nome);
        System.out.println("Nota: " + aluno.nota);
        System.out.println("Aprovado: " + aluno.foiAprovado());
        System.out.println("Conceito: " + aluno.getConceito());
    }
}

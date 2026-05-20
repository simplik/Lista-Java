public class Produto {
    String nome;
    double preco;
    int quantidade;

    double calcularValorTotal() {
        return preco * quantidade;
    }

    void exibirInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Preco: " + preco);
        System.out.println("Quantidade: " + quantidade);
        System.out.println("Valor total em estoque: " + calcularValorTotal());
    }
    public static void main(String[] args) {
        Produto p = new Produto();
        p.nome = "Notebook";
        p.preco = 2500.00;
        p.quantidade = 4;
        p.exibirInformacoes();
    }
}
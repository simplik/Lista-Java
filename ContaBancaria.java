public class ContaBancaria {
    String numero;
    double saldo;
    void depositar(double valor) {
        saldo = saldo + valor;
        System.out.println("Deposito de R$ " + valor + " realizado.");
    }
    void sacar(double valor) {
        if (valor > saldo) {
            System.out.println("Saldo insuficiente para sacar R$ " + valor);
        } else {
            saldo = saldo - valor;
            System.out.println("Saque de R$ " + valor + " realizado.");
        }
    }
    double consultarSaldo() {
        return saldo;
    }
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria();
        conta.numero = "12345-6";
        conta.saldo = 0;
        System.out.println("=== Conta: " + conta.numero + " ===");
        conta.depositar(1000);
        conta.depositar(500);
        conta.sacar(200);
        conta.sacar(2000);
        System.out.println("Saldo atual: R$ " + conta.consultarSaldo());
    }
}
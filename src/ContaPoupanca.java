public class ContaPoupanca extends Conta {

    public ContaPoupanca(String titular, String senhaDaConta, int numeroDaConta, double saldo) {
        super(titular, senhaDaConta, numeroDaConta, saldo);
    }

    @Override
    public double deposito(double valor, double bonus) {
        return super.deposito((valor + bonus) * 1.02);
    }

    @Override
    public void mostrarTipoConta() {
        System.out.println("Conta Poupança");
    }
}
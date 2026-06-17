public class ContaCorrente extends Conta implements Pix {

    public ContaCorrente(String titular,String senhaDaConta, int numeroDaConta, double saldo, double limite) {
        super(titular,senhaDaConta, numeroDaConta, saldo, limite);
    }
    @Override
    public double sacar(double valor) {
        return super.sacar(valor + 5);
    }

    @Override
    public void mostrarTipoConta(){
        System.out.println("Conta Corrente");
    }

    @Override
    public void fazerPix(double valor) {
        double saldoAntes = getSaldo();
        super.sacar(valor);

        if (getSaldo() != saldoAntes) {
            System.out.println("PIX realizado com sucesso!");
        }
    }
}
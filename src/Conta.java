public abstract class Conta {

    private String titular;
    private int numeroDaConta;
    private double saldo;
    private double limite;
    private String senhaDaConta;
    private int tentativas;
    private boolean bloqueada;

    public Conta(String titular, String senhaDaConta,int numeroDaConta) {
        this.titular = titular;
        this.senhaDaConta = senhaDaConta; //this.senhaDaConta = Integer.parseInt(null);
        this.numeroDaConta = numeroDaConta;
        this.saldo = 0;
        this.limite = 0;
    }

    public Conta(String titular, String senhaDaConta, int numeroDaConta, double saldo) {
        this.titular = titular;
        this.senhaDaConta = senhaDaConta;
        this.numeroDaConta = numeroDaConta;
        this.saldo = saldo;
        this.limite = 0;
    }

    public Conta(String titular, String senhaDaConta, int numeroDaConta, double saldo, double limite) {

        if (limite <= 0) {
            limite = 0;
        }

        this.titular = titular;
        this.senhaDaConta = senhaDaConta;
        this.numeroDaConta = numeroDaConta;
        this.saldo = saldo;
        this.limite = limite;
    }

    public abstract void mostrarTipoConta();

    public double deposito(double valor) {

        if (valor <= 0) {
            System.out.println("O valor deve ser maior que 0");
            return saldo;
        }

        saldo += valor;
        return saldo;
    }

    public double deposito(double valor, double bonus) {

        if (valor <= 0 || bonus <= 0) {
            System.out.println("ERRO");
            return saldo;
        }

        saldo += valor + bonus;
        return saldo;
    }

    public double sacar(double valor) {
        if (valor > saldo + limite || valor <= 0) {
            System.out.println("Saldo insuficiente!");
            return saldo;
        }
        saldo -= valor;
        return saldo;
    }

    public String getTitular() {
        return titular;
    }

    public int getNumeroDaConta() {
        return numeroDaConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public double getLimite() {
        return limite;
    }

    public String getSenhaDaConta() {return senhaDaConta;}

    public void mostrarDadosBancarios() {
        System.out.println("\nAqui está os resultados da sua pesquisa:");
        mostrarTipoConta();
        System.out.println("Titular da conta: " + getTitular());
        System.out.println("NUmero da conta: " + getNumeroDaConta());
        System.out.println("Saldo atual: " + getSaldo());
        System.out.println("Seu limite: " + getLimite());
    }

    public void setTitular(String nome) {

        if (nome.trim().equals("")) {
            System.out.println("Nome inválido!");
            return;
        }

        if (!nome.matches("[a-zA-ZÀ-ÿ ]+")) {
            System.out.println("Nome inválido!");
            return;
        }
        this.titular = nome;
    }

    public boolean isBloqueada(){
        return bloqueada;
    }

    public int getTentativas(){
        return tentativas;
    }

    public void registrarTentativaErrada(){

        tentativas++;

        if(tentativas >= 3){
            bloqueada = true;
            System.out.println("Conta bloqueada por excesso de tentativas.");
        }
    }

    public boolean verificarSenha(String senhaDigitada){

        if(bloqueada){
            System.out.println("Conta bloqueada.");
            return false;
        }

        if(senhaDaConta.equals(senhaDigitada)){
            tentativas = 0;
            return true;

        }else{
            registrarTentativaErrada();
            System.out.println("Senha incorreta. Tentativa: " + tentativas);
            return false;
        }
    }
}
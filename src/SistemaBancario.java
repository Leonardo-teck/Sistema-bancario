import java.util.Scanner;

public class SistemaBancario {

    private Conta[] contas;
    private int totalDeContas;
    private Conta contaAtual;
    private Scanner scanner;
    private int proximoNumeroDaConta = 1;


    public SistemaBancario() {
        scanner = new Scanner(System.in);
        contas = new Conta[100];
        totalDeContas = 0;
    }

    public void iniciar() {
        boolean criouConta = false;

        while (!criouConta) {
            criouConta = cadastrarConta();

            if (!criouConta) {
                System.out.println("Tente novamente.\n");
            }
        }
        menu();
    }

    private boolean cadastrarConta() {
        if (totalDeContas >= contas.length) {
            System.out.println("Limite de contas atingido.");
            return false;
        }

        Conta novaConta = null;

        System.out.println("Qual tipo de conta deseja criar?");
        System.out.println("1 - Conta Corrente");
        System.out.println("2 - Conta Poupança");

        int tipoDeConta = Utilitarios.lerInteiro(scanner);
        scanner.nextLine(); // limpa ENTER do número

        System.out.println("Qual será o nome do titular?");
        String nome = Utilitarios.lerString(scanner);
        String senhaCriada;

        do {
            System.out.println("Digite uma senha:");
            senhaCriada = Utilitarios.lerSenha(scanner);

            if(validarSenha(senhaCriada)){
                System.out.println("Senha deve ter no mínimo 4 caracteres.");
            }

        } while(senhaCriada.length() < 4);

        switch(tipoDeConta){

            case 1:
                novaConta = new ContaCorrente(nome, senhaCriada, proximoNumeroDaConta, 0, 0);
                break;

            case 2:
                novaConta = new ContaPoupanca(nome, senhaCriada, proximoNumeroDaConta, 0);
                break;

            default:
                System.out.println("Opção inválida.");
                return false;
        }

        adicionarConta(novaConta);
        contaAtual = novaConta;
        proximoNumeroDaConta++;
        return true;
    }

    private void menu(){
        boolean status = true;

        while(status){

            if(contaAtual != null){
                System.out.println("\nConta ativa: " + contaAtual.getTitular() + " | Número: " + contaAtual.getNumeroDaConta());
            }else{
                System.out.println("Nenhuma conta selecionada.");
            }

            System.out.println("\n--Menu--");
            System.out.println("1 - Depositar");
            System.out.println("2 - Sacar");
            System.out.println("3 - Consultar saldo");
            System.out.println("4 - Alterar dados da conta");
            System.out.println("5 - Fazer pix");
            System.out.println("6 - Listar contas");
            System.out.println("7 - Criar nova conta");
            System.out.println("8 - Selecionar conta");
            System.out.println("9 - Deletar conta");
            System.out.println("10 - Sair");

            int opcao = Utilitarios.lerInteiro(scanner);
            scanner.nextLine(); // limpa ENTER

            switch(opcao){
                case 1:
                    depositar();
                    break;

                case 2:
                    sacar();
                    break;

                case 3:
                    if(verificarContaAtual()){

                        contaAtual.mostrarDadosBancarios();

                    }

                    break;

                case 4:
                    alterarTitular();
                    break;

                case 5:
                    pix();
                    break;

                case 6:
                    listarContas();
                    break;

                case 7:
                    cadastrarConta();
                    break;

                case 8:
                    selecionarConta();
                    break;

                case 9:
                    deletarConta();
                    break;

                case 10:
                    status = false;
                    break;

                default:
                    System.out.println("Valor inválido.");

            }

        }

    }

    private void depositar(){
        if(!verificarContaAtual()){
            return;
        }

        System.out.println("Valor do depósito:");
        double valor = Utilitarios.lerDouble(scanner);
        contaAtual.deposito(valor);
        System.out.println("Saldo: " + contaAtual.getSaldo());

    }

    private void sacar(){
        if(!verificarContaAtual()){
            return;
        }

        System.out.println("Valor do saque:");
        double valor = Utilitarios.lerDouble(scanner);
        contaAtual.sacar(valor);

    }

    private void pix(){
        if(!verificarContaAtual()){
            return;
        }

        System.out.println("Valor do PIX:");
        double valor = Utilitarios.lerDouble(scanner);

        if(contaAtual instanceof Pix){
            ((Pix) contaAtual).fazerPix(valor);
        }else{
            System.out.println("Conta não aceita PIX.");
        }
    }

    private void alterarTitular(){
        if(!verificarContaAtual()){
            return;
        }

        System.out.println("Novo nome:");
        String nome = Utilitarios.lerString(scanner);
        contaAtual.setTitular(nome);
    }

    private void adicionarConta(Conta conta) {
        contas[totalDeContas] = conta;
        totalDeContas++;
    }

    private void listarContas(){
        for(int i = 0; i < totalDeContas; i++){
            System.out.println((i+1) + " - " + contas[i].getTitular() + " | Número: " + contas[i].getNumeroDaConta());
        }

    }

    private void selecionarConta(){
        listarContas();
        Conta contaEncontrada = buscarPorNumeroDaConta();

        if(contaEncontrada == null){
            System.out.println("Conta não encontrada.");
            return;
        }

        if(contaEncontrada.isBloqueada()){
            System.out.println("Conta bloqueada.");
            return;
        }

        if(verificadorDeSenha(contaEncontrada)){
            contaAtual = contaEncontrada;
            System.out.println("Conta atual: " + contaAtual.getTitular());

        }

    }

    private Conta buscarPorNumeroDaConta(){
        System.out.println("Digite o número da conta:");
        int numero = Utilitarios.lerInteiro(scanner);

        scanner.nextLine();

        for(int i = 0; i < totalDeContas; i++){
            if(contas[i].getNumeroDaConta() == numero) {
                return contas[i];
            }
        }
        return null;
    }

    private void deletarConta(){


        System.out.println("Digite a conta que deseja excluir:");

        int numero = Utilitarios.lerInteiro(scanner);

        scanner.nextLine();

        int indice = -1;

        for(int i = 0; i < totalDeContas; i++){
            if(contas[i].getNumeroDaConta() == numero){
                indice = i;
            }
        }

        if(indice == -1){
            System.out.println("Conta não encontrada.");
            return;
        }

        if(!verificadorDeSenha(contas[indice])){
            return;
        }

        for(int i = indice; i < totalDeContas-1; i++){
            contas[i] = contas[i+1];
        }

        contas[totalDeContas-1] = null;
        totalDeContas--;
        System.out.println("Conta removida.");

    }

    private boolean verificarContaAtual(){
        if(contaAtual == null){
            System.out.println("Nenhuma conta selecionada.");
            return false;
        }
        return true;
    }

    private boolean verificadorDeSenha(Conta conta) {
        System.out.println("Digite a senha:");
        String senha = Utilitarios.lerSenha(scanner);

        return conta.verificarSenha(senha);
    }

    private boolean validarSenha(String senha){
        return senha.length() < 4;
    }
}
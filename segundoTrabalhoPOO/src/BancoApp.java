import java.util.Scanner;

public class BancoApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ContaCorrente cc = new ContaCorrente(1001, "Victor Silva");
        ContaPoupanca cp = new ContaPoupanca(2001, "Maria Fernanda");

        int opcao = 0;

        while (opcao != 7) {

            System.out.println("\n====== MENU BANCÁRIO ======");
            System.out.println("1 - Depositar");
            System.out.println("2 - Sacar");
            System.out.println("3 - Transferir");
            System.out.println("4 - Atualizar saldo (Poupança)");
            System.out.println("5 - Extrato Conta Corrente");
            System.out.println("6 - Extrato Conta Poupança");
            System.out.println("7 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = sc.nextInt();

            try {
                switch (opcao) {

                    case 1:
                        System.out.println("\n--- DEPÓSITO ---");
                        System.out.print("1) Conta Corrente\n2) Conta Poupança\nEscolha: ");
                        int tipoDep = sc.nextInt();
                        System.out.print("Valor: R$ ");
                        double valDep = sc.nextDouble();

                        if (tipoDep == 1) cc.depositar(valDep);
                        else cp.depositar(valDep);

                        System.out.println("Depósito realizado!");
                        break;

                    case 2:
                        System.out.println("\n--- SAQUE ---");
                        System.out.print("1) Conta Corrente\n2) Conta Poupança\nEscolha: ");
                        int tipoSaq = sc.nextInt();
                        System.out.print("Valor: R$ ");
                        double valSaq = sc.nextDouble();

                        if (tipoSaq == 1) cc.sacar(valSaq);
                        else cp.sacar(valSaq);

                        System.out.println("Saque realizado!");
                        break;

                    case 3:
                        System.out.println("\n--- TRANSFERÊNCIA ---");
                        System.out.println("1) CC → CP");
                        System.out.println("2) CP → CC");
                        System.out.print("Escolha: ");
                        int tipoTransf = sc.nextInt();
                        System.out.print("Valor: R$ ");
                        double valTransf = sc.nextDouble();

                        if (tipoTransf == 1)
                            cc.transferir(cp, valTransf);
                        else
                            cp.transferir(cc, valTransf);

                        System.out.println("Transferência realizada!");
                        break;

                    case 4:
                        System.out.println("\nAtualizando saldo da poupança...");
                        cp.atualizarSaldo();
                        System.out.println("Saldo atualizado!");
                        break;

                    case 5:
                        cc.imprimirExtrato();
                        break;

                    case 6:
                        cp.imprimirExtrato();
                        break;

                    case 7:
                        System.out.println("\nSaindo do sistema...");
                        break;

                    default:
                        System.out.println("Opção inválida.");
                }

            } catch (SaldoInsuficienteException e) {
                System.out.println("❌ Erro: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("❌ Entrada inválida: " + e.getMessage());
            }
        }

        sc.close();
        System.out.println("Programa encerrado.");
    }
}

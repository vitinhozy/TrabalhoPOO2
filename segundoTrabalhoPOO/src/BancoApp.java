public class BancoApp {

    public static void main(String[] args) {

        // Criando contas
        ContaCorrente cc = new ContaCorrente(1001, "Victor Silva");
        ContaPoupanca cp = new ContaPoupanca(2001, "Maria Fernanda");

        try {
            // Operações na conta corrente
            cc.depositar(1000);
            cc.sacar(200);
            cc.transferir(cp, 100);

            // Operações na conta poupança
            cp.depositar(500);
            cp.atualizarSaldo();

        } catch (SaldoInsuficienteException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Entrada inválida: " + e.getMessage());
        } finally {
            System.out.println("\nOperações finalizadas.");
        }

        // Exibição de extratos
        cc.imprimirExtrato();
        cp.imprimirExtrato();
    }
}

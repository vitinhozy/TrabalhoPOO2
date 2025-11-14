public class ContaCorrente extends Conta implements OperacoesBancarias {

    private double taxaOperacao = 0.005; // 0.5%

    public ContaCorrente(int numero, String titular) {
        super(numero, titular);
    }

    @Override
    public void atualizarSaldo() {
        // Conta corrente não rende, apenas aplica taxas nas operações.
        // Neste exemplo não descontamos taxa mensal, apenas mostramos regra.
    }

    @Override
    public void transferir(Conta destino, double valor) throws SaldoInsuficienteException {
        double valorComTaxa = valor + (valor * taxaOperacao);

        if (valorComTaxa > getSaldo()) {
            throw new SaldoInsuficienteException("Saldo insuficiente para transferência com taxa.");
        }

        sacar(valorComTaxa);
        destino.depositar(valor);
    }

    @Override
    public void imprimirExtrato() {
        System.out.println("\n=== Extrato Conta Corrente ===");
        System.out.println("Número: " + getNumero());
        System.out.println("Titular: " + getTitular());
        System.out.println("Saldo atual: R$ " + getSaldo());
    }
}

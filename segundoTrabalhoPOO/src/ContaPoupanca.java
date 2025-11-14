public class ContaPoupanca extends Conta implements OperacoesBancarias {

    private double rendimentoMensal = 0.003; // 0.3%

    public ContaPoupanca(int numero, String titular) {
        super(numero, titular);
    }

    @Override
    public void atualizarSaldo() {
        double novoSaldo = getSaldo() + (getSaldo() * rendimentoMensal);
        try {
            // Depósito indireto — reutiliza a regra de negócio
            depositar(novoSaldo - getSaldo());
        } catch (Exception e) {
            System.out.println("Erro ao atualizar saldo da poupança.");
        }
    }

    @Override
    public void transferir(Conta destino, double valor) throws SaldoInsuficienteException {
        if (valor > getSaldo()) {
            throw new SaldoInsuficienteException("Saldo insuficiente para transferência.");
        }

        sacar(valor);
        destino.depositar(valor);
    }

    @Override
    public void imprimirExtrato() {
        System.out.println("\n=== Extrato Conta Poupança ===");
        System.out.println("Número: " + getNumero());
        System.out.println("Titular: " + getTitular());
        System.out.println("Saldo atual: R$ " + getSaldo());
    }
}

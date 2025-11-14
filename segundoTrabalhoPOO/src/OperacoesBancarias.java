public interface OperacoesBancarias {
    void transferir(Conta destino, double valor) throws SaldoInsuficienteException;
    void imprimirExtrato();
}

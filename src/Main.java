public class Main {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Ana");
        cliente.setNome("Ana");
        cliente.setRg(1056789722);
        cliente.setCpf(897699908);
        cliente.setEndereco("Rua Java, 25");
        Conta cc= new ContaCorrente(cliente);
        Conta poupanca= new ContaPoupanca(cliente);
        cc.depositar(100.00);
        poupanca.depositar(200.00);
        cc.transferir(50.00, poupanca);
        poupanca.sacar(100.00);

        cc.imprimirExtrato();
        poupanca.imprimirExtrato();

        
    }
}

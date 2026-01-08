import java.util.ArrayList;
import java.util.List;

public abstract class Conta implements IConta{
    protected int agencia;
    protected int numero;
    protected double saldo;
    private static final int AGENCIA_PADRAO=1 ;
    private static int SEQUENCIAL= 1;
    protected Cliente cliente;
    public double limiteSaque = 1000.00;
    protected double totalSaques = 0.00;
    protected List<Transacao> transacoes = new ArrayList<>();

    public Conta(Cliente cliente){
        this.agencia= Conta.AGENCIA_PADRAO;
        this.numero= SEQUENCIAL++; 
        this.cliente= cliente; 
    }

    public void sacar(double valor){
        if (valor> saldo){
           System.out.println("Saldo Insuficiente");
        }
        if (valor<0){
            System.out.println("Valor não pode ser processado");
        }
        if (totalSaques> limiteSaque){
            System.out.println("Limite de saque diário atingido");
        }
        else {
            saldo-= valor;
            totalSaques+= valor;
            transacoes.add(new Transacao("Saque", valor));
        }
    }
    public void depositar(double valor){
        if (valor<0){
            System.out.println("Valor não pode ser processado");
        }
        else{saldo+= valor;
            transacoes.add(new Transacao("Depósito", valor));
        }

    }
    public void transferir(double valor, Conta contaDestino){
        if (valor> saldo){
           System.out.println("Saldo Insuficiente");
        }
        if (valor<0){
            System.out.println("Valor não pode ser processado");
        }
        else{
            this.sacar(valor);
            contaDestino.depositar(valor);
            transacoes.add(new Transacao("Transferencia", valor));
        }
    }

    protected void imprimirInfosComuns(){
        System.out.println(String.format("Titular: %s", this.cliente.getNome()));
        System.out.println(String.format("Cpf do Titular: %d", this.cliente.getCpf()));
        System.out.println(String.format("Rg do Titular: %d", this.cliente.getRg()));
        System.out.println(String.format("Endereço do Titular: %s", this.cliente.getEndereco()));
        System.out.println(String.format("Agencia: %d", this.agencia));
        System.out.println(String.format("Numero: %d", this.numero));
        System.out.println(String.format("Saldo: %.2f", this.saldo));
        System.out.println("------ Movimentações ------");
        for (Transacao t : transacoes) {
        System.out.println(t.getResumo());}
    }

    public int getAgencia(){
        return agencia;
    }
    public int getNumero(){
        return numero;
    }
    public double getSaldo(){
        return saldo;
    }   
     
}

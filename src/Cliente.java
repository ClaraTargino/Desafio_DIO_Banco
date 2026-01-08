public class Cliente {
    private String nome;
    private long cpf;
    private long rg;
    private String endereco;
    
    public Cliente(String nome){
        this.nome = nome;
    }
    
    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public long getCpf(){
        return cpf;
    }
    
    public void setCpf(long cpf){
        this.cpf = cpf;
    }

    public long getRg(){
        return rg;
    }

    public void setRg(long rg){
        this.rg = rg;
    }

    public String getEndereco(){
        return endereco;
    }

    public void setEndereco(String endereco){
        this.endereco = endereco;
    }

}

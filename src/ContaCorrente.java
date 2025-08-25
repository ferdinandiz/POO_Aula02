public class ContaCorrente extends Conta {
    private String senha;
    private Double saldo;
    private String numero;

    public ContaCorrente(String senha, Double saldo, String numero){
        this.senha = senha;
        this.numero = numero;
        this.saldo = saldo;
    }
    public ContaCorrente(String nome, String cpf, Integer agencia, String senha, Double saldo, String numero){
        super.agencia = agencia;
        super.nome = nome;
        super.cpf = cpf;
        this.senha = senha;
        this.numero = numero;
        this.saldo = saldo;
    }

    public String getSenha(){
        return this.senha;
    }
    public void setSenha(String senha){
        this.senha = senha;
    }
    public Double getSaldo(){
        return this.saldo;
    }
    public void setSaldo(Double saldo){
        this.saldo = saldo;
    }
    public String getNumero(){
        return this.numero;
    }
    public void setNumero(String numero){
        this.numero = numero;
    }
}

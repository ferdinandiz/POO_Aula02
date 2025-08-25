public class Conta {

    protected String nome;
    protected String cpf;
    protected Integer agencia;

    public Conta(String nome, String cpf, Integer agencia){
        this.nome = nome;
        this.agencia = agencia;
        this.cpf = cpf;
    }

    public Conta(){}
    public String getNome(){
        return this.nome;
    }
    public void setNome(String nome){
        this.nome = nome;
    }
    public String getCpf(){
        return this.cpf;
    }
    public void setCpf(String cpf){
        this.cpf = cpf;
    }
    public Integer getAgencia(){
        return this.agencia;
    }
    public void setAgencia(Integer agencia){
        this.agencia = agencia;
    }

}

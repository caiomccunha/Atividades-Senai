package Application;

public class bankAccount {
    private String titular;
    private double saldo;
    private double deposito;
    private double saque;

    public String getTitular(){
        return titular;
    }
    public void setTitular(String titular){
        this.titular = titular;
    }
    public double getSaldo(){
        return saldo;
    }
    public void setSaldo (){
        this.saldo = 300;
    }
    public double getDeposito (){
        return saldo += deposito;
    }
    public void setDeposito(double deposito){
        this.deposito = deposito;
    }
    public void getSaque(){
        if (saque > saldo){
            System.out.println("Não é possível realizar está operação. Saldo insuficiente!!");
        }else{
            saldo -= saque;
            System.out.println("Saque realizado !! Novo saldo: " + saldo);
        }
    }
    public void setSaque(double saque){
        this.saque = saque;
    }

}

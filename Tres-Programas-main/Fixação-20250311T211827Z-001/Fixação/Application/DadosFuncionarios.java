package Application;

public class DadosFuncionarios {
    public String name;
    public double salarioBruto;
    public double impostos;
    public double porcentagemAumentoSalario;

    public double valorLiquido(){
        return salarioBruto - impostos;
    }
    public double incremento (){
        return salarioBruto * (porcentagemAumentoSalario/100);
    }
    public double novoSalario (){
        return valorLiquido() + incremento();
    }
}

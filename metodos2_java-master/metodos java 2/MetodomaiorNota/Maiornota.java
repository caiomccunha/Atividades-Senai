package Atv03_MetodomaiorNota;

public class Maiornota {
    public double nota1;
    public double nota2;
    public double nota3;
    public double maior;

    public Maiornota  (double nota1, double nota2, double nota3){
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
        this.maior = Maior();
    }

    public double Maior () {
        if (nota1 > nota2 && nota1 > nota3) {
            maior = nota1;
        } else if (nota2 > nota1 && nota2 > nota3) {
            maior = nota2;
        } else {
            maior = nota3;
        }
        return maior;
    }

    public String toString() {
        return "A maior nota é: " +
                maior;
    }
}

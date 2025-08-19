package Application;

public class Student {
    public String nomeAluno;
    public double nota1;
    public double nota2;
    public double nota3;

    public double notaFinal (){
        return nota1 + nota2 + nota3;
    }

        public void resultadoAluno(){
             double somaNotas = nota1 + nota2 + nota3;
            double pontosFaltantes = 0;
            if (nota1 + nota2 + nota3 >= 60 && nota1 + nota2 + nota3 <= 100) {
                System.out.println("Aprovado");
            } else {
                pontosFaltantes = 60 - somaNotas;
                System.out.println("Reprovado");
                System.out.println("Faltam " + pontosFaltantes + " pontos");
            }
        }



}

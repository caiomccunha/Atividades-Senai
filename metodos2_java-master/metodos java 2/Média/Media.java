package metodos.Atv01;

public class Media {
        public double nota1;
        public double nota2;

        public Media (double nota1, double nota2){
            this.nota1 = nota1;
            this.nota2 = nota2;
        }
        public static final double PI = 3.1400;

        public double totalMedia(){
            return (nota1 + nota2) / 2;
        }
        public String toString(){
            return "Notas : " +
                    nota1+
                    " e " +
                    nota2 +
                    "\nMédia: "+
                    totalMedia();
        }

    }



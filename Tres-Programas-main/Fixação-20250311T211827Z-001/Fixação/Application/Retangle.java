package Application;

    public class Retangle {
        public double altura;
        public double largura;

        public double areaRetangle (){
            return altura * largura;
        }

        public double perimetroRetangle (){
            return 2 * (altura + largura);
        }
        public double diagonalRetangle (){
            return Math.sqrt((Math.pow(altura , 2) + (Math.pow(largura , 2))));
        }


    }


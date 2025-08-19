package TipoIdade;

public class Program {
    public int age;
    public String mensagem;

    public Program (int age){
        this.age = age;
        }
        public String kid (int age, String mensagem) {
            if (age > 0 && age <= 10){
                mensagem = "Classe de Idade - A";
            }
            return mensagem;
        }
        public String young (int age , String mensagem){
            if (age >= 11 && age <= 18){
                mensagem = "Classe de Idade - B";
            }
            return mensagem;
        }
        public String adult (int age, String mensagem){
            if (age >= 18 && age <= 59){
                mensagem = "Classe de Idade - C";
            }
            return mensagem;
        }
        public String old (int age, String mensagem){
            if (age >= 60){
                mensagem = "Classe de Idade - D";
            }
            return mensagem;
        }
    }


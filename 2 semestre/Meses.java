public class Meses {
    String vetmeses[] = new String[12];


    //Metodo construtor
    //Executado automaticamente sempre que
    //Se instancia um objeto da classe
    public Meses (){
        atribuirValores();
    }

    
    private void atribuirValores(){
        vetmeses[0] = "Janeiro";
        vetmeses[1] = "Fevereiro";
        vetmeses[2] = "Marco";
        vetmeses[3] = "Abril";
        vetmeses[4] = "Maio";
        vetmeses[5] = "Junho";
        vetmeses[6] = "Julho";
        vetmeses[7] = "Agosto";
        vetmeses[8] = "Setembro";
        vetmeses[9] = "Outubro";
        vetmeses[10] = "Novembro";
        vetmeses[11] = "Dezembro";

    }

    public String pegarNomeMes(int num) {
        if (num > 0 && num <= 12) {
            return vetmeses[num - 1];
        } else {
            return "";
        }
    }

}

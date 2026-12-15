import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ExemploDate {
    public static void main(String[] args) {
        Date agora = new Date();
        System.out.println("Agora: " + agora);

        /*
         * Símbolos utilizados para formatar datas:
         *
         * y - Ano
         * M - Mês
         * d - Dia
         * H - Hora (formato de 24 horas)
         * m - Minuto
         * s - Segundo
         * E - Dia da semana
         *
         * Documentação oficial:
         * https://docs.oracle.com/javase/8/docs/api/java/text/DateFormat.html
         *
         * https://docs.oracle.com/javase/8/docs/api/java/text/SimpleDateFormat.html
         *
         * Documentação Java:
         * https://docs.oracle.com/en/java/javase/25/docs/api/index.html
         */

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        String dataFormatada = sdf.format(agora);
        System.out.println("Data formatada: " + dataFormatada);

        DateFormat df = DateFormat.getDateInstance(DateFormat.SHORT);
        System.out.println("SHORT : " + df.format(agora));
        df = DateFormat.getDateInstance(DateFormat.MEDIUM);
        System.out.println("MEDIUM : " + df.format(agora));
        df = DateFormat.getDateInstance(DateFormat.LONG);
        System.out.println("LONG : " + df.format(agora));
        df = DateFormat.getDateInstance(DateFormat.FULL);
        System.out.println("FULL: " + df.format(agora));
    }
}
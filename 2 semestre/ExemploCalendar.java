import java.text.DateFormat;
import java.util.Calendar;
import java.util.GregorianCalendar;

public class ExemploCalendar {
    public static void main(String[] args) {
        Calendar agora = Calendar.getInstance();
        System.out.println("Agora: " + agora);

        Calendar dtVencimento = agora;
        dtVencimento.add(Calendar.DATE, 7);
        System.out.println("Data de Vencimento: " + dtVencimento);
        dtVencimento.add(Calendar.MONTH, -1);
        System.out.println("Nova Data de Vencimento: " + dtVencimento);

        GregorianCalendar gc = new GregorianCalendar();
        System.out.println("Ano: " + gc.get(Calendar.YEAR));
        System.out.println("Mês: " + gc.get(Calendar.MONTH));
        System.out.println("Dia do Mês: " + gc.get(Calendar.DAY_OF_MONTH));
        System.out.println("Dia da semana: " + gc.get(Calendar.DAY_OF_WEEK));
        System.out.println("Dia do ano: " + gc.get(Calendar.DAY_OF_YEAR));
        System.out.println("Semana do Mês: " + gc.get(Calendar.WEEK_OF_MONTH));
        System.out.println("Semana do Ano: " + gc.get(Calendar.WEEK_OF_YEAR));
        System.out.println("Dia da semana no Mês: " + gc.get(Calendar.DAY_OF_WEEK_IN_MONTH));
        System.out.println("Hora: " + gc.get(Calendar.HOUR));
        System.out.println("AM/PM: " + gc.get(Calendar.AM_PM));
        System.out.println("Hora do dia (24h): " + gc.get(Calendar.HOUR_OF_DAY));
        System.out.println("Minuto: " + gc.get(Calendar.MINUTE));
        System.out.println("Segundo: " + gc.get(Calendar.SECOND));

        DateFormat df = DateFormat.getDateInstance(DateFormat.MEDIUM);
        System.out.println("Data abreviada: " + df.format(gc.getTime()));
        System.out.println("Vencimento: " + dtVencimento.getTime());
        System.out.println("Vencimento formatado: " + df.format(dtVencimento.getTime()));

        // cria uma data específica
        System.out.println("Criando uma data específica");
        GregorianCalendar dtNasc = new GregorianCalendar();
        dtNasc.set(2018, Calendar.FEBRUARY, 27);
        System.out.println("Dt Nascimento: " + df.format(dtNasc.getTime()));

        System.out.println("Criando uma data a partir de um String");
        String dataString = "15/07/2025";
        String[] vetDataString = dataString.split("/");
        dtNasc.set(Calendar.YEAR, Integer.parseInt(vetDataString[2]));
        dtNasc.set(Calendar.MONTH, Integer.parseInt(vetDataString[1]) - 1);
        // -1 porque o mês começa em 0
        dtNasc.set(Calendar.DAY_OF_MONTH, Integer.parseInt(vetDataString[0]));
        System.out.println("Nova Data: " + df.format(dtNasc.getTime()));
        // ou
        dtNasc.set(Integer.parseInt(vetDataString[2]),
                Integer.parseInt(vetDataString[1]) - 1,
                Integer.parseInt(vetDataString[0]));
        System.out.println("Nova data: " + df.format(dtNasc.getTime()));
    }
}
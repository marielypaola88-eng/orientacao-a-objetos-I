// Importa a classe responsavel por representar o horario atual.
import java.time.LocalTime;
// Importa a classe responsavel por definir o formato de data e hora.
import java.time.format.DateTimeFormatter;

// Define a classe RelogioDePulso como uma implementacao da interface RelogioInterface.
public class RelogioDePulso implements RelogioInterface{

    // Indica que este metodo implementa um metodo declarado na interface RelogioInterface.
    @Override
    // Declara o metodo publico getHoras, que devolve uma informacao como texto.
    public String getHoras(){
        // Obtem o horario atual do sistema e guarda na variavel horaAtual.
        LocalTime horaAtual = LocalTime.now();
        // Cria um formatador para exibir horas, minutos e segundos no padrao 24 horas.
        DateTimeFormatter dtf =
            // Define o modelo de formatacao como hora:minuto:segundo.
            DateTimeFormatter.ofPattern("HH:mm:ss");
        // Formata o horario atual e devolve o resultado como uma String.
        return horaAtual.format(dtf);
    }

    // Declara o metodo publico iniciarCronometro, que devolve uma mensagem em texto.
    public String iniciarCronometro(){
        // Retorna uma mensagem indicando que o cronometro foi iniciado.
        return "Iniciando o cronometro...";
    }
}

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class RadioRelogio implements RadioInterface,
    RelogioInterface{
    
    @Override
    public String ligar(){
        return "Radio ligado";
    }

    @Override
    public String desligar(){
        return "Radio desligado";
    }

    @Override
    public String trocarEstacao(float estacao){
        return "Trocando estacao para " + estacao;
    }

    @Override
    public String getHoras(){
        LocalTime horaAtual = LocalTime.now();
        DateTimeFormatter dtf =
            DateTimeFormatter.ofPattern("HH:mm");
        return horaAtual.format(dtf);
    }
}

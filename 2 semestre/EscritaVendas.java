import java.io.BufferedWriter;
import java.io.FileWriter;

public class EscritaVendas {
    public static void main(String[] args) throws Exception{
        String nomeArgSaida = "vendas.csv"; //csv guarda informacao
        BufferedWriter  arqGravacao = new BufferedWriter(
            new FileWriter(nomeArgSaida));

        String linha = "Data;Cliente;Valor;Pagamento";
        arqGravacao.write(linha);
        arqGravacao.newLine();

        String data = "05/03/2026";
        String cliente = "Maria";
        String valor = "150,50";
        String pagamento = "A vista";
        linha = data + ";" + cliente + ";" + valor + ";" + pagamento;
        arqGravacao.write(linha);

        arqGravacao.newLine();
        data = "06/03/2026";
        cliente = "Joao";
        valor = "320,00";
        pagamento = "A prazo";
        linha = data + ";" + cliente + ";" + valor + ";" + pagamento;
        arqGravacao.write(linha);

        arqGravacao.newLine();
        data = "07/03/2026";
        cliente = "Ana";
        valor = "100,00";
        pagamento = "A vista";
        linha = data + ";" + cliente + ";" + valor + ";" + pagamento;
        arqGravacao.write(linha);

        arqGravacao.newLine();
        data = "08/03/2026";
        cliente = "Carlos";
        valor = "89,90";
        pagamento = "A prazo";
        linha = data + ";" + cliente + ";" + valor + ";" + pagamento;
        arqGravacao.write(linha);

        arqGravacao.close();

    }
}
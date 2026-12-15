
import java.io.BufferedReader;
import java.io.FileReader;

public class LeituraVendas {

    public static void main(String[] args) throws Exception {
        String nomeArqEntrada = "vendas.csv";
        BufferedReader arqLeitura = new BufferedReader(
                new FileReader(nomeArqEntrada));

        String linha;
        while ((linha = arqLeitura.readLine()) != null) {
            System.out.println(linha);
        }
        arqLeitura.close();

        int quantidadeVendas = 0;
        float totalVendas = 0;
        float totalAVista = 0;
        float totalAPrazo = 0;

        arqLeitura = new BufferedReader(
                new FileReader(nomeArqEntrada));
        linha = arqLeitura.readLine();
        while ((linha = arqLeitura.readLine()) != null) {
            String[] vetCampos = linha.split(";");

            float valor = Float.parseFloat(vetCampos[2].replace(",", "."));
            String pagamento = vetCampos[3].toLowerCase();

            quantidadeVendas++;
            totalVendas += valor;

            if (pagamento.contains("v")) {
                totalAVista += valor;
            } else if (pagamento.contains("p")) {
                totalAPrazo += valor;
            }
        }
        arqLeitura.close();

        System.out.println(String.format("Quantidade de vendas: %d", quantidadeVendas));
        System.out.println(String.format("Total das vendas: %.2f", totalVendas));
        System.out.println(String.format("Total a vista: %.2f", totalAVista));
        System.out.println(String.format("Total a prazo: %.2f", totalAPrazo));

    }
}

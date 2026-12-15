import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Locale;
import java.util.Scanner;

public class GerarPrecoVenda {
    public static void main(String[] args) throws Exception {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Nome do arquivo de entrada [preco_custo.csv]: ");
        String nomeArqEntrada = teclado.nextLine().trim();
        if (nomeArqEntrada.equals("")) {
            nomeArqEntrada = "preco_custo.csv";
        }

        System.out.print("Nome do arquivo de saida [preco_venda.csv]: ");
        String nomeArqSaida = teclado.nextLine().trim();
        if (nomeArqSaida.equals("")) {
            nomeArqSaida = "preco_venda.csv";
        }

        System.out.print("Margem de lucro (porcentagem): ");
        double margemLucro = Double.parseDouble(
                teclado.nextLine().trim().replace(",", "."));

        BufferedReader arqLeitura = new BufferedReader(
                new FileReader(nomeArqEntrada));
        BufferedWriter arqPrecoVenda = new BufferedWriter(
                new FileWriter(nomeArqSaida));
        BufferedWriter arqComprar = new BufferedWriter(
                new FileWriter("comprar.csv"));

        String linha = arqLeitura.readLine();
        arqPrecoVenda.write("codigo;nome produto;preco venda");
        arqPrecoVenda.newLine();
        arqComprar.write(linha);
        arqComprar.newLine();

        while ((linha = arqLeitura.readLine()) != null) {
            if (!linha.trim().equals("")) {
                String linhaEntrada = linha;
                String[] vetCampos = linha.split(";", -1);

                String codigo = vetCampos[0];
                int estoque = Integer.parseInt(vetCampos[1].trim());
                String nomeProduto = vetCampos[2];
                double precoCusto = Double.parseDouble(
                        vetCampos[3].trim().replace(",", "."));
                double precoVenda = precoCusto + (precoCusto * margemLucro / 100);
                String precoFormatado = String.format(Locale.US, "%.2f", precoVenda)
                        .replace(".", ",");

                linha = codigo + ";" + nomeProduto + ";" + precoFormatado;
                arqPrecoVenda.write(linha);
                arqPrecoVenda.newLine();

                if (estoque < 10) {
                    arqComprar.write(linhaEntrada);
                    arqComprar.newLine();
                }
            }
        }

        arqLeitura.close();
        arqPrecoVenda.close();
        arqComprar.close();
        teclado.close();

        System.out.println("Arquivos " + nomeArqSaida + " e comprar.csv gerados.");
    }
}
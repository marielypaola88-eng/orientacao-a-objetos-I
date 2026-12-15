import java.io.BufferedWriter;
import java.io.FileWriter;

public class ExEscritaArquivo {
    public static void main(String[] args) throws Exception{
        String nomeArgSaida = "arqSaida.csv"; //csv guarda informacao
        BufferedWriter  arqGravacao = new BufferedWriter(
            new FileWriter(nomeArgSaida));

        String linha = "Produto;Preço;Estoque";
        arqGravacao.write(linha);
        arqGravacao.newLine();

        String nomeProduto = "Mouse Dell d310";
        String preco = "119,25";
        String estoque = "7";
        linha = nomeProduto + ";" + preco + ";" + estoque;
        arqGravacao.write(linha);

        arqGravacao.newLine();
        nomeProduto = "Notebook Acer";
        preco = "3210,66";
        estoque = "12";
        linha = nomeProduto + ";" + preco + ";" + estoque;
        arqGravacao.write(linha);

        arqGravacao.newLine();
        nomeProduto = "Cabo HDMI 2m";
        preco = "31,50";
        estoque = "79";
        linha = nomeProduto + ";" + preco + ";" + estoque;
        arqGravacao.write(linha);

        arqGravacao.close();
        
    }
}

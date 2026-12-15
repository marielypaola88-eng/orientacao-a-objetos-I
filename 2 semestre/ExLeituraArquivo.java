import java.io.BufferedReader;
import java.io.FileReader;

public class ExLeituraArquivo {
    public static void main(String[] args) throws Exception {
        
        // Define o nome padrão do arquivo que será lido
        String nomeArqEntrada = "arqEntrada.csv";
        
        // Prepara o leitor para abrir e ler o arquivo indicado pela variável acima
        BufferedReader arqLeitura = new BufferedReader(
            new FileReader (nomeArqEntrada));

        // Declara a variável que vai armazenar cada linha lida do arquivo
        String linha;
        
        // Inicia um laço de repetição para ler o arquivo linha por linha até o final (retornar null)
        while ((linha = arqLeitura.readLine()) != null) {
            // Imprime no console a linha inteira exatamente como está no arquivo
            System.out.println(linha);
        }
        
        // Fecha o arquivo após terminar a leitura para liberar recursos do sistema
        arqLeitura.close();

        // Reabre o arquivo do zero para fazer uma nova leitura (já que o leitor chegou ao fim)
        arqLeitura = new BufferedReader(
            new FileReader (nomeArqEntrada));
            
        // Lê a primeira linha (geralmente usada para ignorar o cabeçalho da tabela)
        linha = arqLeitura.readLine();
        
        // Repete a leitura das linhas restantes (agora pulando o cabeçalho)
        while((linha = arqLeitura.readLine()) != null) {
            
            // Pega a linha atual e divide os campos usando o ponto e vírgula (;) como separador,
            // guardando cada pedaço em uma posição de um vetor
            String[] vetCampos = linha.split(";");
            
            // Exibe no console apenas o conteúdo da primeira coluna (posição 0 do vetor)
            System.out.println("Aluno: " + vetCampos[0]);

        }
        
        // Fecha o arquivo novamente ao finalizar o segundo processo
        arqLeitura.close();
    }
}
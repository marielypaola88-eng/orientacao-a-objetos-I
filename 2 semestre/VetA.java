import java.io.BufferedReader;
import java.io.InputStreamReader;

public class VetA {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(
                new InputStreamReader(System.in));
        
        // Declara vetor vetA com 4 posições do tipo int
        int vetA[] = new int[4];
        
        // Solicita valores para o vetor vetA
        System.out.println("=== Lendo valores para o vetor A (inteiros) ===");
        for (int i = 0; i < 4; i++) {
            System.out.println("Informe o valor inteiro para vetA[" + i + "]:");
            vetA[i] = Integer.parseInt(reader.readLine());
        }
        
        // Imprime os valores armazenados no vetor vetA
        System.out.println("\n=== Conteúdo do Vetor A ===");
        for (int i = 0; i < 4; i++) {
            System.out.println("vetA[" + i + "] = " + vetA[i]);
        }
        
        // Calcula e imprime a soma de todos os valores
        int soma = 0;
        for (int i = 0; i < 4; i++) {
            soma += vetA[i];
        }
        System.out.println("\nSoma total dos valores: " + soma);
        
        // Calcula e imprime a média
        double media = soma / 4.0;
        System.out.println("Média dos valores: " + media);
    }
}

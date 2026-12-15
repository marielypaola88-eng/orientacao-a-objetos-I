import java.io.BufferedReader;
import java.io.InputStreamReader;

public class VetB {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(
                new InputStreamReader(System.in));
        
        // Declara vetor vetA com 4 posições do tipo int
        int vetA[] = new int[4];
        
        // Declara vetor vetB com 4 posições do tipo String
        String vetB[] = new String[4];
        
        // Solicita valores para o vetor vetA
        System.out.println("=== Lendo valores para o vetor A (inteiros) ===");
        for (int i = 0; i < 4; i++) {
            System.out.println("Informe o valor inteiro para vetA[" + i + "]:");
            vetA[i] = Integer.parseInt(reader.readLine());
        }
        
        // Solicita valores para o vetor vetB
        System.out.println("\n=== Lendo valores para o vetor B (strings) ===");
        for (int i = 0; i < 4; i++) {
            System.out.println("Informe o valor string para vetB[" + i + "]:");
            vetB[i] = reader.readLine();
        }
        
        // Imprime o conteúdo de vetB, repetindo a quantidade de vezes expressa em vetA
        System.out.println("\n=== Resultado ===");
        for (int i = 0; i < 4; i++) {
            System.out.println("vetA[" + i + "] = " + vetA[i] + " | vetB[" + i + "] = " + vetB[i]);
            
            // Repete vetB[i] a quantidade de vezes especificada em vetA[i]
            for (int j = 0; j < vetA[i]; j++) {
                System.out.print(vetB[i] + " ");
            }
            System.out.println(); // Quebra de linha após repetições
        }
    }
}

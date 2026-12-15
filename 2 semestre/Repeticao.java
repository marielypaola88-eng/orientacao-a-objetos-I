public class Repeticao {
    public static void main(String args[]) {
        int qtde = 5; // Define a quantidade de repetições

        // Laço for: executa um número determinado de vezes
        System.out.println("Repeticao do tipo for");
        for (int i = 0; i < qtde; i++) {
            System.out.println(i); // Mostra o valor atual de i
            // Poderia ser escrito como: (int i = 10; i > qtde; i--)
        }

        // Laço while: executa enquanto a condição for verdadeira
        System.out.println("Repeticao do tipo while");
        int cont = 0;
        while (cont <= qtde) { // Testa a condição antes de executar
            System.out.println(cont);
            cont++;
        }

        // Laço do...while: executa pelo menos uma vez antes de testar a condição
        System.out.println("Repeticao do tipo do..while");
        cont = 0;
        do {
            System.out.println(cont);
            cont++;
        } while (cont < qtde); // Executa uma vez para depois testar
    }
}

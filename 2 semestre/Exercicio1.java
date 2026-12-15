public class Exercicio1 {
    public static void main(String[] var0) {
        String frase1, frase2, frase3;
        frase1 = "A linguagem Java é poderosa e";
        frase2 = "plataforma";
        frase3 = "acessível";

        System.out.println("frase1 = [" + frase1 + "]");
        System.out.println("frase2 = [" + frase2 + "]");
        System.out.println("frase3 = [" + frase3 + "]");
        // Remove espaços no início e no final.
        // String é imutável, portanto o resultado é atribuído novamente.
        frase1 = frase1.trim();

        // Substitui "linguagem" pelo conteúdo de frase2.
        frase1 = frase1.replace("linguagem", frase2);

        // Acrescenta o conteúdo de frase3 ao final.
        frase1 = frase1 + " " + frase3;

        // As duas variáveis recebem o mesmo resultado.
        frase2 = frase3 = frase1;

        System.out.println("frase final: " + frase1);

    }
}

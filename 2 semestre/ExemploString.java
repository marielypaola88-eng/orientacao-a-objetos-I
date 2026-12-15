public class ExemploString {
    public static void main(String[] args) {
        // Declara tres variaveis que poderao armazenar objetos do tipo String.
        String str1, str2, str3;

        // Cria uma String com espacos no inicio e no final.
        str1 = "um texto qualquer .xxxx...";

        // Exibe a String entre colchetes para deixar os espacos visiveis.
        System.out.println("[" + str1 + "]");

        // trim() remove os espacos em branco do inicio e do final da String.
        // Strings sao imutaveis: o resultado precisa ser atribuido novamente.
        str1 = str1.trim();
        System.out.println("apos o trim [" + str1 + "]");

        // length() retorna a quantidade de caracteres da String.
        System.out.println("tamanho do str1 = "
             + str1.length());
            
        // replace() substitui todas as ocorrencias de um trecho por outro.
        str2 = str1.replace("texto","teste");
        System.out.println("str2[" + str2 + "]");

        // Tambem e possivel substituir um caractere, como o ponto, por texto.
        str2 = str2.replace(".", "$$");
        System.out.println("str2[" + str2 + "]");

        // substring(inicio, fim) extrai caracteres do indice inicio ate antes
        // do indice fim. Os indices de uma String comecam em zero.
        str2 = str1.substring(3, 8);
         System.out.println("str2[" + str2 + "]");

        // indexOf() procura a posicao da primeira ocorrencia de um trecho.
        // Neste caso, a posicao do caractere @ separa usuario e dominio.
        str2 = "joao.silva@gmail.com";
        int posicao = str2.indexOf("@");
        System.out.println(str2
            + " - @ esta na posicao " + posicao);

            // Extrai o usuario, do inicio ate antes do caractere @.
            System.out.println("Usuario: "
                + str2.substring(0, str2.indexOf("@")));

                // Extrai o dominio, a partir do caractere depois do @,
                // e converte o resultado para letras maiusculas.
                System.out.println("Dominio: "
                    + str2.substring(str2.indexOf("@") + 1).toUpperCase());

            /* toUpperCase() transforma os caracteres em maiusculos.
               toLowerCase() transforma os caracteres em minusculos. */

            // valueOf() converte um valor de outro tipo, neste caso int,
            // para uma String.
            int valor = 5;
            str3 = String.valueOf(valor);
            System.out.println("valor convertido para String = " + str3);

            // split() divide a String sempre que encontra o separador informado.
            // O resultado e um vetor de Strings.
            String valores = "4/6/2/55/22/9";
            String[] arrayValores = valores.split("/");

            // Acessa o elemento de indice 3, que e o quarto item do vetor.
            System.out.println("arrayValores[3] = "
                + arrayValores[3]);
            
                // O for percorre o vetor do primeiro ao ultimo elemento.
                // length informa quantos elementos existem no vetor.
                System.out.println("Percorrendo arrayValores");
                for(int i = 0; i < arrayValores.length; i++){
                    // i representa o indice atual durante a repeticao.
                    System.out.println("arrayValores[" + i +  "] = "
                        + arrayValores[i]);
                }
    }
    
}
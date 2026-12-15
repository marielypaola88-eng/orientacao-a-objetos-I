public class Exercicio2 {
    //Exercício 2: Descobrindo Iniciais
//Crie um programa que:
//● Declare uma String chamada nomeCompleto com o valor
//"Ana Carolina Souza".
//● Extraia e imprima na tela as iniciais do nome armazenado em
//nomeCompleto.
//● Imprima na tela a informação de quantas palavras existem
//em nomeCompleto.
public static void main(String[] args) {
    
    // Atribui o nome completo à variavel.
   String nomeCompleto = "Ana Carolina Souza";

    // Exibe o nome completo no console.
    System.out.println(nomeCompleto);
    
// O metodo substring(inicio, fim) extrai uma parte da String.
// Os indices comecam em zero e o indice final nao e incluido.
// Indice 0: A, indice 4: C e indice 13: S.
// Assim, sao extraidas as iniciais de Ana, Carolina e Souza.
    String nomeIniciais = nomeCompleto.substring(0,1)
    + nomeCompleto.substring(4,5)
    + nomeCompleto.substring(13,14);

    // Exibe as iniciais que foram extraidas.
    System.out.println(nomeIniciais);

    // Divide o nome em um vetor, usando o espaco como separador.
    String[] valores = nomeCompleto.split(" ");

    // length informa quantas palavras existem no vetor.
    System.out.println("quantidade de palavras: " + valores.length);
}
}


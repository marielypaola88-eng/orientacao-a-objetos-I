import java.util.ArrayList; // Importa a classe ArrayList, usada para crira uma lista que pode crscer dinamicamente
import java.util.Scanner; // Importa a classe Scanner, usada para ler dados digitados pelo usuario

public class CadastrarAluno {
    
    public static void main(String[] args) {
        // Cria um Scanner para ler oque o usuarioo digitar no teclado
        Scanner scanner = new Scanner(System.in);
        
        // Cria uma lista vazia de String, que vai guardar os nomes dos alunos cadastrados
        ArrayList<String> alunos = new ArrayList<>();

        // variavel que vai guarda a opcao escolhida pelo usuario no menu 
        int opcao;

        //"do-while" repete o bloco de codigo pelo menos uma vez,
        // e continua repetindo enquanto a opcao escolhida for diferente de 0
        do {
            // como se fosse printf para exibir o texto na tela
            // Exibe o menu de opcoes para o usuario

            System.out.println("\n1 - Cadastrar aluno");
            System.out.println("2 - Listar alunos");
            System.out.print("0 - Sair ");
            System.out.print("Opcao: ");

            // le o numero digitado pelo usuario e guarda na variavel "opcao"
            opcao = scanner.nextInt();

            // o nextInt() nao consome o "Enter" que o usuario digitou depois do numero
            scanner.nextLine();

            if (opcao == 1) {
                
                System.out.print("Nome do aluno: ");
                String nome = scanner.nextLine();
                
                System.out.print("Idade do aluno: ");
                String idade = scanner.nextLine();

                String dadosAlunos = "nome: " + nome + "\nidade: " + idade + " anos";
                alunos.add(dadosAlunos);

                System.out.println("Aluno cadastrado!");

            } else if (opcao == 2) {
                System.out.println("--- Alunos cadastrados ---");
                for (int i = 0; i <alunos.size(); i++) {
                
                System.out.println((i + 1) + "-" + alunos.get(i));
                }
            }

        } while (opcao !=0);
        System.out.println("Programa encerrado.");
        scanner.close();
    }
}

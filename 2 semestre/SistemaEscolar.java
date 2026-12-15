import java.io.BufferedReader;
import java.io.InputStreamReader;

public class SistemaEscolar {
    BufferedReader reader; //declara um leitor para receber dados digitados
    Escola e1; // declara uma variavel que representa uma escola

    public static void main(String[] args) throws Exception { //e o ponto de inicio do programa
    SistemaEscolar se = new SistemaEscolar(); // cria um objeto do sistema
        se.e1 = new Escola(); // cria um objeto Escola dentro do sistema.

        se.reader = new BufferedReader(
                new InputStreamReader(System.in)); // conecta o leitor ao teclado.

        System.out.println("Nome da Escola: "); // exibe uma mensagem na tela
        se.e1.setNome(se.reader.readLine()); // recebe o nome da escola digitado pelo usuario e armazena na variavel e1

        System.out.println("Telefone: ");  // exibe uma mensagem na tela
        se.e1.setFone(se.reader.readLine()); // recebe o telefone da escola digitado pelo usuario e armazena na variavel e1

        se.menu(); // chama o metodo menu do sistema
    }

    private void menu() throws Exception {
        String opcao = "";
        while (!opcao.equals("4")) {
            System.out.println("-------------------");
            System.out.println("[1] Cadastrar nova turma ");
            System.out.println("[2] Listar turmas existentes");
            System.out.println("[3] Consultar uma turma");
            System.out.println("[4] Sair");
            opcao = this.reader.readLine();
            switch (opcao) {
                case "1":
                    cadastrarTurma();
                    break;
                case "2":
                    listarTurmas();
                    break;
                case "3":
                    consultarTurma();
                    break;
                default:
                    break;
            }
        }
    }

    private void cadastrarTurma() throws Exception {
        Turma t = new Turma();
        System.out.println("CADASTRO DE TURMA");
        System.out.println("Nro da turma: ");

        /*
         * String num = reader.readLine();
         * int nroInt = Integer.parseInt(num);
         * t.setNroTurma(nroInt);
         * ou:
         */
        t.setNroTurma(Integer.parseInt(reader.readLine()));

        System.out.println("Nome do curso: ");
        t.setNomeCurso(reader.readLine());
        System.out.println("Ano de ingresso: ");
        t.setAnoIngresso(Integer.parseInt(reader.readLine()));

        System.out.println("---Alunos---");
        for (int i = 0; i < 40; i++) {
            System.out.println("Nome do aluno: ");
            String nome = reader.readLine();
            if (nome.equals("")) {
                break;
            }
            Aluno aluno = new Aluno();
            aluno.setNome(nome);
            System.out.println("Matricula");
            aluno.setMatricula(reader.readLine());
            System.out.println("Nota 1: ");
            aluno.setNota1(Float.parseFloat(reader.readLine()));
            System.out.println("Nota 2: ");
            aluno.setNota2(Float.parseFloat(reader.readLine()));
            System.out.println("Nota 3: ");
            aluno.setNota3(Float.parseFloat(reader.readLine()));
            System.out.println("Nota 4: ");
            aluno.setNota4(Float.parseFloat(reader.readLine()));
            t.setAluno(aluno);
        }
        e1.setTurma(t);
    }

    public void listarTurmas(){
        System.out.println("------------------");
        System.out.println("Listagem de Turmas");
        for (int i = 0; i < e1.getQtdeTurmas(); i++) {
            // System.out.println("Numero: " + e1.getTurma(i).getNroTurma()
            //   + " - Curso: " + e1.getTurma(i).getNomeCurso()
            //  + " - Ano: " + e1.getTurma(i).getAnoIngresso()
            //    + " - Qtde alunos: " + e1.getTurma(i).getqtdeAlunos());
            // ou
            Turma t = e1.getTurma(i);
            System.out.println("Numero: " + t.getNroTurma()
                + " - Curso: " + t.getNomeCurso()
                + " - Ano: " + t.getAnoIngresso()
                + " - Qtde alunos: " + t.getqtdAlunos());
        }
    }

    private void consultarTurma() throws Exception{
        System.out.println("------------------");
        System.out.println("Consulta de Turma");
        System.out.println("Numero da Turma");
        int numTurma = Integer.parseInt(reader.readLine());
        boolean achou = false;
        for (int i = 0; i < e1.getQtdeTurmas(); i++) {
            Turma t = e1.getTurma(i);
            if(t.getNroTurma() == numTurma){
                System.out.println("[ALUNOS DA TURMA]");
                int posAluno = 0;
                while (t.getAluno(posAluno) != null)  {
                    String linha = "Nome: " + t.getAluno(posAluno).getNome()
                        + " - Matricula: " + t.getAluno(posAluno).getMatricula()
                        + " - Media: " + t.getAluno(posAluno).calcularMedia();
                    System.out.println(linha);
                    posAluno++;
                }
                achou = true;
                break;
            }
        }
        if(!achou){
            System.out.println("Turma nao encontrada!");
        }
    }
}

public class Turma {
    private int nroTurma;
    private String nomeCurso;
    private int anoIngresso;
    private int qtdAlunos;
    private Aluno[] vetAlunos;


    public Turma(){
        this.vetAlunos = new Aluno[40];
    }

    public int getNroTurma() {
        return this.nroTurma;
    }
    public void setNroTurma(int nroTurma) {
        this.nroTurma = nroTurma;
    }
    

    public String getNomeCurso() {
        return this.nomeCurso;
    }
    public void setNomeCurso(String nomeCurso) {
        this.nomeCurso = nomeCurso;
    }

    public int getAnoIngresso() {
        return this.anoIngresso;
    }
    public void setAnoIngresso(int anoIngresso) {
        this.anoIngresso = anoIngresso;
    }

    public int getqtdAlunos() {
        return qtdAlunos;
    }

    public Aluno getAluno(int pos){
        return this.vetAlunos[pos];
    }
    public void setAluno(Aluno a){
        if(this.qtdAlunos < 40){}
        this.vetAlunos[qtdAlunos] = a;
        qtdAlunos++;
    }

}

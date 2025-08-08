public class Curso {
    private String nome;

    private int alunos;

    public Curso(int alunos, String nome){
        this.alunos = alunos;
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getAlunos() {
        return alunos;
    }

    public void setAlunos(int alunos) {
        this.alunos = alunos;
    }
}

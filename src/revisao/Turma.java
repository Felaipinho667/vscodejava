package src.revisao;

import java.util.List;

public class Turma {
    
    public int id;
    public String nome;
    public  String curso;
    public List<Aluno> alunos;
    public int totalAlunos;

    public Turma(){

    }
    public Turma(int id, String nome, String curso, List<Aluno> alunos, int totalAlunos){

        this.id = id;
        this.nome = nome;
        this.curso = curso;
        this.alunos = alunos;
        this.totalAlunos = totalAlunos;
        
    }

    
}

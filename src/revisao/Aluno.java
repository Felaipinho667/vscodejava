package src.revisao;

public class Aluno {

    public int id;
    public String nome;
    public int idade;
    public float nota1;
    public float nota2;

    public Aluno (){

    }

    public Aluno (int id, String nome, int idade, float nota1, float nota2){
        this.id = id;
        this.nome = nome;
        this.idade = idade;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }
        
        float calcularMedia(){
            return (nota1 + nota2) / 2;
        }

    }

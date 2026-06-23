package Nível_3_Díficil_Sistema_de_Credenciamento_de_Hackathon;

public class Participante {

    private String nome;
    private int idade;
    private String matricula;

    public Participante(String nome, int idade, String matricula) {
        this.nome = nome;
        setIdade(idade);
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public void setIdade(int idade) {
        if (idade >= 14 && idade <= 21) {
            this.idade = idade;
        } else {
            throw new IllegalArgumentException("Idade inválida");
        }
    }

    @Override
    public String toString() {
        return "Nome: " + nome +
                " | Idade: " + idade +
                " | Matrícula: " + matricula;
    }
}


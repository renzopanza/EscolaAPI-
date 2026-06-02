package br.com.escola.model;

import javax.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.util.Objects;

@XmlRootElement
public class Aluno implements Serializable {

    private static final long serialVersionUID = 1L;

    private int    matricula;
    private String nome;
    private int    idade;
    private String email;

    public Aluno() {
    }

    public Aluno(int matricula, String nome, int idade, String email) {
        this.matricula = matricula;
        this.nome      = nome;
        this.idade     = idade;
        this.email     = email;
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Aluno)) return false;
        Aluno aluno = (Aluno) o;
        return matricula == aluno.matricula;
    }

    @Override
    public int hashCode() {
        return Objects.hash(matricula);
    }

    @Override
    public String toString() {
        return "Aluno{" +
                "matricula=" + matricula +
                ", nome='"   + nome  + '\'' +
                ", idade="   + idade +
                ", email='"  + email + '\'' +
                '}';
    }
}

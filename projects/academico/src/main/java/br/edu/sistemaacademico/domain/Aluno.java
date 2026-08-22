package br.edu.sistemaacademico.domain;

import java.util.ArrayList;
import java.util.List;

public class Aluno {

    private String identificadorAcademico;
    private String nome;
    private String email;
    private List<Matricula> matriculas = new ArrayList<>();

    public Aluno(String identificadorAcademico, String nome, String email) {

        if (identificadorAcademico == null || identificadorAcademico.isBlank()) {
            throw new IllegalArgumentException("Identificador acadêmico é obrigatório.");
        }

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome é obrigatório.");
        }

        if (email == null || email.isBlank() || !email.contains("@")) {
            throw new IllegalArgumentException("E-mail inválido.");
        }

        this.identificadorAcademico = identificadorAcademico;
        this.nome = nome;
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {

        if (email == null || email.isBlank() || !email.contains("@")) {
            throw new IllegalArgumentException("E-mail inválido.");
        }

        this.email = email;
    }

    public List<Matricula> getMatriculas() {
        return List.copyOf(matriculas);
    }

    public boolean jaFoiAprovado(Disciplina disciplina) {

        for (Matricula matricula : matriculas) {
            if (matricula.getOfertaDisciplina().getDisciplina().equals(disciplina)
                    && matricula.getResultado() == ResultadoAcademico.APROVADO) {
                return true;
            }
        }

        return false;
    }

    void adicionarMatricula(Matricula matricula) {
        matriculas.add(matricula);
    }

    @Override
    public String toString() {
        return identificadorAcademico + " " + nome + " " + email;
    }
}

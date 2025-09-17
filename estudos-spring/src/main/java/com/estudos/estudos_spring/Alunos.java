package com.estudos.estudos_spring;

public class Alunos {
    
    private int id;
    private int curso_id;
    private String nome;
    private String cpf;
    private String matricula;
    private String email;
    private String telefone;


    public Alunos() {
    };

    public Alunos( int id,
        
                    String nome,
                  String cpf,
                  String matricula,
                  String email,
                  String telefone) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.matricula = matricula;
        this.email = email;
        this.telefone = telefone;
    };

    public int getId(){
        return id;
    }

    public String getNome(){
        return nome;
    }

    public String getCpf(){
        return cpf;
    }

    public String getMatricula(){
        return matricula;
    }

    public String getEmail(){
        return email;
    }

    public String getTelefone(){
        return telefone;
    }

    public void setId(int id){
        this.id = id;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public void setCpf(String cpf){
        this.cpf = cpf;
    }

    public void setMatricula(String matricula){
        this.matricula = matricula;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public void setTelefone(String telefone){
        this.telefone = telefone;
    }

    public int getCurso_id() {
        return curso_id;
    }

    public void setCurso_id(int curso_id) {
        this.curso_id = curso_id;
    }

}

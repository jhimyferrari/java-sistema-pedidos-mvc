package br.edu.ifpr.sistemapedidos.model.entity;

public class Categoria {
    private Long id;
    private String nome;

    public Categoria() {

    }

    @Override
    public String toString() {
        return nome;
    }

    public Categoria(Long id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public Categoria(String nome) {
        this.nome = nome;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

}

/*
 * Projeto: Urna Eletronica Simulada - AV3 POO
 * Descricao: Entidade que representa um partido politico.
 */
package br.edu.unijorge.urna.modelo;

/**
 * Representa um partido politico vinculado aos candidatos da eleicao.
 */
public class Partido {

    private int numeroLegenda;
    private String nome;
    private String sigla;

    public Partido() {
    }

    public Partido(int numeroLegenda, String nome, String sigla) {
        this.numeroLegenda = numeroLegenda;
        this.nome = nome;
        this.sigla = sigla;
    }

    // --- Metodos de acesso e modificacao ---

    public int obterNumeroLegenda() {
        return numeroLegenda;
    }

    public void definirNumeroLegenda(int numeroLegenda) {
        this.numeroLegenda = numeroLegenda;
    }

    public String obterNome() {
        return nome;
    }

    public void definirNome(String nome) {
        this.nome = nome;
    }

    public String obterSigla() {
        return sigla;
    }

    public void definirSigla(String sigla) {
        this.sigla = sigla;
    }
}

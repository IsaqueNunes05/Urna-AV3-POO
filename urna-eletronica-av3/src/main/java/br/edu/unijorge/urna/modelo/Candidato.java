/*
 * Projeto: Urna Eletronica Simulada - AV3 POO
 * Descricao: Entidade que representa um candidato na urna eletronica.
 */
package br.edu.unijorge.urna.modelo;

/**
 * Armazena os dados de identificacao, partido, cargo e foto de um candidato.
 */
public class Candidato {

    private String numero;
    private String nome;
    private Partido partido;
    private Cargo cargo;
    private String caminhoFoto;

    public Candidato() {
    }

    public Candidato(String numero, String nome, Partido partido, Cargo cargo, String caminhoFoto) {
        this.numero = numero;
        this.nome = nome;
        this.partido = partido;
        this.cargo = cargo;
        this.caminhoFoto = caminhoFoto;
    }

    // --- Metodos de acesso e modificacao ---

    public String obterNumero() {
        return numero;
    }

    public void definirNumero(String numero) {
        this.numero = numero;
    }

    public String obterNome() {
        return nome;
    }

    public void definirNome(String nome) {
        this.nome = nome;
    }

    public Partido obterPartido() {
        return partido;
    }

    public void definirPartido(Partido partido) {
        this.partido = partido;
    }

    public Cargo obterCargo() {
        return cargo;
    }

    public void definirCargo(Cargo cargo) {
        this.cargo = cargo;
    }

    public String obterCaminhoFoto() {
        return caminhoFoto;
    }

    public void definirCaminhoFoto(String caminhoFoto) {
        this.caminhoFoto = caminhoFoto;
    }
}

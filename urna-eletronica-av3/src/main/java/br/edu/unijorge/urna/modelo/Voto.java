/*
 * Projeto: Urna Eletronica Simulada - AV3 POO
 * Descricao: Entidade que representa um voto registrado na urna.
 */
package br.edu.unijorge.urna.modelo;

/**
 * Registra um voto individual associado a um cargo e a sua categoria.
 */
public class Voto {

    private Cargo cargo;
    private TipoVoto tipoVoto;
    private String numeroCandidato;

    public Voto() {
    }

    public Voto(Cargo cargo, TipoVoto tipoVoto, String numeroCandidato) {
        this.cargo = cargo;
        this.tipoVoto = tipoVoto;
        this.numeroCandidato = numeroCandidato;
    }

    // --- Metodos de acesso e modificacao ---

    public Cargo obterCargo() {
        return cargo;
    }

    public void definirCargo(Cargo cargo) {
        this.cargo = cargo;
    }

    public TipoVoto obterTipoVoto() {
        return tipoVoto;
    }

    public void definirTipoVoto(TipoVoto tipoVoto) {
        this.tipoVoto = tipoVoto;
    }

    public String obterNumeroCandidato() {
        return numeroCandidato;
    }

    public void definirNumeroCandidato(String numeroCandidato) {
        this.numeroCandidato = numeroCandidato;
    }
}

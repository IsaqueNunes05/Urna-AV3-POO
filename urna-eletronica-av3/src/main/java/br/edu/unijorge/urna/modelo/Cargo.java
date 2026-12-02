/*
 * Projeto: Urna Eletronica Simulada - AV3 POO
 * Descricao: Enumeracao dos cargos disponiveis na eleicao.
 */
package br.edu.unijorge.urna.modelo;

/**
 * Representa os cargos politicos disputados na urna eletronica
 * e a respectiva quantidade de digitos exigida para cada um.
 */
public enum Cargo {

    VEREADOR("Vereador", 5),
    PREFEITO("Prefeito", 2);

    private final String descricao;
    private final int quantidadeDigitos;

    Cargo(String descricao, int quantidadeDigitos) {
        this.descricao = descricao;
        this.quantidadeDigitos = quantidadeDigitos;
    }

    // --- Metodos de acesso ---

    public String obterDescricao() {
        return descricao;
    }

    public int obterQuantidadeDigitos() {
        return quantidadeDigitos;
    }
}

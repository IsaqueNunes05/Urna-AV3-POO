/*
 * Projeto: Urna Eletronica Simulada - AV3 POO
 * Descricao: Representa uma linha de apuracao no relatorio da eleicao.
 */
package br.edu.unijorge.urna.modelo;

/**
 * Consolida a quantidade absoluta e o percentual de votos de um candidato
 * ou categoria (votos brancos e nulos) para exibicao no relatorio.
 */
public class ItemRelatorio {

    private String rotulo;
    private int quantidadeVotos;
    private int percentual;

    public ItemRelatorio(String rotulo, int quantidadeVotos, int percentual) {
        this.rotulo = rotulo;
        this.quantidadeVotos = quantidadeVotos;
        this.percentual = percentual;
    }

    // --- Metodos de formatacao e acesso ---

    public String formatarLinha() {
        return rotulo + ": " + percentual + "% (" + quantidadeVotos + " votos)";
    }

    public String obterRotulo() {
        return rotulo;
    }

    public int obterQuantidadeVotos() {
        return quantidadeVotos;
    }

    public int obterPercentual() {
        return percentual;
    }
}

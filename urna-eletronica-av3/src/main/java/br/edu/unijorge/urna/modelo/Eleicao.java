/*
 * Projeto: Urna Eletronica Simulada - AV3 POO
 * Descricao: Controla o estado da votacao e a sequencia de cargos.
 */
package br.edu.unijorge.urna.modelo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Mantem o ciclo de vida da eleicao (aguardando inicio, em andamento e encerrada)
 * e a ordem de votacao dos cargos para cada eleitor.
 */
public class Eleicao {

    private boolean iniciada;
    private boolean encerrada;
    private int indiceCargoAtual;
    private List<Cargo> ordemCargos;
    private List<Voto> votosRegistrados;

    public Eleicao() {
        this.iniciada = false;
        this.encerrada = false;
        this.indiceCargoAtual = 0;
        this.ordemCargos = Arrays.asList(Cargo.VEREADOR, Cargo.PREFEITO);
        this.votosRegistrados = new ArrayList<>();
    }

    // --- Metodos de controle de ciclo de vida ---

    public void iniciarVotacao() {
        this.iniciada = true;
        this.encerrada = false;
        this.indiceCargoAtual = 0;
    }

    public void encerrarVotacao() {
        this.encerrada = true;
    }

    // --- Metodos de navegacao de cargos e votos ---

    public Cargo obterCargoAtual() {
        return ordemCargos.get(indiceCargoAtual);
    }

    public boolean avancarCargo() {
        if (indiceCargoAtual + 1 < ordemCargos.size()) {
            indiceCargoAtual++;
            return true;
        }
        indiceCargoAtual = 0;
        return false;
    }

    public void adicionarVoto(Voto voto) {
        votosRegistrados.add(voto);
    }

    public List<Cargo> obterOrdemCargos() {
        return ordemCargos;
    }

    public List<Voto> obterVotosRegistrados() {
        return votosRegistrados;
    }

    public boolean verificarIniciada() {
        return iniciada;
    }

    public boolean verificarEncerrada() {
        return encerrada;
    }
}

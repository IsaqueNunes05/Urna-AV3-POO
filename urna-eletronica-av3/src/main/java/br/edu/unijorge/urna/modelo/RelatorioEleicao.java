/*
 * Projeto: Urna Eletronica Simulada - AV3 POO
 * Descricao: Agrupa os resultados da eleicao separados por cargo.
 */
package br.edu.unijorge.urna.modelo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Encapsula os itens consolidados de apuracao para cada cargo da eleicao.
 */
public class RelatorioEleicao {

    private String titulo;
    private Map<Cargo, List<ItemRelatorio>> itensPorCargo;

    public RelatorioEleicao(String titulo) {
        this.titulo = titulo;
        this.itensPorCargo = new LinkedHashMap<>();
    }

    // --- Metodos de manipulacao e consulta ---

    public void adicionarItensCargo(Cargo cargo, List<ItemRelatorio> itens) {
        itensPorCargo.put(cargo, itens);
    }

    public String obterTitulo() {
        return titulo;
    }

    public Map<Cargo, List<ItemRelatorio>> obterItensPorCargo() {
        return itensPorCargo;
    }
}

/*
 * Projeto: Urna Eletronica Simulada - AV3 POO
 * Descricao: Interface de contrato para persistencia dos dados eleitorais.
 */
package br.edu.unijorge.urna.persistencia;

import br.edu.unijorge.urna.modelo.Candidato;
import br.edu.unijorge.urna.modelo.Cargo;
import br.edu.unijorge.urna.modelo.Voto;
import java.util.List;

/**
 * Define as operacoes abstratas de armazenamento e recuperacao
 * de candidatos e votos no banco de dados.
 */
public interface RepositorioEleitoral {

    void salvarCandidato(Candidato candidato);

    List<Candidato> listarCandidatosPorCargo(Cargo cargo);

    Candidato buscarCandidato(Cargo cargo, String numero);

    void registrarVoto(Voto voto);

    List<Voto> listarTodosVotos();
}

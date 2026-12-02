/*
 * Projeto: Urna Eletronica Simulada - AV3 POO
 * Descricao: Interface uniforme da camada de negocio para a camada de apresentacao.
 */
package br.edu.unijorge.urna.negocio;

import br.edu.unijorge.urna.modelo.Candidato;
import br.edu.unijorge.urna.modelo.Cargo;
import br.edu.unijorge.urna.modelo.RelatorioEleicao;

/**
 * Fornece a interface uniforme de servicos eleitorais consumida
 * pela camada de apresentacao e controle.
 */
public interface ServicoEleitoral {

    boolean validarSenhaOperacao(String senhaDigitada);

    boolean iniciarEleicao(String senhaDigitada);

    boolean encerrarEleicao(String senhaDigitada);

    boolean verificarEleicaoIniciada();

    boolean verificarEleicaoEncerrada();

    Cargo obterCargoAtual();

    Candidato consultarCandidato(Cargo cargo, String numero);

    boolean confirmarVotoNominal(String numeroDigitado);

    boolean confirmarVotoBranco();

    RelatorioEleicao gerarRelatorio(String titulo);
}

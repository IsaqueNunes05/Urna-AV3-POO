/*
 * Projeto: Urna Eletronica Simulada - AV3 POO
 * Descricao: Controlador MVC que intermedia a interface grafica e a regra de negocio.
 */
package br.edu.unijorge.urna.controle;

import br.edu.unijorge.urna.modelo.Candidato;
import br.edu.unijorge.urna.modelo.Cargo;
import br.edu.unijorge.urna.modelo.RelatorioEleicao;
import br.edu.unijorge.urna.negocio.ServicoEleitoral;
import br.edu.unijorge.urna.visao.TelaRelatorio;
import br.edu.unijorge.urna.visao.TelaUrna;
import javax.swing.Timer;

/**
 * Coordena as interacoes do usuario no teclado da urna, gerencia o buffer
 * de digitos e atualiza o visor e as janelas de relatorio.
 */
public class ControladorUrna {

    private ServicoEleitoral servicoEleitoral;
    private TelaUrna telaUrna;
    private StringBuilder digitosAtuais;
    private boolean votoBrancoSelecionado;
    private boolean exibindoTelaFim;

    public ControladorUrna(ServicoEleitoral servicoEleitoral) {
        this.servicoEleitoral = servicoEleitoral;
        this.digitosAtuais = new StringBuilder();
        this.votoBrancoSelecionado = false;
        this.exibindoTelaFim = false;
    }

    // --- Metodos de vinculacao e inicializacao ---

    public void vincularTela(TelaUrna telaUrna) {
        this.telaUrna = telaUrna;
        atualizarTelaInicial();
    }

    private void atualizarTelaInicial() {
        digitosAtuais.setLength(0);
        telaUrna.obterPainelVisor().exibirTelaSenha("INICIAR VOTACAO", "");
    }

    // --- Metodos de tratamento de eventos do teclado ---

    public void processarDigito(String digito) {
        if (servicoEleitoral.verificarEleicaoEncerrada() || exibindoTelaFim || votoBrancoSelecionado) {
            return;
        }

        if (!servicoEleitoral.verificarEleicaoIniciada()) {
            if (digitosAtuais.length() < 5) {
                digitosAtuais.append(digito);
                telaUrna.obterPainelVisor().exibirTelaSenha("INICIAR VOTACAO", digitosAtuais.toString());
            }
            return;
        }

        Cargo cargoAtual = servicoEleitoral.obterCargoAtual();
        if (digitosAtuais.length() < cargoAtual.obterQuantidadeDigitos()) {
            digitosAtuais.append(digito);
            atualizarVisorVotacao(cargoAtual);
        }
    }

    public void processarBranco() {
        if (!servicoEleitoral.verificarEleicaoIniciada()
                || servicoEleitoral.verificarEleicaoEncerrada()
                || exibindoTelaFim) {
            return;
        }
        digitosAtuais.setLength(0);
        votoBrancoSelecionado = true;
        telaUrna.obterPainelVisor().exibirVotoBranco(servicoEleitoral.obterCargoAtual());
    }

    public void processarCorrige() {
        if (servicoEleitoral.verificarEleicaoEncerrada() || exibindoTelaFim) {
            return;
        }
        digitosAtuais.setLength(0);
        votoBrancoSelecionado = false;

        if (!servicoEleitoral.verificarEleicaoIniciada()) {
            telaUrna.obterPainelVisor().exibirTelaSenha("INICIAR VOTACAO", "");
        } else {
            telaUrna.obterPainelVisor().exibirVotacaoEmAndamento(servicoEleitoral.obterCargoAtual(), "");
        }
    }

    public void processarConfirma() {
        if (servicoEleitoral.verificarEleicaoEncerrada() || exibindoTelaFim) {
            return;
        }

        if (!servicoEleitoral.verificarEleicaoIniciada()) {
            tratarConfirmacaoInicioEleicao();
            return;
        }

        String numeroDigitado = digitosAtuais.toString();
        if (!votoBrancoSelecionado && servicoEleitoral.validarSenhaOperacao(numeroDigitado)) {
            tratarEncerramentoEleicao();
            return;
        }

        if (!votoBrancoSelecionado && numeroDigitado.isEmpty()) {
            return;
        }

        boolean possuiProximoCargo;
        if (votoBrancoSelecionado) {
            possuiProximoCargo = servicoEleitoral.confirmarVotoBranco();
        } else {
            possuiProximoCargo = servicoEleitoral.confirmarVotoNominal(numeroDigitado);
        }

        prepararProximoPassoVotacao(possuiProximoCargo);
    }

    // --- Metodos auxiliares de fluxo ---

    private void tratarConfirmacaoInicioEleicao() {
        if (servicoEleitoral.iniciarEleicao(digitosAtuais.toString())) {
            digitosAtuais.setLength(0);
            RelatorioEleicao relatorioInicial = servicoEleitoral.gerarRelatorio("Relatorio Inicial (Zeresima)");
            TelaRelatorio janelaRelatorio = new TelaRelatorio(telaUrna, relatorioInicial);
            janelaRelatorio.setVisible(true);
            telaUrna.obterPainelVisor().exibirVotacaoEmAndamento(servicoEleitoral.obterCargoAtual(), "");
        } else {
            telaUrna.obterPainelVisor().exibirMensagemErroSenha();
        }
    }

    private void tratarEncerramentoEleicao() {
        servicoEleitoral.encerrarEleicao(digitosAtuais.toString());
        RelatorioEleicao relatorioFinal = servicoEleitoral.gerarRelatorio("Relatorio Final da Eleicao");
        TelaRelatorio janelaRelatorio = new TelaRelatorio(telaUrna, relatorioFinal);
        janelaRelatorio.setVisible(true);
    }

    private void atualizarVisorVotacao(Cargo cargoAtual) {
        String numeroDigitado = digitosAtuais.toString();
        telaUrna.obterPainelVisor().exibirVotacaoEmAndamento(cargoAtual, numeroDigitado);

        if (servicoEleitoral.validarSenhaOperacao(numeroDigitado)) {
            return;
        }

        if (numeroDigitado.length() == cargoAtual.obterQuantidadeDigitos()) {
            Candidato candidato = servicoEleitoral.consultarCandidato(cargoAtual, numeroDigitado);
            if (candidato != null) {
                telaUrna.obterPainelVisor().exibirCandidatoEncontrado(candidato);
            } else {
                telaUrna.obterPainelVisor().exibirNumeroInexistente();
            }
        }
    }

    private void prepararProximoPassoVotacao(boolean possuiProximoCargo) {
        digitosAtuais.setLength(0);
        votoBrancoSelecionado = false;

        if (possuiProximoCargo) {
            telaUrna.obterPainelVisor().exibirVotacaoEmAndamento(servicoEleitoral.obterCargoAtual(), "");
        } else {
            exibindoTelaFim = true;
            telaUrna.obterPainelVisor().exibirTelaFim();
            Timer temporizador = new Timer(2000, evento -> {
                exibindoTelaFim = false;
                telaUrna.obterPainelVisor().exibirVotacaoEmAndamento(servicoEleitoral.obterCargoAtual(), "");
            });
            temporizador.setRepeats(false);
            temporizador.start();
        }
    }
}

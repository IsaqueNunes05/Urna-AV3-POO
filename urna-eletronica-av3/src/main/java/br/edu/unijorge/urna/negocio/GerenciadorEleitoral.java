/*
 * Projeto: Urna Eletronica Simulada - AV3 POO
 * Descricao: Implementa as regras de negocio da urna eletronica.
 */
package br.edu.unijorge.urna.negocio;

import br.edu.unijorge.urna.modelo.Candidato;
import br.edu.unijorge.urna.modelo.Cargo;
import br.edu.unijorge.urna.modelo.Eleicao;
import br.edu.unijorge.urna.modelo.ItemRelatorio;
import br.edu.unijorge.urna.modelo.Partido;
import br.edu.unijorge.urna.modelo.RelatorioEleicao;
import br.edu.unijorge.urna.modelo.TipoVoto;
import br.edu.unijorge.urna.modelo.Voto;
import br.edu.unijorge.urna.persistencia.RepositorioEleitoral;
import java.util.ArrayList;
import java.util.List;

/**
 * Centraliza a logica de negocio da eleicao, validacao de senhas,
 * apuracao de votos e carga inicial dos candidatos do simulador TSE.
 */
public class GerenciadorEleitoral implements ServicoEleitoral {

    private static final String SENHA_MESTRE = "99999";

    private Eleicao eleicao;
    private RepositorioEleitoral repositorio;

    public GerenciadorEleitoral(Eleicao eleicao, RepositorioEleitoral repositorio) {
        this.eleicao = eleicao;
        this.repositorio = repositorio;
        cadastrarCandidatosPadrao();
    }

    // --- Metodos de controle de abertura e encerramento ---

    @Override
    public boolean validarSenhaOperacao(String senhaDigitada) {
        return SENHA_MESTRE.equals(senhaDigitada);
    }

    @Override
    public boolean iniciarEleicao(String senhaDigitada) {
        if (!validarSenhaOperacao(senhaDigitada)) {
            return false;
        }
        eleicao.iniciarVotacao();
        return true;
    }

    @Override
    public boolean encerrarEleicao(String senhaDigitada) {
        if (!validarSenhaOperacao(senhaDigitada)) {
            return false;
        }
        eleicao.encerrarVotacao();
        return true;
    }

    @Override
    public boolean verificarEleicaoIniciada() {
        return eleicao.verificarIniciada();
    }

    @Override
    public boolean verificarEleicaoEncerrada() {
        return eleicao.verificarEncerrada();
    }

    // --- Metodos de consulta e registro de votacao ---

    @Override
    public Cargo obterCargoAtual() {
        return eleicao.obterCargoAtual();
    }

    @Override
    public Candidato consultarCandidato(Cargo cargo, String numero) {
        return repositorio.buscarCandidato(cargo, numero);
    }

    @Override
    public boolean confirmarVotoNominal(String numeroDigitado) {
        Cargo cargoAtual = eleicao.obterCargoAtual();
        Candidato candidato = repositorio.buscarCandidato(cargoAtual, numeroDigitado);

        Voto voto;
        if (candidato != null) {
            voto = new Voto(cargoAtual, TipoVoto.NOMINAL, numeroDigitado);
        } else {
            voto = new Voto(cargoAtual, TipoVoto.NULO, numeroDigitado);
        }

        eleicao.adicionarVoto(voto);
        repositorio.registrarVoto(voto);
        return eleicao.avancarCargo();
    }

    @Override
    public boolean confirmarVotoBranco() {
        Cargo cargoAtual = eleicao.obterCargoAtual();
        Voto voto = new Voto(cargoAtual, TipoVoto.BRANCO, "");
        eleicao.adicionarVoto(voto);
        repositorio.registrarVoto(voto);
        return eleicao.avancarCargo();
    }

    // --- Metodos de apuracao e relatorio ---

    @Override
    public RelatorioEleicao gerarRelatorio(String titulo) {
        RelatorioEleicao relatorio = new RelatorioEleicao(titulo);
        List<Voto> todosVotos = repositorio.listarTodosVotos();

        for (Cargo cargo : eleicao.obterOrdemCargos()) {
            List<ItemRelatorio> itensCargo = apurarResultadosPorCargo(cargo, todosVotos);
            relatorio.adicionarItensCargo(cargo, itensCargo);
        }
        return relatorio;
    }

    private List<ItemRelatorio> apurarResultadosPorCargo(Cargo cargo, List<Voto> todosVotos) {
        List<Voto> votosCargo = new ArrayList<>();
        for (Voto voto : todosVotos) {
            if (voto.obterCargo() == cargo) {
                votosCargo.add(voto);
            }
        }

        int totalVotosCargo = votosCargo.size();
        List<ItemRelatorio> itens = new ArrayList<>();
        List<Candidato> candidatos = repositorio.listarCandidatosPorCargo(cargo);

        for (Candidato candidato : candidatos) {
            int quantidade = contarVotosCandidato(votosCargo, candidato.obterNumero());
            int percentual = calcularPercentual(quantidade, totalVotosCargo);
            String rotulo = candidato.obterNome() + " (" + candidato.obterNumero() + ")";
            itens.add(new ItemRelatorio(rotulo, quantidade, percentual));
        }

        int quantidadeBrancos = contarVotosPorTipo(votosCargo, TipoVoto.BRANCO);
        int quantidadeNulos = contarVotosPorTipo(votosCargo, TipoVoto.NULO);

        itens.add(new ItemRelatorio("Votos Brancos", quantidadeBrancos,
                calcularPercentual(quantidadeBrancos, totalVotosCargo)));
        itens.add(new ItemRelatorio("Votos Nulos", quantidadeNulos,
                calcularPercentual(quantidadeNulos, totalVotosCargo)));

        return itens;
    }

    private int contarVotosCandidato(List<Voto> votos, String numeroCandidato) {
        int contador = 0;
        for (Voto voto : votos) {
            if (voto.obterTipoVoto() == TipoVoto.NOMINAL
                    && numeroCandidato.equals(voto.obterNumeroCandidato())) {
                contador++;
            }
        }
        return contador;
    }

    private int contarVotosPorTipo(List<Voto> votos, TipoVoto tipo) {
        int contador = 0;
        for (Voto voto : votos) {
            if (voto.obterTipoVoto() == tipo) {
                contador++;
            }
        }
        return contador;
    }

    private int calcularPercentual(int parte, int total) {
        if (total == 0) {
            return 0;
        }
        return (int) Math.round((parte * 100.0) / total);
    }

    // --- Metodos de carga inicial de dados ---

    // --- Metodos de carga inicial de dados ---

    private void cadastrarCandidatosPadrao() {
        if (!repositorio.listarCandidatosPorCargo(Cargo.VEREADOR).isEmpty()) {
            return;
        }

        Partido partidoZelda = new Partido(91, "Partido The Legend of Zelda", "PZelda");
        Partido partidoPacman = new Partido(92, "Partido Pac-Man", "PPac");
        Partido partidoUndertale = new Partido(93, "Partido Undertale", "PUnder");
        Partido partidoGrandTheftAuto = new Partido(94, "Partido Grand Theft Auto", "PGta");
        Partido partidoGodOfWar = new Partido(95, "Partido God of War", "PGow");

        // Candidatos a Vereador
        // Candidatos a Vereador
        repositorio.salvarCandidato(new Candidato("91001", "Link", partidoZelda, Cargo.VEREADOR, "/imagens/link.png"));
        repositorio.salvarCandidato(new Candidato("91002", "Ganondorf", partidoZelda, Cargo.VEREADOR, "/imagens/ganondorf.png"));
        repositorio.salvarCandidato(new Candidato("91003", "Impa", partidoZelda, Cargo.VEREADOR, "/imagens/impa.png"));

        repositorio.salvarCandidato(new Candidato("92001", "Blinky", partidoPacman, Cargo.VEREADOR, "/imagens/blinky.png"));
        repositorio.salvarCandidato(new Candidato("92002", "Pinky", partidoPacman, Cargo.VEREADOR, "/imagens/pinky.png"));
        repositorio.salvarCandidato(new Candidato("92003", "Inky", partidoPacman, Cargo.VEREADOR, "/imagens/inky.png"));

        repositorio.salvarCandidato(new Candidato("93001", "Sans", partidoUndertale, Cargo.VEREADOR, "/imagens/sans.png"));
        repositorio.salvarCandidato(new Candidato("93002", "Papyrus", partidoUndertale, Cargo.VEREADOR, "/imagens/papyrus.png"));
        repositorio.salvarCandidato(new Candidato("93003", "Frisk", partidoUndertale, Cargo.VEREADOR, "/imagens/frisk.png"));

        repositorio.salvarCandidato(new Candidato("94001", "Tommy Vercetti", partidoGrandTheftAuto, Cargo.VEREADOR, "/imagens/tommy.png"));
        repositorio.salvarCandidato(new Candidato("94002", "Jason", partidoGrandTheftAuto, Cargo.VEREADOR, "/imagens/jason.png"));
        repositorio.salvarCandidato(new Candidato("94003", "Trevor Philips", partidoGrandTheftAuto, Cargo.VEREADOR, "/imagens/trevor.png"));

        repositorio.salvarCandidato(new Candidato("95001", "Atreus", partidoGodOfWar, Cargo.VEREADOR, "/imagens/atreus.png"));
        repositorio.salvarCandidato(new Candidato("95002", "Atena", partidoGodOfWar, Cargo.VEREADOR, "/imagens/freya.png"));
        repositorio.salvarCandidato(new Candidato("95003", "Mimir", partidoGodOfWar, Cargo.VEREADOR, "/imagens/mimir.png"));

        // Candidatos a Prefeito
        repositorio.salvarCandidato(new Candidato("91", "Princesa Zelda", partidoZelda, Cargo.PREFEITO, "/imagens/zelda.png"));
        repositorio.salvarCandidato(new Candidato("92", "Pac-Man", partidoPacman, Cargo.PREFEITO, "/imagens/pac.png"));
        repositorio.salvarCandidato(new Candidato("93", "Toriel", partidoUndertale, Cargo.PREFEITO, "/imagens/toriel.png"));
        repositorio.salvarCandidato(new Candidato("94", "Carl Johnson (CJ)", partidoGrandTheftAuto, Cargo.PREFEITO, "/imagens/cj.png"));
        repositorio.salvarCandidato(new Candidato("95", "Kratos", partidoGodOfWar, Cargo.PREFEITO, "/imagens/kratos.png"));
    }
}

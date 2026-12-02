/*
 * Projeto: Urna Eletronica Simulada - AV3 POO
 * Descricao: Implementacao da persistencia utilizando Firebase Firestore.
 */
package br.edu.unijorge.urna.persistencia;

import br.edu.unijorge.urna.modelo.Candidato;
import br.edu.unijorge.urna.modelo.Cargo;
import br.edu.unijorge.urna.modelo.Partido;
import br.edu.unijorge.urna.modelo.Voto;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/**
 * Persiste e consulta candidatos e votos no Cloud Firestore do Firebase,
 * mantendo cache local sincronizado para garantir resposta imediata na urna.
 */
public class RepositorioFirebase implements RepositorioEleitoral {

    private static final String COLECAO_CANDIDATOS = "candidatos";
    private static final String COLECAO_VOTOS = "votos";

    private Firestore bancoFirestore;
    private List<Candidato> cacheCandidatos;
    private List<Voto> cacheVotos;

    public RepositorioFirebase(Firestore bancoFirestore) {
        this.bancoFirestore = bancoFirestore;
        this.cacheCandidatos = new ArrayList<>();
        this.cacheVotos = new ArrayList<>();
        carregarDadosIniciais();
    }

    // --- Metodos de persistencia de candidatos ---

    @Override
    public void salvarCandidato(Candidato candidato) {
        cacheCandidatos.removeIf(item -> item.obterCargo() == candidato.obterCargo()
                && item.obterNumero().equals(candidato.obterNumero()));
        cacheCandidatos.add(candidato);

        if (bancoFirestore != null) {
            Map<String, Object> documento = new HashMap<>();
            documento.put("numero", candidato.obterNumero());
            documento.put("nome", candidato.obterNome());
            documento.put("cargo", candidato.obterCargo().name());
            documento.put("caminhoFoto", candidato.obterCaminhoFoto());
            documento.put("partidoNumero", candidato.obterPartido().obterNumeroLegenda());
            documento.put("partidoNome", candidato.obterPartido().obterNome());
            documento.put("partidoSigla", candidato.obterPartido().obterSigla());

            String identificador = candidato.obterCargo().name() + "_" + candidato.obterNumero();
            bancoFirestore.collection(COLECAO_CANDIDATOS).document(identificador).set(documento);
        }
    }

    @Override
    public List<Candidato> listarCandidatosPorCargo(Cargo cargo) {
        List<Candidato> resultado = new ArrayList<>();
        for (Candidato candidato : cacheCandidatos) {
            if (candidato.obterCargo() == cargo) {
                resultado.add(candidato);
            }
        }
        return resultado;
    }

    @Override
    public Candidato buscarCandidato(Cargo cargo, String numero) {
        for (Candidato candidato : cacheCandidatos) {
            if (candidato.obterCargo() == cargo && candidato.obterNumero().equals(numero)) {
                return candidato;
            }
        }
        return null;
    }

    // --- Metodos de persistencia de votos ---

    @Override
    public void registrarVoto(Voto voto) {
        cacheVotos.add(voto);

        if (bancoFirestore != null) {
            Map<String, Object> documento = new HashMap<>();
            documento.put("cargo", voto.obterCargo().name());
            documento.put("tipoVoto", voto.obterTipoVoto().name());
            documento.put("numeroCandidato", voto.obterNumeroCandidato());
            bancoFirestore.collection(COLECAO_VOTOS).add(documento);
        }
    }

    @Override
    public List<Voto> listarTodosVotos() {
        return new ArrayList<>(cacheVotos);
    }

    // --- Metodos auxiliares de sincronizacao ---

    private void carregarDadosIniciais() {
        if (bancoFirestore == null) {
            return;
        }
        try {
            List<QueryDocumentSnapshot> documentosCandidatos = bancoFirestore
                    .collection(COLECAO_CANDIDATOS).get().get().getDocuments();

            for (QueryDocumentSnapshot documento : documentosCandidatos) {
                Partido partido = new Partido(
                        documento.getLong("partidoNumero").intValue(),
                        documento.getString("partidoNome"),
                        documento.getString("partidoSigla"));

                Candidato candidato = new Candidato(
                        documento.getString("numero"),
                        documento.getString("nome"),
                        partido,
                        Cargo.valueOf(documento.getString("cargo")),
                        documento.getString("caminhoFoto"));
                cacheCandidatos.add(candidato);
            }
        } catch (InterruptedException | ExecutionException excecao) {
            System.err.println("Erro ao ler dados do Firestore: " + excecao.getMessage());
        }
    }
}

/*
 * Projeto: Urna Eletronica Simulada - AV3 POO
 * Descricao: Gerencia a conexao unica com o banco de dados Firebase Firestore.
 */
package br.edu.unijorge.urna.persistencia;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;
import java.io.FileInputStream;
import java.io.IOException;

/**
 * Responsavel por inicializar o Firebase Admin SDK e fornecer
 * a instancia do Firestore para as classes de persistencia.
 */
public class ConexaoFirebase {

    private static Firestore instanciaBanco;

    private ConexaoFirebase() {
    }

    // --- Metodos de inicializacao e acesso ---

    public static Firestore obterInstancia(String caminhoCredenciais) {
        if (instanciaBanco == null) {
            inicializarFirebase(caminhoCredenciais);
        }
        return instanciaBanco;
    }

    private static void inicializarFirebase(String caminhoCredenciais) {
        try (FileInputStream arquivoCredenciais = new FileInputStream(caminhoCredenciais)) {
            FirebaseOptions opcoes = FirebaseOptions.builder()
                    .setCredentials(GoogleCredentials.fromStream(arquivoCredenciais))
                    .build();

            if (FirebaseApp.getApps().isEmpty()) {
                FirebaseApp.initializeApp(opcoes);
            }
            instanciaBanco = FirestoreClient.getFirestore();
        } catch (IOException excecao) {
            System.err.println("Aviso: Credenciais do Firebase nao encontradas em '"
                    + caminhoCredenciais + "'. Operando em modo local.");
            instanciaBanco = null;
        }
    }
}

/*
 * Projeto: Urna Eletronica Simulada - AV3 POO
 * Descricao: Classe principal responsavel pela inicializacao do sistema.
 */
package br.edu.unijorge.urna;

import br.edu.unijorge.urna.controle.ControladorUrna;
import br.edu.unijorge.urna.modelo.Eleicao;
import br.edu.unijorge.urna.negocio.GerenciadorEleitoral;
import br.edu.unijorge.urna.negocio.ServicoEleitoral;
import br.edu.unijorge.urna.persistencia.ConexaoFirebase;
import br.edu.unijorge.urna.persistencia.RepositorioEleitoral;
import br.edu.unijorge.urna.persistencia.RepositorioFirebase;
import br.edu.unijorge.urna.visao.TelaUrna;
import com.google.cloud.firestore.Firestore;
import javax.swing.SwingUtilities;

/**
 * Ponto de entrada da aplicacao que instancia as camadas MVC,
 * conecta ao Firebase e exibe a interface grafica da urna.
 */
public class AplicacaoUrna {

    private static final String ARQUIVO_CREDENCIAIS_FIREBASE = "credenciais-firebase.json";

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Firestore bancoFirestore = ConexaoFirebase.obterInstancia(ARQUIVO_CREDENCIAIS_FIREBASE);
            RepositorioEleitoral repositorio = new RepositorioFirebase(bancoFirestore);
            Eleicao eleicao = new Eleicao();
            ServicoEleitoral servicoEleitoral = new GerenciadorEleitoral(eleicao, repositorio);

            ControladorUrna controlador = new ControladorUrna(servicoEleitoral);
            TelaUrna telaUrna = new TelaUrna(controlador);
            controlador.vincularTela(telaUrna);
            telaUrna.setVisible(true);
        });
    }
}

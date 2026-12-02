/*
 * Projeto: Urna Eletronica Simulada - AV3 POO
 * Descricao: Painel grafico que representa a tela da urna eletronica.
 */
package br.edu.unijorge.urna.visao;

import java.awt.Image;
import java.net.URL;
import br.edu.unijorge.urna.modelo.Candidato;
import br.edu.unijorge.urna.modelo.Cargo;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.image.BufferedImage;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Exibe o estado visual da votacao: caixas numericas, foto, nome e partido
 * do candidato, alem das mensagens de senha, voto em branco e voto nulo.
 */
public class PainelVisor extends JPanel {

    private JLabel rotuloCabecalho;
    private JLabel rotuloCargo;
    private JPanel painelDigitos;
    private JLabel rotuloNome;
    private JLabel rotuloPartido;
    private JLabel rotuloFoto;
    private JLabel rotuloAviso;
    private JLabel rotuloRodape;

    public PainelVisor() {
        inicializarComponentes();
    }

    // --- Metodos de construcao da interface ---

    private void inicializarComponentes() {
        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(235, 238, 240));
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.DARK_GRAY, 3),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)));
        setPreferredSize(new Dimension(520, 360));

        rotuloCabecalho = new JLabel("SEU VOTO PARA");
        rotuloCabecalho.setFont(new Font("SansSerif", Font.BOLD, 14));

        rotuloCargo = new JLabel("INICIALIZACAO");
        rotuloCargo.setFont(new Font("SansSerif", Font.BOLD, 24));

        JPanel painelTopo = new JPanel(new GridLayout(2, 1, 0, 5));
        painelTopo.setOpaque(false);
        painelTopo.add(rotuloCabecalho);
        painelTopo.add(rotuloCargo);
        add(painelTopo, BorderLayout.NORTH);

        painelDigitos = new JPanel(new GridLayout(1, 5, 8, 0));
        painelDigitos.setOpaque(false);

        rotuloNome = new JLabel("");
        rotuloNome.setFont(new Font("SansSerif", Font.PLAIN, 16));

        rotuloPartido = new JLabel("");
        rotuloPartido.setFont(new Font("SansSerif", Font.PLAIN, 16));

        rotuloAviso = new JLabel("");
        rotuloAviso.setFont(new Font("SansSerif", Font.BOLD, 18));

        JPanel painelDados = new JPanel(new GridLayout(4, 1, 5, 8));
        painelDados.setOpaque(false);
        painelDados.add(painelDigitos);
        painelDados.add(rotuloNome);
        painelDados.add(rotuloPartido);
        painelDados.add(rotuloAviso);
        add(painelDados, BorderLayout.CENTER);

        rotuloFoto = new JLabel("", SwingConstants.CENTER);
        rotuloFoto.setPreferredSize(new Dimension(130, 160));
        rotuloFoto.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        rotuloFoto.setVisible(false);
        add(rotuloFoto, BorderLayout.EAST);

        rotuloRodape = new JLabel("Aperte a tecla: CONFIRMA para confirmar / CORRIGE para reiniciar");
        rotuloRodape.setFont(new Font("SansSerif", Font.PLAIN, 12));
        rotuloRodape.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Color.GRAY));
        add(rotuloRodape, BorderLayout.SOUTH);
    }

    // --- Metodos de atualizacao de estados visuais ---

    public void exibirTelaSenha(String tituloOperacao, String digitosInseridos) {
        rotuloCabecalho.setText("CONTROLE DO MESARIO");
        rotuloCargo.setText(tituloOperacao);
        atualizarCaixasDigitos(5, digitosInseridos, true);
        rotuloNome.setText("Digite a senha de 5 digitos e pressione CONFIRMA.");
        rotuloPartido.setText("");
        rotuloAviso.setText("");
        rotuloFoto.setVisible(false);
    }

    public void exibirVotacaoEmAndamento(Cargo cargo, String digitosInseridos) {
        rotuloCabecalho.setText("SEU VOTO PARA");
        rotuloCargo.setText(cargo.obterDescricao().toUpperCase());
        atualizarCaixasDigitos(cargo.obterQuantidadeDigitos(), digitosInseridos, false);
        rotuloNome.setText("");
        rotuloPartido.setText("");
        rotuloAviso.setText("");
        rotuloFoto.setVisible(false);
    }

    public void exibirCandidatoEncontrado(Candidato candidato) {
        rotuloNome.setText("Nome: " + candidato.obterNome());
        rotuloPartido.setText("Partido: " + candidato.obterPartido().obterSigla()
                + " - " + candidato.obterPartido().obterNome());
        rotuloAviso.setForeground(new Color(0, 120, 0));
        rotuloAviso.setText("CANDIDATO SELECIONADO");
        rotuloFoto.setIcon(carregarFotoCandidato(candidato));
        rotuloFoto.setVisible(true);
    }

    public void exibirNumeroInexistente() {
        rotuloNome.setText("NUMERO ERRADO");
        rotuloPartido.setText("");
        rotuloAviso.setForeground(Color.RED);
        rotuloAviso.setText("VOTO NULO (pressione CONFIRMA para confirmar)");
        rotuloFoto.setVisible(false);
    }

    public void exibirVotoBranco(Cargo cargo) {
        rotuloCabecalho.setText("SEU VOTO PARA");
        rotuloCargo.setText(cargo.obterDescricao().toUpperCase());
        painelDigitos.removeAll();
        painelDigitos.revalidate();
        painelDigitos.repaint();
        rotuloNome.setText("");
        rotuloPartido.setText("");
        rotuloAviso.setForeground(Color.BLACK);
        rotuloAviso.setText("VOTO EM BRANCO (pressione CONFIRMA para concluir)");
        rotuloFoto.setVisible(false);
    }

    public void exibirTelaFim() {
        rotuloCabecalho.setText("");
        rotuloCargo.setText("FIM");
        rotuloCargo.setFont(new Font("SansSerif", Font.BOLD, 56));
        painelDigitos.removeAll();
        painelDigitos.revalidate();
        painelDigitos.repaint();
        rotuloNome.setText("Voto computado com sucesso!");
        rotuloPartido.setText("Aguardando proximo eleitor...");
        rotuloAviso.setText("");
        rotuloFoto.setVisible(false);
    }

    public void exibirMensagemErroSenha() {
        rotuloAviso.setForeground(Color.RED);
        rotuloAviso.setText("SENHA INCORRETA! Pressione CORRIGE.");
    }

    // --- Metodos auxiliares de renderizacao ---

    private void atualizarCaixasDigitos(int quantidadeTotal, String digitosInseridos, boolean ocultarCaractere) {
        rotuloCargo.setFont(new Font("SansSerif", Font.BOLD, 24));
        painelDigitos.removeAll();
        painelDigitos.setLayout(new GridLayout(1, quantidadeTotal, 8, 0));

        for (int i = 0; i < quantidadeTotal; i++) {
            String textoCaixa = "";
            if (i < digitosInseridos.length()) {
                textoCaixa = ocultarCaractere ? "*" : String.valueOf(digitosInseridos.charAt(i));
            }
            JLabel caixaDigito = new JLabel(textoCaixa, SwingConstants.CENTER);
            caixaDigito.setFont(new Font("SansSerif", Font.BOLD, 28));
            caixaDigito.setOpaque(true);
            caixaDigito.setBackground(Color.WHITE);
            caixaDigito.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
            painelDigitos.add(caixaDigito);
        }

        painelDigitos.revalidate();
        painelDigitos.repaint();
    }

    private ImageIcon carregarFotoCandidato(Candidato candidato) {
        String caminhoFoto = candidato.obterCaminhoFoto();
        if (caminhoFoto != null && !caminhoFoto.isEmpty()) {
            String caminhoNormalizado = caminhoFoto.startsWith("/") ? caminhoFoto : "/" + caminhoFoto;
            URL recursoImagem = getClass().getResource(caminhoNormalizado);
            if (recursoImagem != null) {
                ImageIcon iconeOriginal = new ImageIcon(recursoImagem);
                Image imagemRedimensionada = iconeOriginal.getImage()
                        .getScaledInstance(130, 160, Image.SCALE_SMOOTH);
                return new ImageIcon(imagemRedimensionada);
            }
        }
        return gerarRetratoPadrao(candidato);
    }

    private ImageIcon gerarRetratoPadrao(Candidato candidato) {
        BufferedImage imagem = new BufferedImage(130, 160, BufferedImage.TYPE_INT_RGB);
        Graphics2D pincel = imagem.createGraphics();
        pincel.setColor(new Color(45, 85, 130));
        pincel.fillRect(0, 0, 130, 160);
        pincel.setColor(Color.WHITE);
        pincel.fillOval(40, 22, 50, 50);
        pincel.fillArc(25, 78, 80, 65, 0, 180);
        pincel.setFont(new Font("SansSerif", Font.BOLD, 13));
        pincel.drawString("No " + candidato.obterNumero(), 12, 148);
        pincel.dispose();
        return new ImageIcon(imagem);
    }
}

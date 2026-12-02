/*
 * Projeto: Urna Eletronica Simulada - AV3 POO
 * Descricao: Janela principal da urna eletronica com visor e teclado.
 */
package br.edu.unijorge.urna.visao;

import br.edu.unijorge.urna.controle.ControladorUrna;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Monta a interface grafica completa da urna eletronica em Java Swing,
 * integrando o visor a esquerda e o teclado numerico/funcional a direita.
 */
public class TelaUrna extends JFrame {

    private PainelVisor painelVisor;
    private ControladorUrna controlador;

    public TelaUrna(ControladorUrna controlador) {
        this.controlador = controlador;
        inicializarJanela();
    }

    // --- Metodos de construcao da interface ---

    private void inicializarJanela() {
        setTitle("Urna Eletronica Simulada - Justica Eleitoral");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(15, 15));
        getContentPane().setBackground(new Color(220, 220, 220));

        painelVisor = new PainelVisor();
        add(painelVisor, BorderLayout.CENTER);
        add(criarPainelDireito(), BorderLayout.EAST);

        pack();
        setResizable(false);
        setLocationRelativeTo(null);
    }

    private JPanel criarPainelDireito() {
        JPanel painelDireito = new JPanel(new BorderLayout(10, 10));
        painelDireito.setBackground(new Color(45, 45, 48));
        painelDireito.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        painelDireito.setPreferredSize(new Dimension(290, 360));

        JLabel rotuloTituloJustica = new JLabel("JUSTICA ELEITORAL", SwingConstants.CENTER);
        rotuloTituloJustica.setForeground(Color.WHITE);
        rotuloTituloJustica.setFont(new Font("SansSerif", Font.BOLD, 16));
        painelDireito.add(rotuloTituloJustica, BorderLayout.NORTH);

        painelDireito.add(criarTecladoNumerico(), BorderLayout.CENTER);
        painelDireito.add(criarTecladoAcoes(), BorderLayout.SOUTH);

        return painelDireito;
    }

    private JPanel criarTecladoNumerico() {
        JPanel painelNumeros = new JPanel(new GridLayout(4, 3, 8, 8));
        painelNumeros.setOpaque(false);

        String[] ordemTeclas = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "", "0", ""};
        for (String textoTecla : ordemTeclas) {
            if (textoTecla.isEmpty()) {
                JLabel espacoVazio = new JLabel("");
                painelNumeros.add(espacoVazio);
            } else {
                JButton botaoNumero = criarBotaoNumerico(textoTecla);
                painelNumeros.add(botaoNumero);
            }
        }
        return painelNumeros;
    }

    private JButton criarBotaoNumerico(String digito) {
        JButton botao = new JButton(digito);
        botao.setFont(new Font("SansSerif", Font.BOLD, 18));
        botao.setBackground(new Color(25, 25, 28));
        botao.setForeground(Color.WHITE);
        botao.setFocusPainted(false);
        botao.addActionListener(evento -> controlador.processarDigito(digito));
        return botao;
    }

    private JPanel criarTecladoAcoes() {
        JPanel painelAcoes = new JPanel(new GridLayout(1, 3, 8, 0));
        painelAcoes.setOpaque(false);

        JButton botaoBranco = new JButton("BRANCO");
        botaoBranco.setBackground(Color.WHITE);
        botaoBranco.setForeground(Color.BLACK);
        botaoBranco.setFont(new Font("SansSerif", Font.BOLD, 11));
        botaoBranco.setFocusPainted(false);
        botaoBranco.addActionListener(evento -> controlador.processarBranco());

        JButton botaoCorrige = new JButton("CORRIGE");
        botaoCorrige.setBackground(new Color(235, 115, 35));
        botaoCorrige.setForeground(Color.BLACK);
        botaoCorrige.setFont(new Font("SansSerif", Font.BOLD, 11));
        botaoCorrige.setFocusPainted(false);
        botaoCorrige.addActionListener(evento -> controlador.processarCorrige());

        JButton botaoConfirma = new JButton("CONFIRMA");
        botaoConfirma.setBackground(new Color(45, 165, 75));
        botaoConfirma.setForeground(Color.BLACK);
        botaoConfirma.setFont(new Font("SansSerif", Font.BOLD, 11));
        botaoConfirma.setFocusPainted(false);
        botaoConfirma.addActionListener(evento -> controlador.processarConfirma());

        painelAcoes.add(botaoBranco);
        painelAcoes.add(botaoCorrige);
        painelAcoes.add(botaoConfirma);
        return painelAcoes;
    }

    // --- Metodos de acesso ---

    public PainelVisor obterPainelVisor() {
        return painelVisor;
    }
}

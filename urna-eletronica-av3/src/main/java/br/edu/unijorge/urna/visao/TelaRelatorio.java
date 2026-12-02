/*
 * Projeto: Urna Eletronica Simulada - AV3 POO
 * Descricao: Janela que exibe a zeresima e o boletim final da eleicao.
 */
package br.edu.unijorge.urna.visao;

import br.edu.unijorge.urna.modelo.Cargo;
import br.edu.unijorge.urna.modelo.ItemRelatorio;
import br.edu.unijorge.urna.modelo.RelatorioEleicao;
import java.awt.BorderLayout;
import java.awt.Font;
import java.util.List;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

/**
 * Apresenta em uma nova janela o relatorio de apuracao separado por cargo
 * no formato especificado pelos requisitos do projeto.
 */
public class TelaRelatorio extends JDialog {

    private JTextArea areaTextoRelatorio;
    private JButton botaoFechar;

    public TelaRelatorio(JFrame janelaPai, RelatorioEleicao relatorio) {
        super(janelaPai, relatorio.obterTitulo(), true);
        inicializarComponentes(relatorio);
    }

    // --- Metodos de construcao e preenchimento ---

    private void inicializarComponentes(RelatorioEleicao relatorio) {
        setSize(520, 480);
        setLocationRelativeTo(getParent());
        setLayout(new BorderLayout(10, 10));

        areaTextoRelatorio = new JTextArea();
        areaTextoRelatorio.setEditable(false);
        areaTextoRelatorio.setFont(new Font("Monospaced", Font.PLAIN, 14));
        areaTextoRelatorio.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        areaTextoRelatorio.setText(formatarConteudoRelatorio(relatorio));

        JScrollPane painelRolagem = new JScrollPane(areaTextoRelatorio);
        add(painelRolagem, BorderLayout.CENTER);

        botaoFechar = new JButton("Fechar Relatorio");
        botaoFechar.addActionListener(evento -> dispose());
        add(botaoFechar, BorderLayout.SOUTH);
    }

    private String formatarConteudoRelatorio(RelatorioEleicao relatorio) {
        StringBuilder construtorTexto = new StringBuilder();
        construtorTexto.append("==============================================\n");
        construtorTexto.append("  ").append(relatorio.obterTitulo().toUpperCase()).append("\n");
        construtorTexto.append("==============================================\n\n");

        for (Map.Entry<Cargo, List<ItemRelatorio>> entrada : relatorio.obterItensPorCargo().entrySet()) {
            construtorTexto.append("--- CARGO: ")
                    .append(entrada.getKey().obterDescricao().toUpperCase())
                    .append(" ---\n");

            for (ItemRelatorio item : entrada.getValue()) {
                construtorTexto.append(item.formatarLinha()).append("\n");
            }
            construtorTexto.append("\n");
        }
        return construtorTexto.toString();
    }
}

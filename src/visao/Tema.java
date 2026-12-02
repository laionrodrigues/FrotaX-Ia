package visao;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.geom.RoundRectangle2D;
import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.ButtonModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ScrollPaneConstants;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.plaf.ColorUIResource;
import javax.swing.plaf.ComponentUI;
import javax.swing.plaf.FontUIResource;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumn;
import java.util.Map;
import org.netbeans.lib.awtextra.AbsoluteConstraints;

/**
 * Identidade visual do FrotaX, num só lugar.
 *
 * A marca é monocromática (pantera preta do logo + ilustração dos veículos em tons
 * de cinza sobre fundo branco), por isso a paleta é grafite e cinzas neutros; as
 * únicas cores "vivas" servem para indicar status (disponível, alugado, em aluguel).
 *
 * Cada tela chama {@link #aplicar(JFrame, String)} no fim do construtor. O estilo é
 * aplicado de fora para dentro (sobre os componentes já criados), sem mexer no
 * código gerado pelo editor visual do NetBeans.
 */
public final class Tema {

    // ---------- paleta ----------
    public static final Color GRAFITE = new Color(0x1B1D21);
    public static final Color GRAFITE_CLARO = new Color(0x3A3F47);
    public static final Color TEXTO_SECUNDARIO = new Color(0x6B7280);
    public static final Color SUPERFICIE = new Color(0xF4F5F7);
    public static final Color BORDA = new Color(0xD5D9DF);
    public static final Color LINHA_TABELA = new Color(0xE8EAEE);
    public static final Color SELECAO = new Color(0xE4E7EC);
    public static final Color VERDE = new Color(0x1E8E5A);
    public static final Color VERDE_FUNDO = new Color(0xE3F4EB);
    public static final Color VERMELHO = new Color(0xC0392B);
    public static final Color VERMELHO_FUNDO = new Color(0xFBE9E7);
    public static final Color AMBAR = new Color(0x9A6700);
    public static final Color AMBAR_FUNDO = new Color(0xFFF1CC);

    private static final String FAMILIA = "Segoe UI";
    private static final String ESTILO = "tema.estilo";
    private static final String SECUNDARIO = "secundario";
    private static final String PERIGO = "perigo";
    private static final String CAMPO_ESTILIZADO = "tema.campo";

    private static boolean instalado;

    private Tema() {
    }

    public static Font fonte(int estilo, float tamanho) {
        return new Font(FAMILIA, estilo, 13).deriveFont(estilo, tamanho);
    }

    // ---------- instalação global (botões, fontes e diálogos) ----------

    /** Define os padrões do Swing (fontes, cores e botão). Pode ser chamado várias vezes. */
    public static synchronized void instalar() {
        if (instalado) {
            return;
        }
        instalado = true;

        // O botão do tema vale para todas as telas e também para os diálogos (JOptionPane).
        UIManager.put("ButtonUI", BotaoUI.class.getName());
        UIManager.put(BotaoUI.class.getName(), BotaoUI.class);

        FontUIResource normal = new FontUIResource(fonte(Font.PLAIN, 13));
        for (String chave : new String[]{"TextField.font", "PasswordField.font",
            "OptionPane.messageFont", "ToolTip.font", "Table.font"}) {
            UIManager.put(chave, normal);
        }
        // Os rótulos dos formulários têm largura fixa no código gerado; 12 pt evita que sejam cortados.
        UIManager.put("Label.font", new FontUIResource(fonte(Font.PLAIN, 12)));
        UIManager.put("Button.font", new FontUIResource(fonte(Font.BOLD, 13)));
        UIManager.put("OptionPane.buttonFont", new FontUIResource(fonte(Font.BOLD, 13)));
        UIManager.put("TableHeader.font", new FontUIResource(fonte(Font.BOLD, 12)));

        ColorUIResource texto = new ColorUIResource(GRAFITE);
        ColorUIResource branco = new ColorUIResource(Color.WHITE);
        UIManager.put("Label.foreground", texto);
        UIManager.put("TextField.foreground", texto);
        UIManager.put("PasswordField.foreground", texto);
        UIManager.put("TextField.caretForeground", texto);
        UIManager.put("PasswordField.caretForeground", texto);
        UIManager.put("TextField.selectionBackground", new ColorUIResource(0xC9CFD8));
        UIManager.put("TextField.selectionForeground", texto);
        UIManager.put("PasswordField.selectionBackground", new ColorUIResource(0xC9CFD8));
        UIManager.put("PasswordField.selectionForeground", texto);
        UIManager.put("OptionPane.background", branco);
        UIManager.put("OptionPane.messageForeground", texto);
        UIManager.put("Panel.background", branco);
    }

    // ---------- aplicação em uma tela ----------

    /**
     * Aplica o tema à tela: estilo dos componentes, título da janela, logotipo e
     * rolagem/centralização (a janela pode ser redimensionada ou usada em telas menores).
     */
    public static void aplicar(JFrame tela, String titulo) {
        instalar();
        SwingUtilities.updateComponentTreeUI(tela);
        tela.setTitle("FrotaX · " + titulo);

        Container conteudo = tela.getContentPane();
        estilizar(conteudo);
        if (conteudo.getPreferredSize().width >= 800) {
            adicionarLogo(conteudo);
        } else {
            acomodarFormulario(conteudo);
        }
        tornarAjustavel(tela);
    }

    private static void estilizar(Container pai) {
        for (Component c : pai.getComponents()) {
            if (c instanceof JButton botao) {
                estilizarBotao(botao);
            } else if (c instanceof JTextField campo) { // inclui JPasswordField
                estilizarCampo(campo);
            } else if (c instanceof JScrollPane rolagem) {
                estilizarRolagem(rolagem);
            } else if (c instanceof JLabel rotulo) {
                estilizarRotulo(rotulo);
            }
            if (c instanceof Container filho && !(c instanceof JScrollPane)) {
                estilizar(filho);
            }
        }
    }

    private static void estilizarBotao(JButton botao) {
        String texto = botao.getText() == null ? "" : botao.getText().trim().toLowerCase();
        if (texto.equals("remover")) {
            botao.putClientProperty(ESTILO, PERIGO);
        } else if (texto.equals("voltar") || texto.equals("desalugar") || texto.startsWith("calcular")) {
            botao.putClientProperty(ESTILO, SECUNDARIO);
        }
        botao.repaint();
    }

    private static void estilizarCampo(JTextField campo) {
        if (campo.getClientProperty(CAMPO_ESTILIZADO) != null) {
            return;
        }
        campo.putClientProperty(CAMPO_ESTILIZADO, Boolean.TRUE);
        campo.setBorder(new BordaCampo());
        campo.setBackground(campo.isEditable() ? Color.WHITE : SUPERFICIE);
        campo.setForeground(GRAFITE);
        campo.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                campo.repaint();
            }

            @Override
            public void focusLost(FocusEvent e) {
                campo.repaint();
            }
        });
    }

    private static void estilizarRotulo(JLabel rotulo) {
        // O fundo das telas é um JLabel com imagem; o texto "jLabel1" é só um resto do editor visual.
        if (rotulo.getIcon() != null && "jLabel1".equals(rotulo.getText())) {
            rotulo.setText(null);
        }
    }

    private static void estilizarRolagem(JScrollPane rolagem) {
        Component visao = rolagem.getViewport().getView();
        if (visao instanceof JTable tabela) {
            rolagem.setBorder(new LineBorder(BORDA));
            rolagem.getViewport().setBackground(Color.WHITE);
            estilizarTabela(tabela);
        } else if (visao == null) {
            // painel vazio deixado pelo editor visual
            rolagem.setBorder(null);
            rolagem.setOpaque(false);
            rolagem.getViewport().setOpaque(false);
        }
    }

    private static void estilizarTabela(JTable tabela) {
        tabela.setRowHeight(30);
        tabela.setShowGrid(false);
        tabela.setShowHorizontalLines(true);
        tabela.setGridColor(LINHA_TABELA);
        tabela.setIntercellSpacing(new Dimension(0, 1));
        tabela.setBackground(Color.WHITE);
        tabela.setForeground(GRAFITE);
        tabela.setFont(fonte(Font.PLAIN, 12));
        tabela.setSelectionBackground(SELECAO);
        tabela.setSelectionForeground(GRAFITE);
        tabela.setFillsViewportHeight(true);

        JTableHeader cabecalho = tabela.getTableHeader();
        cabecalho.setReorderingAllowed(false);
        cabecalho.setPreferredSize(new Dimension(cabecalho.getPreferredSize().width, 34));
        cabecalho.setDefaultRenderer(new CabecalhoRenderer());

        tabela.setDefaultRenderer(Object.class, new LinhaRenderer());
        tabela.setDefaultRenderer(Integer.class, new LinhaRenderer());

        for (int i = 0; i < tabela.getColumnCount(); i++) {
            TableColumn coluna = tabela.getColumnModel().getColumn(i);
            String nome = String.valueOf(coluna.getHeaderValue());
            if (tabela.getColumnClass(i) == Boolean.class) {
                coluna.setCellRenderer(seloPara(nome));
            }
            Integer largura = LARGURAS_FIXAS.get(nome);
            if (largura != null) {
                fixarLargura(coluna, largura);
            }
        }
    }

    /** Colunas de dados curtos têm largura fixa; nome, marca e modelo dividem o espaço que sobra. */
    private static final Map<String, Integer> LARGURAS_FIXAS = Map.of(
            "ID", 40, "Tipo", 74, "Placa", 72, "Ano Fabr.", 68, "Preço Base", 82,
            "CPF", 92, "CNH", 92, "ID Veiculo", 72, "Disponível", 92, "Ativo", 86);

    private static void fixarLargura(TableColumn coluna, int largura) {
        // A ordem importa: o JTable limita o mínimo pelo máximo atual e vice-versa.
        coluna.setMinWidth(0);
        coluna.setMaxWidth(Integer.MAX_VALUE);
        coluna.setMinWidth(largura);
        coluna.setMaxWidth(largura);
        coluna.setPreferredWidth(largura);
    }

    /** O significado do status depende da coluna: veículo disponível ou cliente com aluguel ativo. */
    private static SeloRenderer seloPara(String nomeDaColuna) {
        if (nomeDaColuna.equalsIgnoreCase("Disponível")) {
            return new SeloRenderer("Disponível", VERDE, VERDE_FUNDO, "Alugado", VERMELHO, VERMELHO_FUNDO);
        }
        if (nomeDaColuna.equalsIgnoreCase("Ativo")) {
            return new SeloRenderer("Em aluguel", AMBAR, AMBAR_FUNDO, "Livre", TEXTO_SECUNDARIO, SUPERFICIE);
        }
        return new SeloRenderer("Sim", VERDE, VERDE_FUNDO, "Não", TEXTO_SECUNDARIO, SUPERFICIE);
    }

    private static void adicionarLogo(Container conteudo) {
        java.net.URL imagem = Tema.class.getResource("/imagens/Logo.png");
        if (imagem == null) {
            return;
        }
        JLabel logo = new JLabel(new ImageIcon(imagem));
        int largura = conteudo.getPreferredSize().width;
        conteudo.add(logo, new AbsoluteConstraints(largura - 80 - 28, 14, 80, 35), 0);
    }

    /** Os campos ficam um pouco mais altos que no estilo padrão; o painel cresce junto para nada ser cortado. */
    private static void acomodarFormulario(Container conteudo) {
        Dimension original = conteudo.getPreferredSize();
        for (Component c : conteudo.getComponents()) {
            if (c instanceof JPanel painel) {
                Dimension natural = painel.getPreferredSize();
                conteudo.add(painel, new AbsoluteConstraints(0, 0,
                        Math.max(original.width, natural.width), Math.max(original.height, natural.height)), 0);
            }
        }
    }

    /**
     * As telas usam posicionamento absoluto (1024x700). Para funcionarem em resoluções
     * menores e maiores, o conteúdo fica centralizado dentro de uma área com rolagem e a
     * janela passa a poder ser redimensionada.
     */
    private static void tornarAjustavel(JFrame tela) {
        Container conteudo = tela.getContentPane();
        JPanel centro = new JPanel(new GridBagLayout());
        centro.setBackground(Color.WHITE);
        centro.add(conteudo);

        JScrollPane rolagem = new JScrollPane(centro,
                ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED,
                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        rolagem.setBorder(null);
        rolagem.getVerticalScrollBar().setUnitIncrement(16);
        rolagem.getHorizontalScrollBar().setUnitIncrement(16);
        rolagem.getViewport().setBackground(Color.WHITE);

        tela.setContentPane(rolagem);
        tela.setPreferredSize(null);
        tela.setMinimumSize(null);
        tela.setMaximumSize(null);
        tela.setResizable(true);
        tela.pack();

        Dimension natural = tela.getSize();
        tela.setMinimumSize(new Dimension(Math.min(natural.width, 420), Math.min(natural.height, 320)));
        Rectangle util = GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds();
        tela.setSize(Math.min(natural.width, util.width), Math.min(natural.height, util.height));
        tela.setLocationRelativeTo(null);
    }

    // ---------- componentes reutilizáveis ----------

    /** Cartão de indicador: valor grande e legenda, com borda arredondada. */
    public static JPanel criarCartao(String titulo, String valor, Color corDoValor) {
        JPanel cartao = new JPanel(new GridLayout(2, 1)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                RoundRectangle2D forma = new RoundRectangle2D.Float(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);
                g2.setColor(Color.WHITE);
                g2.fill(forma);
                g2.setColor(BORDA);
                g2.draw(forma);
                g2.dispose();
            }
        };
        cartao.setOpaque(false);
        cartao.setBorder(new EmptyBorder(10, 16, 10, 16));

        JLabel rotuloValor = new JLabel(valor);
        rotuloValor.setFont(fonte(Font.BOLD, 28));
        rotuloValor.setForeground(corDoValor);
        rotuloValor.setVerticalAlignment(SwingConstants.BOTTOM);

        JLabel rotuloTitulo = new JLabel(titulo);
        rotuloTitulo.setFont(fonte(Font.PLAIN, 12));
        rotuloTitulo.setForeground(TEXTO_SECUNDARIO);
        rotuloTitulo.setVerticalAlignment(SwingConstants.TOP);

        cartao.add(rotuloValor);
        cartao.add(rotuloTitulo);
        return cartao;
    }

    // ---------- botão ----------

    /** Botão arredondado: grafite (principal), contornado (secundário) ou vermelho (remover). */
    public static class BotaoUI extends BasicButtonUI {
        public static ComponentUI createUI(JComponent c) {
            return new BotaoUI();
        }

        @Override
        public void installUI(JComponent c) {
            super.installUI(c);
            AbstractButton botao = (AbstractButton) c;
            botao.setOpaque(false);
            botao.setFocusPainted(false);
            botao.setRolloverEnabled(true);
            botao.setBorder(new EmptyBorder(8, 14, 8, 14));
            botao.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        }

        @Override
        public Dimension getPreferredSize(JComponent c) {
            Dimension d = super.getPreferredSize(c);
            return new Dimension(d.width, Math.max(d.height, 34));
        }

        @Override
        public void paint(Graphics g, JComponent c) {
            AbstractButton botao = (AbstractButton) c;
            ButtonModel modelo = botao.getModel();
            Object estilo = botao.getClientProperty(ESTILO);
            boolean secundario = SECUNDARIO.equals(estilo);
            boolean perigo = PERIGO.equals(estilo);
            boolean sobre = modelo.isRollover() || modelo.isPressed();

            Color fundo;
            Color borda;
            Color texto;
            if (!botao.isEnabled()) {
                fundo = SUPERFICIE;
                borda = BORDA;
                texto = TEXTO_SECUNDARIO;
            } else if (perigo) {
                fundo = sobre ? VERMELHO_FUNDO : Color.WHITE;
                borda = VERMELHO;
                texto = VERMELHO;
            } else if (secundario) {
                fundo = sobre ? SUPERFICIE : Color.WHITE;
                borda = sobre ? GRAFITE_CLARO : BORDA;
                texto = GRAFITE;
            } else {
                fundo = modelo.isPressed() ? Color.BLACK : (sobre ? GRAFITE_CLARO : GRAFITE);
                borda = fundo;
                texto = Color.WHITE;
            }

            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            int largura = c.getWidth();
            int altura = c.getHeight();

            RoundRectangle2D forma = new RoundRectangle2D.Float(0.5f, 0.5f, largura - 1, altura - 1, 10, 10);
            g2.setColor(fundo);
            g2.fill(forma);
            g2.setColor(borda);
            g2.draw(forma);

            if (botao.isEnabled() && botao.hasFocus()) {
                g2.setStroke(new BasicStroke(1f));
                g2.setColor(secundario || perigo ? GRAFITE : new Color(255, 255, 255, 190));
                g2.draw(new RoundRectangle2D.Float(3.5f, 3.5f, largura - 7, altura - 7, 6, 6));
            }

            String rotulo = botao.getText() == null ? "" : botao.getText();
            g2.setFont(botao.getFont());
            FontMetrics medidas = g2.getFontMetrics();
            int x = (largura - medidas.stringWidth(rotulo)) / 2;
            int y = (altura - medidas.getHeight()) / 2 + medidas.getAscent();
            g2.setColor(texto);
            g2.drawString(rotulo, x, y);
            g2.dispose();
        }
    }

    // ---------- campo de texto ----------

    /** Borda arredondada que escurece quando o campo está em foco. */
    private static final class BordaCampo implements Border {
        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int largura, int altura) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            boolean foco = c.hasFocus();
            g2.setColor(foco ? GRAFITE : BORDA);
            g2.setStroke(new BasicStroke(foco ? 2f : 1f));
            float meio = foco ? 1f : 0.5f;
            g2.draw(new RoundRectangle2D.Float(x + meio, y + meio, largura - 2 * meio - 0.5f, altura - 2 * meio - 0.5f, 8, 8));
            g2.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(7, 11, 7, 11);
        }

        @Override
        public boolean isBorderOpaque() {
            return false;
        }
    }

    // ---------- tabelas ----------

    private static boolean centralizada(JTable tabela, int coluna) {
        Class<?> tipo = tabela.getColumnClass(coluna);
        return tipo == Integer.class || tipo == Boolean.class;
    }

    private static final class CabecalhoRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable tabela, Object valor, boolean selecionada,
                boolean foco, int linha, int coluna) {
            super.getTableCellRendererComponent(tabela, valor, false, false, linha, coluna);
            setOpaque(true);
            setBackground(SUPERFICIE);
            setForeground(GRAFITE);
            setFont(fonte(Font.BOLD, 11));
            setHorizontalAlignment(centralizada(tabela, coluna) ? CENTER : LEFT);
            setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 0, 1, 0, BORDA), new EmptyBorder(0, 6, 0, 6)));
            return this;
        }
    }

    private static final class LinhaRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable tabela, Object valor, boolean selecionada,
                boolean foco, int linha, int coluna) {
            super.getTableCellRendererComponent(tabela, valor, selecionada, false, linha, coluna);
            setFont(tabela.getFont());
            setForeground(GRAFITE);
            setBackground(selecionada ? SELECAO : (linha % 2 == 0 ? Color.WHITE : new Color(0xFAFBFC)));
            setHorizontalAlignment(centralizada(tabela, coluna) ? CENTER : LEFT);
            setBorder(new EmptyBorder(0, 6, 0, 6));
            return this;
        }
    }

    /** Mostra um valor booleano como um selo colorido (status), em vez de uma caixa de seleção. */
    private static final class SeloRenderer extends DefaultTableCellRenderer {
        private final String textoSim;
        private final Color corSim;
        private final Color fundoSim;
        private final String textoNao;
        private final Color corNao;
        private final Color fundoNao;
        private Color fundoDoSelo = Color.WHITE;
        private Color fundoDaLinha = Color.WHITE;

        SeloRenderer(String textoSim, Color corSim, Color fundoSim, String textoNao, Color corNao, Color fundoNao) {
            this.textoSim = textoSim;
            this.corSim = corSim;
            this.fundoSim = fundoSim;
            this.textoNao = textoNao;
            this.corNao = corNao;
            this.fundoNao = fundoNao;
        }

        @Override
        public Component getTableCellRendererComponent(JTable tabela, Object valor, boolean selecionada,
                boolean foco, int linha, int coluna) {
            boolean sim = Boolean.TRUE.equals(valor);
            super.getTableCellRendererComponent(tabela, sim ? textoSim : textoNao, selecionada, false, linha, coluna);
            setOpaque(false);
            setFont(fonte(Font.BOLD, 11));
            setForeground(sim ? corSim : corNao);
            setHorizontalAlignment(CENTER);
            setBorder(new EmptyBorder(0, 4, 0, 4));
            fundoDoSelo = sim ? fundoSim : fundoNao;
            fundoDaLinha = selecionada ? SELECAO : (linha % 2 == 0 ? Color.WHITE : new Color(0xFAFBFC));
            return this;
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(fundoDaLinha);
            g2.fillRect(0, 0, getWidth(), getHeight());
            int margem = 6;
            g2.setColor(fundoDoSelo);
            g2.fill(new RoundRectangle2D.Float(margem, 5, getWidth() - 2 * margem, getHeight() - 10, 12, 12));
            g2.dispose();
            super.paintComponent(g);
        }
    }
}

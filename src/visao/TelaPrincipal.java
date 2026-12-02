package visao;

import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import modelo.Locacao;
import modelo.Veiculo;
import service.Financeiro;
import service.GerenciadorCliente;
import service.GerenciadorVeiculo;

public class TelaPrincipal extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TelaPrincipal.class.getName());
    
    private final GerenciadorVeiculo gerenciadorVeiculo;
    private final GerenciadorCliente gerenciadorCliente;
    private final Financeiro financeiro;
    
    public TelaPrincipal(GerenciadorVeiculo gerenciadorVeiculo, GerenciadorCliente gerenciadorCliente, Financeiro financeiro) {
        initComponents();
        this.gerenciadorCliente = gerenciadorCliente;
        this.gerenciadorVeiculo = gerenciadorVeiculo;
        this.financeiro = financeiro;
        setTitle("FrotaX");
        setResizable(false);
        this.configTelas();
        adicionarIndicadores();
        Tema.aplicar(this, "Início");
    }
    
    /** Cartões de resumo, calculados com os dados reais do sistema. */
    private void adicionarIndicadores() {
        List<Veiculo> veiculos = gerenciadorVeiculo.listar();
        long disponiveis = veiculos.stream().filter(Veiculo::isDisponivel).count();
        long alugados = veiculos.size() - disponiveis;
        long locacoesAtivas = financeiro.listarLocacoes().stream().filter(Locacao::isAtiva).count();

        JPanel[] cartoes = {
            Tema.criarCartao("Veículos", String.valueOf(veiculos.size()), Tema.GRAFITE),
            Tema.criarCartao("Disponíveis", String.valueOf(disponiveis), Tema.VERDE),
            Tema.criarCartao("Alugados", String.valueOf(alugados), Tema.VERMELHO),
            Tema.criarCartao("Clientes", String.valueOf(gerenciadorCliente.listar().size()), Tema.GRAFITE),
            Tema.criarCartao("Locações ativas", String.valueOf(locacoesAtivas), Tema.AMBAR)
        };
        int largura = 140;
        int espaco = 14;
        int x = (1024 - (cartoes.length * largura + (cartoes.length - 1) * espaco)) / 2;
        for (JPanel cartao : cartoes) {
            getContentPane().add(cartao, new org.netbeans.lib.awtextra.AbsoluteConstraints(x, 36, largura, 84), 0);
            x += largura + espaco;
        }
    }

    private void configTelas() {
        setIconImage(new javax.swing.ImageIcon(getClass().getResource("/imagens/Logo.png")).getImage());
        setResizable(false);
        setLocationRelativeTo(this);
    }

   @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenuItem1 = new javax.swing.JMenuItem();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jButton_GerenciarCliente = new javax.swing.JButton();
        jButton_GerenciarVeiculo = new javax.swing.JButton();
        jButton_Financeiro = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        jMenuItem1.setText("jMenuItem1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(1024, 700));
        setMinimumSize(new java.awt.Dimension(1024, 700));
        setPreferredSize(new java.awt.Dimension(1024, 700));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setMaximumSize(new java.awt.Dimension(1024, 700));
        jPanel1.setMinimumSize(new java.awt.Dimension(1024, 700));
        jPanel1.setOpaque(false);
        jPanel1.setPreferredSize(new java.awt.Dimension(1024, 700));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        jLabel2.setText("FrotaX");

        jButton_GerenciarCliente.setText("Gerenciar Clientes");
        jButton_GerenciarCliente.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton_GerenciarCliente.addActionListener(this::jButton_GerenciarClienteActionPerformed);

        jButton_GerenciarVeiculo.setText("Gerenciar Veículos");
        jButton_GerenciarVeiculo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton_GerenciarVeiculo.addActionListener(this::jButton_GerenciarVeiculoActionPerformed);

        jButton_Financeiro.setText("Financeiro");
        jButton_Financeiro.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton_Financeiro.addActionListener(this::jButton_FinanceiroActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(448, 448, 448)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton_GerenciarVeiculo)
                    .addComponent(jButton_GerenciarCliente))
                .addGap(455, 455, 455))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(467, 467, 467)
                        .addComponent(jButton_Financeiro))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(434, 434, 434)
                        .addComponent(jLabel2)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(172, 172, 172)
                .addComponent(jLabel2)
                .addGap(50, 50, 50)
                .addComponent(jButton_GerenciarCliente)
                .addGap(18, 18, 18)
                .addComponent(jButton_GerenciarVeiculo)
                .addGap(18, 18, 18)
                .addComponent(jButton_Financeiro)
                .addContainerGap(309, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1030, 690));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/TelaLoguin.png"))); // NOI18N
        jLabel1.setText("jLabel1");
        jLabel1.setMaximumSize(new java.awt.Dimension(1024, 700));
        jLabel1.setMinimumSize(new java.awt.Dimension(1024, 700));
        jLabel1.setPreferredSize(new java.awt.Dimension(1024, 700));
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));
        jLabel1.getAccessibleContext().setAccessibleName("");

        getAccessibleContext().setAccessibleName("teste");

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton_GerenciarVeiculoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_GerenciarVeiculoActionPerformed
        TelaCarro telaCarro = new TelaCarro(gerenciadorVeiculo, gerenciadorCliente, financeiro);
        telaCarro.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton_GerenciarVeiculoActionPerformed

    private void jButton_GerenciarClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_GerenciarClienteActionPerformed
        TelaCliente telaCliente = new TelaCliente(gerenciadorCliente, gerenciadorVeiculo, financeiro);
        telaCliente.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton_GerenciarClienteActionPerformed

    private void jButton_FinanceiroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_FinanceiroActionPerformed
        TelaFinanceiro telaFinanceiro = new TelaFinanceiro(gerenciadorVeiculo, gerenciadorCliente, financeiro);
        telaFinanceiro.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton_FinanceiroActionPerformed

    /**
     * @param args the command line arguments
     */

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton_Financeiro;
    private javax.swing.JButton jButton_GerenciarCliente;
    private javax.swing.JButton jButton_GerenciarVeiculo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}

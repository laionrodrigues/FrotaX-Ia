package visao;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.Cliente;
import modelo.Locacao;
import modelo.Veiculo;
import service.Financeiro;
import service.GerenciadorCliente;
import service.GerenciadorVeiculo;
import util.VerificarString;

public class TelaFinanceiro extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TelaFinanceiro.class.getName());
    
    private final GerenciadorVeiculo gerenciadorVeiculo;
    private final GerenciadorCliente gerenciadorCliente;
    private final Financeiro financeiro;

    public TelaFinanceiro(GerenciadorVeiculo gerenciadorVeiculo, GerenciadorCliente gerenciadorCliente, Financeiro financeiro) {
        initComponents();
        this.configTelas();
        this.gerenciadorVeiculo = gerenciadorVeiculo;
        this.gerenciadorCliente = gerenciadorCliente;
        this.financeiro = financeiro;
        carregarTabelas();
        pack();
        Tema.aplicar(this, "Financeiro");
    }

    private void configTelas() {
        setTitle("FrotaX");
        setIconImage(new javax.swing.ImageIcon(getClass().getResource("/imagens/Logo.png")).getImage());
        setResizable(false);
        setLocationRelativeTo(this);
    }
    
   @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable_TabelaCarros = new javax.swing.JTable();
        jButton_Voltar = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTable_TabelaCliente = new javax.swing.JTable();
        jButton_Alugar = new javax.swing.JButton();
        jButton_Desalugar = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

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

        jTable_TabelaCarros.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Tipo", "Placa", "Marca", "Modelo", "Ano Fabr.", "Preço Base", "Disponível"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Boolean.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable_TabelaCarros.setSelectionBackground(new java.awt.Color(255, 255, 255));
        jTable_TabelaCarros.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane1.setViewportView(jTable_TabelaCarros);
        if (jTable_TabelaCarros.getColumnModel().getColumnCount() > 0) {
            jTable_TabelaCarros.getColumnModel().getColumn(0).setMinWidth(55);
            jTable_TabelaCarros.getColumnModel().getColumn(0).setPreferredWidth(40);
            jTable_TabelaCarros.getColumnModel().getColumn(0).setMaxWidth(70);
            jTable_TabelaCarros.getColumnModel().getColumn(7).setMinWidth(50);
            jTable_TabelaCarros.getColumnModel().getColumn(7).setPreferredWidth(30);
            jTable_TabelaCarros.getColumnModel().getColumn(7).setMaxWidth(60);
        }

        jButton_Voltar.setText("Voltar");
        jButton_Voltar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton_Voltar.addActionListener(this::jButton_VoltarActionPerformed);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel2.setText("FrotaX");

        jTable_TabelaCliente.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID", "CPF", "Nome", "CNH", "ID Veiculo", "Ativo"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Boolean.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable_TabelaCliente.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane3.setViewportView(jTable_TabelaCliente);
        if (jTable_TabelaCliente.getColumnModel().getColumnCount() > 0) {
            jTable_TabelaCliente.getColumnModel().getColumn(0).setMinWidth(55);
            jTable_TabelaCliente.getColumnModel().getColumn(0).setPreferredWidth(40);
            jTable_TabelaCliente.getColumnModel().getColumn(0).setMaxWidth(70);
            jTable_TabelaCliente.getColumnModel().getColumn(4).setMinWidth(55);
            jTable_TabelaCliente.getColumnModel().getColumn(4).setPreferredWidth(40);
            jTable_TabelaCliente.getColumnModel().getColumn(4).setMaxWidth(70);
            jTable_TabelaCliente.getColumnModel().getColumn(5).setMinWidth(55);
            jTable_TabelaCliente.getColumnModel().getColumn(5).setPreferredWidth(40);
            jTable_TabelaCliente.getColumnModel().getColumn(5).setMaxWidth(70);
        }

        jButton_Alugar.setText("Alugar");
        jButton_Alugar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton_Alugar.addActionListener(this::jButton_AlugarActionPerformed);

        jButton_Desalugar.setText("Desalugar");
        jButton_Desalugar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton_Desalugar.addActionListener(this::jButton_DesalugarActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jButton_Voltar))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 574, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 436, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(15, 15, 15)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jButton_Alugar)
                        .addGap(64, 64, 64)
                        .addComponent(jButton_Desalugar)
                        .addGap(398, 398, 398))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(431, 431, 431))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButton_Voltar)
                .addGap(9, 9, 9)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(42, 42, 42)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton_Alugar)
                    .addComponent(jButton_Desalugar))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 16, Short.MAX_VALUE)
                        .addGap(517, 517, 517))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jScrollPane3)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 511, Short.MAX_VALUE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1024, 700));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/TelaCoringa.png"))); // NOI18N
        jLabel1.setText("jLabel1");
        jLabel1.setMaximumSize(new java.awt.Dimension(1024, 700));
        jLabel1.setMinimumSize(new java.awt.Dimension(1024, 700));
        jLabel1.setPreferredSize(new java.awt.Dimension(1024, 700));
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 690));
        jLabel1.getAccessibleContext().setAccessibleName("");

        getAccessibleContext().setAccessibleName("teste");

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton_VoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_VoltarActionPerformed
        TelaPrincipal telaPrincipal = new TelaPrincipal(gerenciadorVeiculo, gerenciadorCliente, financeiro);
        telaPrincipal.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton_VoltarActionPerformed

    private void jButton_AlugarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_AlugarActionPerformed
        TelaAlugar telaAlugar = new TelaAlugar(financeiro, this);
        telaAlugar.setVisible(true);
    }//GEN-LAST:event_jButton_AlugarActionPerformed

    private void jButton_DesalugarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_DesalugarActionPerformed
        int linha = jTable_TabelaCliente.getSelectedRow();
        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um cliente na tabela para desalugar.", "Atenção", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int idCliente = (Integer) jTable_TabelaCliente.getValueAt(linha, 0);
        Cliente clienteSelecionado = gerenciadorCliente.buscarPorId(idCliente);
        modelo.Locacao locacaoAtiva = financeiro.buscarLocacaoAtivaPorCliente(clienteSelecionado);

        if (locacaoAtiva == null || !locacaoAtiva.isAtiva()) {
            JOptionPane.showMessageDialog(this, "Este cliente não possui aluguel ativo no momento.", "Atenção", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Locacao encerrada = financeiro.desalugarPorCliente(clienteSelecionado.getId(), clienteSelecionado.getCpf());
            carregarTabelas();
            String mensagem = "Aluguel encerrado com sucesso!";
            if (encerrada.getMulta().signum() > 0) {
                mensagem += "\nDevolução com atraso. Multa: " + VerificarString.formatarMoedaReal(encerrada.getMulta())
                        + "\nTotal a pagar: " + VerificarString.formatarMoedaReal(encerrada.getValorFinal());
            }
            JOptionPane.showMessageDialog(this, mensagem);
        } catch (IllegalArgumentException | IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Atenção", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_jButton_DesalugarActionPerformed

    protected void carregarTabelas() {
        this.carregarTabelaCarro();
        this.carregarTabelaCliente();
    }
    
    protected void carregarTabelaCarro() {
        DefaultTableModel modelo = (DefaultTableModel) jTable_TabelaCarros.getModel();
        modelo.setRowCount(0);

        for (Veiculo veiculo : gerenciadorVeiculo.listar()) {
            modelo.addRow(new Object[]{
                    veiculo.getId(),
                    veiculo.getTipo(),
                    veiculo.getPlaca(),
                    veiculo.getMarca(),
                    veiculo.getModelo(),
                    String.valueOf(veiculo.getAnoFabricacao()),
                    VerificarString.formatarMoedaReal(veiculo.getPrecoBase()),
                    veiculo.isDisponivel()
            });
        } 
    }
    
    protected void carregarTabelaCliente() {
        DefaultTableModel modelo = (DefaultTableModel) jTable_TabelaCliente.getModel();
        modelo.setRowCount(0);

        for (Cliente cliente : gerenciadorCliente.listar()) {
            Locacao locacaoAtiva = financeiro.buscarLocacaoAtivaPorCliente(cliente);
            Object idVeiculo = (locacaoAtiva != null) ? locacaoAtiva.getVeiculo().getId() : "-";
            boolean estaAtivo = (locacaoAtiva != null) && locacaoAtiva.isAtiva();
            modelo.addRow(new Object[]{
                cliente.getId(),
                cliente.getCpf(),
                cliente.getNome(),
                cliente.getCnh(),
                idVeiculo,
                estaAtivo
            });
        }
    }
    
    /**
     * @param args the command line arguments
     */

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton_Alugar;
    private javax.swing.JButton jButton_Desalugar;
    private javax.swing.JButton jButton_Voltar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable jTable_TabelaCarros;
    private javax.swing.JTable jTable_TabelaCliente;
    // End of variables declaration//GEN-END:variables
}

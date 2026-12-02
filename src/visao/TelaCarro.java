package visao;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.Veiculo;
import service.Financeiro;
import service.GerenciadorCliente;
import service.GerenciadorVeiculo;
import util.VerificarString;

public class TelaCarro extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TelaCarro.class.getName());
    
    private GerenciadorVeiculo gerenciadorVeiculo;
    private GerenciadorCliente gerenciadorCliente;
    private Financeiro financeiro;

    public TelaCarro(GerenciadorVeiculo gerenciadorVeiculo, GerenciadorCliente gerenciadorCliente, Financeiro financeiro) {
        initComponents();
        this.configTelas();
        this.gerenciadorVeiculo = gerenciadorVeiculo;
        this.gerenciadorCliente = gerenciadorCliente;
        this.financeiro = financeiro;
        carregarTabela();
        pack();
        Tema.aplicar(this, "Veículos");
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
        jButton_RemoverCarro = new javax.swing.JButton();
        jButton_CadastrarCarro = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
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
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Tipo", "Placa", "Marca", "Modelo", "Ano Fabr."
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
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
        jTable_TabelaCarros.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane1.setViewportView(jTable_TabelaCarros);
        if (jTable_TabelaCarros.getColumnModel().getColumnCount() > 0) {
            jTable_TabelaCarros.getColumnModel().getColumn(0).setMinWidth(55);
            jTable_TabelaCarros.getColumnModel().getColumn(0).setPreferredWidth(40);
            jTable_TabelaCarros.getColumnModel().getColumn(0).setMaxWidth(70);
        }

        jButton_Voltar.setText("Voltar");
        jButton_Voltar.addActionListener(this::jButton_VoltarActionPerformed);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel2.setText("FrotaX");

        jButton_RemoverCarro.setText("Remover");
        jButton_RemoverCarro.addActionListener(this::jButton_RemoverCarroActionPerformed);

        jButton_CadastrarCarro.setText("Cadastrar");
        jButton_CadastrarCarro.addActionListener(this::jButton_CadastrarCarroActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButton_Voltar)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(jScrollPane1)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(393, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jButton_RemoverCarro)
                        .addGap(43, 43, 43)
                        .addComponent(jButton_CadastrarCarro)))
                .addGap(431, 431, 431))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButton_Voltar)
                .addGap(9, 9, 9)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 42, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton_RemoverCarro)
                    .addComponent(jButton_CadastrarCarro))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 511, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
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

    private void jButton_RemoverCarroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_RemoverCarroActionPerformed
        int linha = jTable_TabelaCarros.getSelectedRow();
        if (linha == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Selecione um veículo para remover.");
            return;
        }

        int idVeiculo = (Integer) jTable_TabelaCarros.getValueAt(linha, 0);
        Veiculo veiculoParaRemover = gerenciadorVeiculo.buscarPorId(idVeiculo);

        try {
            gerenciadorVeiculo.remover(veiculoParaRemover);
            carregarTabela();
            javax.swing.JOptionPane.showMessageDialog(this, "Veículo removido com sucesso.");
        } catch (IllegalArgumentException | IllegalStateException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, ex.getMessage(), "Atenção", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_jButton_RemoverCarroActionPerformed

    private void jButton_CadastrarCarroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_CadastrarCarroActionPerformed
        TelaCadastrarCarro telaCadastrarCarro = new TelaCadastrarCarro(gerenciadorVeiculo, this);
        telaCadastrarCarro.setVisible(true);
    }//GEN-LAST:event_jButton_CadastrarCarroActionPerformed

    
    protected void carregarTabela() {
        DefaultTableModel modelo = (DefaultTableModel) jTable_TabelaCarros.getModel();
        modelo.setRowCount(0);

        for (Veiculo veiculo : gerenciadorVeiculo.listar()) {
            modelo.addRow(new Object[]{
                veiculo.getId(),
                veiculo.getTipo(),
                veiculo.getPlaca(),
                veiculo.getMarca(),
                veiculo.getModelo(),
                String.valueOf(veiculo.getAnoFabricacao())
            });
        }
    }
    
    /**
     * @param args the command line arguments
     */

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton_CadastrarCarro;
    private javax.swing.JButton jButton_RemoverCarro;
    private javax.swing.JButton jButton_Voltar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable_TabelaCarros;
    // End of variables declaration//GEN-END:variables
}

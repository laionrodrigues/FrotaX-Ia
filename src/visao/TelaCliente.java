package visao;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.Cliente;
import service.Financeiro;
import service.GerenciadorCliente;
import service.GerenciadorVeiculo;

public class TelaCliente extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TelaCliente.class.getName());
    
    private GerenciadorCliente gerenciadorCliente;
    private GerenciadorVeiculo gerenciadorVeiculo;
    private Financeiro financeiro;

    public TelaCliente(GerenciadorCliente gerenciadorCliente, GerenciadorVeiculo gerenciadorVeiculo, Financeiro financeiro) {
        initComponents();
        this.configTelas();
        this.gerenciadorCliente = gerenciadorCliente;
        this.gerenciadorVeiculo = gerenciadorVeiculo;
        this.financeiro = financeiro;
        carregarTabela();
        pack();
        Tema.aplicar(this, "Clientes");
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
        jTable_TabelaCliente = new javax.swing.JTable();
        jButton_Voltar = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jButton_RemoverCliente = new javax.swing.JButton();
        jButton_CadastrarCliente = new javax.swing.JButton();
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

        jTable_TabelaCliente.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "Nome", "D.N.", "CPF", "CNH"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable_TabelaCliente.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane1.setViewportView(jTable_TabelaCliente);
        if (jTable_TabelaCliente.getColumnModel().getColumnCount() > 0) {
            jTable_TabelaCliente.getColumnModel().getColumn(0).setPreferredWidth(40);
        }

        jButton_Voltar.setText("Voltar");
        jButton_Voltar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton_Voltar.addActionListener(this::jButton_VoltarActionPerformed);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel2.setText("FrotaX");

        jButton_RemoverCliente.setText("Remover");
        jButton_RemoverCliente.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton_RemoverCliente.addActionListener(this::jButton_RemoverClienteActionPerformed);

        jButton_CadastrarCliente.setText("Cadastrar");
        jButton_CadastrarCliente.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton_CadastrarCliente.addActionListener(this::jButton_CadastrarClienteActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButton_Voltar)
                .addContainerGap(946, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jScrollPane1)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(398, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jButton_RemoverCliente)
                        .addGap(38, 38, 38)
                        .addComponent(jButton_CadastrarCliente)))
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
                    .addComponent(jButton_RemoverCliente)
                    .addComponent(jButton_CadastrarCliente))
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

    private void jButton_RemoverClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_RemoverClienteActionPerformed
        int linha = jTable_TabelaCliente.getSelectedRow();
        if (linha == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Selecione um cliente para remover.");
            return;
        }

        int idCliente = (Integer) jTable_TabelaCliente.getValueAt(linha, 0);
        Cliente clienteParaRemover = gerenciadorCliente.buscarPorId(idCliente);

        try {
            financeiro.removerCliente(clienteParaRemover);
            carregarTabela();
            javax.swing.JOptionPane.showMessageDialog(this, "Cliente removido com sucesso.");
        } catch (IllegalArgumentException | IllegalStateException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, ex.getMessage(), "Atenção", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_jButton_RemoverClienteActionPerformed

    private void jButton_CadastrarClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_CadastrarClienteActionPerformed
        TelaCadastrarCliente telaCadastrarCliente = new TelaCadastrarCliente(gerenciadorCliente, this);
        telaCadastrarCliente.setVisible(true);
    }//GEN-LAST:event_jButton_CadastrarClienteActionPerformed

    
    protected void carregarTabela() {
        DefaultTableModel modelo = (DefaultTableModel) jTable_TabelaCliente.getModel();
        modelo.setRowCount(0);

        for (Cliente veiculo : gerenciadorCliente.listar()) {
            modelo.addRow(new Object[]{
                veiculo.getId(),
                veiculo.getNome(),
                veiculo.getDataNascimentoFormatada(),
                veiculo.getCpf(),
                veiculo.getCnh()
            });
        }
    }
    
    /**
     * @param args the command line arguments
     */

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton_CadastrarCliente;
    private javax.swing.JButton jButton_RemoverCliente;
    private javax.swing.JButton jButton_Voltar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable_TabelaCliente;
    // End of variables declaration//GEN-END:variables
}

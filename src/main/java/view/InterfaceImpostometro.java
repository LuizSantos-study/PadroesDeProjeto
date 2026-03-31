package view;

public class InterfaceImpostometro extends javax.swing.JFrame {
    
    private double totalRecebido = 0;
    
    public InterfaceImpostometro() {
    initComponents();

    BTN_PAGAR_IMP1.addActionListener(e -> pagarImposto1());
    BTN_PAGAR_IMP2.addActionListener(e -> pagarImposto2());

    TXT_TOTAL_PAG.setEditable(false); // impede edição manual do total
}
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        TXT_NM_USUARIO1 = new javax.swing.JTextField();
        TXT_NM_USUARIO2 = new javax.swing.JTextField();
        LBL_NM_USUARIO1 = new javax.swing.JLabel();
        LBL_NM_USUARIO2 = new javax.swing.JLabel();
        LBL_IMPOSTO1 = new javax.swing.JLabel();
        LBL_IMPOSTO2 = new javax.swing.JLabel();
        TXT_PAGAR_IMP1 = new javax.swing.JTextField();
        TXT_PAGAR_IMP2 = new javax.swing.JTextField();
        BTN_PAGAR_IMP1 = new javax.swing.JButton();
        BTN_PAGAR_IMP2 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        LBL_LISTA_PAG = new javax.swing.JLabel();
        LBL_TOTAL_PAG = new javax.swing.JLabel();
        TXT_TOTAL_PAG = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        TXT_NM_USUARIO1.addActionListener(this::TXT_NM_USUARIO1ActionPerformed);

        LBL_NM_USUARIO1.setText("Nome Usuario 1: ");

        LBL_NM_USUARIO2.setText("Nome Usuario 2:");

        LBL_IMPOSTO1.setText("Imposto 1:");

        LBL_IMPOSTO2.setText("Imposto 2:");

        BTN_PAGAR_IMP1.setText("Pagar Imposto 1");

        BTN_PAGAR_IMP2.setText("Pagar Imposto 2");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Title 1", "Title 2"
            }
        ));
        jTable1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jScrollPane1.setViewportView(jTable1);

        LBL_LISTA_PAG.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LBL_LISTA_PAG.setText("-- Lista de Pagamentos --");

        LBL_TOTAL_PAG.setText("Total de Recebimentos:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jScrollPane1)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(LBL_NM_USUARIO1)
                                    .addComponent(LBL_NM_USUARIO2))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(TXT_NM_USUARIO1, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(TXT_NM_USUARIO2, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(29, 29, 29)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(LBL_IMPOSTO1)
                                    .addComponent(LBL_IMPOSTO2))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(TXT_PAGAR_IMP1)
                                    .addComponent(TXT_PAGAR_IMP2, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(46, 46, 46)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(BTN_PAGAR_IMP1)
                                    .addComponent(BTN_PAGAR_IMP2)))
                            .addComponent(LBL_LISTA_PAG, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(185, 185, 185)
                        .addComponent(LBL_TOTAL_PAG)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(TXT_TOTAL_PAG, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(25, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(TXT_NM_USUARIO1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(LBL_NM_USUARIO1)
                    .addComponent(LBL_IMPOSTO1)
                    .addComponent(TXT_PAGAR_IMP1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BTN_PAGAR_IMP1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(TXT_NM_USUARIO2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(LBL_NM_USUARIO2)
                    .addComponent(LBL_IMPOSTO2)
                    .addComponent(TXT_PAGAR_IMP2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BTN_PAGAR_IMP2))
                .addGap(30, 30, 30)
                .addComponent(LBL_LISTA_PAG)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 264, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LBL_TOTAL_PAG)
                    .addComponent(TXT_TOTAL_PAG, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void TXT_NM_USUARIO1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TXT_NM_USUARIO1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TXT_NM_USUARIO1ActionPerformed

    private void pagarImposto1() {
    try {
        String nome = TXT_NM_USUARIO1.getText();
        double valor = Double.parseDouble(TXT_PAGAR_IMP1.getText());

        javax.swing.table.DefaultTableModel model =
                (javax.swing.table.DefaultTableModel) jTable1.getModel();

        model.addRow(new Object[]{nome, valor});

        totalRecebido += valor;
        TXT_TOTAL_PAG.setText(String.valueOf(totalRecebido));

        // Limpar campos
        TXT_PAGAR_IMP1.setText("");

    } catch (NumberFormatException e) {
        javax.swing.JOptionPane.showMessageDialog(this,
                "Digite um valor válido para o imposto 1.");
    }
}
    private void pagarImposto2() {
    try {
        String nome = TXT_NM_USUARIO2.getText();
        double valor = Double.parseDouble(TXT_PAGAR_IMP2.getText());

        javax.swing.table.DefaultTableModel model =
                (javax.swing.table.DefaultTableModel) jTable1.getModel();

        model.addRow(new Object[]{nome, valor});

        totalRecebido += valor;
        TXT_TOTAL_PAG.setText(String.valueOf(totalRecebido));

        // Limpar campos
        TXT_PAGAR_IMP2.setText("");

    } catch (NumberFormatException e) {
        javax.swing.JOptionPane.showMessageDialog(this,
                "Digite um valor válido para o imposto 2.");
    }
}

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new InterfaceImpostometro().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BTN_PAGAR_IMP1;
    private javax.swing.JButton BTN_PAGAR_IMP2;
    private javax.swing.JLabel LBL_IMPOSTO1;
    private javax.swing.JLabel LBL_IMPOSTO2;
    private javax.swing.JLabel LBL_LISTA_PAG;
    private javax.swing.JLabel LBL_NM_USUARIO1;
    private javax.swing.JLabel LBL_NM_USUARIO2;
    private javax.swing.JLabel LBL_TOTAL_PAG;
    private javax.swing.JTextField TXT_NM_USUARIO1;
    private javax.swing.JTextField TXT_NM_USUARIO2;
    private javax.swing.JTextField TXT_PAGAR_IMP1;
    private javax.swing.JTextField TXT_PAGAR_IMP2;
    private javax.swing.JTextField TXT_TOTAL_PAG;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package kutuphane;
import javax.swing.JOptionPane;

/**
 *
 * @author CASPER
 */
public class RaporForm extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(RaporForm.class.getName());

    /**
     * Creates new form RaporForm
     */
   private OduncServisi servis;

public RaporForm(OduncServisi servis) {
    this.servis = servis;
    initComponents();
    setLocationRelativeTo(null);
    raporuGoster();
}

private void raporuGoster() {
    txtRapor.setText(servis.gunRaporuMetni());
    txtRapor.setCaretPosition(0);
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtRapor = new javax.swing.JTextArea();
        btnYenile = new javax.swing.JButton();
        btnKaydet = new javax.swing.JButton();
        btnGeri = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        jLabel1.setText("GÜNÜN RAPORU");

        txtRapor.setEditable(false);
        txtRapor.setColumns(20);
        txtRapor.setFont(new java.awt.Font("Monospaced", 1, 16)); // NOI18N
        txtRapor.setRows(5);
        jScrollPane1.setViewportView(txtRapor);

        btnYenile.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        btnYenile.setText("Yenile");
        btnYenile.addActionListener(this::btnYenileActionPerformed);

        btnKaydet.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        btnKaydet.setText("Dosyaya Kaydet");
        btnKaydet.addActionListener(this::btnKaydetActionPerformed);

        btnGeri.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        btnGeri.setText("Geri");
        btnGeri.addActionListener(this::btnGeriActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(111, 111, 111)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 361, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnYenile)
                                .addGap(29, 29, 29)
                                .addComponent(btnKaydet)
                                .addGap(28, 28, 28)
                                .addComponent(btnGeri)))))
                .addContainerGap(47, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(47, 47, 47)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 247, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnYenile, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnKaydet, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnGeri, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(57, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnYenileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnYenileActionPerformed
       raporuGoster();
    }//GEN-LAST:event_btnYenileActionPerformed

    private void btnKaydetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKaydetActionPerformed
      try {
    JOptionPane.showMessageDialog(this, "Rapor kaydedildi:\n" + servis.gunRaporuOlustur());
} catch (java.io.IOException ex) {
    JOptionPane.showMessageDialog(this, "Rapor yazılamadı: " + ex.getMessage());
}
    }//GEN-LAST:event_btnKaydetActionPerformed

    private void btnGeriActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGeriActionPerformed
       dispose();
    }//GEN-LAST:event_btnGeriActionPerformed

    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnGeri;
    private javax.swing.JButton btnKaydet;
    private javax.swing.JButton btnYenile;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea txtRapor;
    // End of variables declaration//GEN-END:variables
}

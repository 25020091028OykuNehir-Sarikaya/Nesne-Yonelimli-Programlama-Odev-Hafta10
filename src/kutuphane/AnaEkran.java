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
public class AnaEkran extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(AnaEkran.class.getName());

    /**
     * Creates new form AnaEkran
     */
   private OduncServisi servis = new OduncServisi();

public AnaEkran() {
    initComponents();
    setLocationRelativeTo(null);
    ornekVeriEkle();
}

private void ornekVeriEkle() {
    servis.kitapEkle(new Kitap("K001", "Suç ve Ceza", "Roman"));
    servis.kitapEkle(new Kitap("K002", "Java ile Programlama", "Bilgisayar"));
    servis.ogrenciEkle(new Ogrenci("1001", "Ali Yılmaz"));
    servis.ogrenciEkle(new Ogrenci("1002", "Ayşe Demir"));
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        btnKitapAra = new javax.swing.JButton();
        btnOdunc = new javax.swing.JButton();
        btnOgrenci = new javax.swing.JButton();
        btnRapor = new javax.swing.JButton();
        btnCikis = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("KÜTÜPHANE SİSTEMİ");
        jLabel1.setPreferredSize(new java.awt.Dimension(204, 27));

        btnKitapAra.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnKitapAra.setText("Kitap Ara");
        btnKitapAra.setPreferredSize(new java.awt.Dimension(110, 32));
        btnKitapAra.addActionListener(this::btnKitapAraActionPerformed);

        btnOdunc.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnOdunc.setText("Ödünç Ver / İade Al");
        btnOdunc.addActionListener(this::btnOduncActionPerformed);

        btnOgrenci.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnOgrenci.setText("Öğrenci Kitapları");
        btnOgrenci.addActionListener(this::btnOgrenciActionPerformed);

        btnRapor.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnRapor.setText("Günün Raporu");
        btnRapor.addActionListener(this::btnRaporActionPerformed);

        btnCikis.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnCikis.setText("Çıkış");
        btnCikis.addActionListener(this::btnCikisActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(90, 90, 90)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 214, Short.MAX_VALUE)
                    .addComponent(btnKitapAra, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnOdunc, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnOgrenci, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnRapor, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnCikis, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(96, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(48, 48, 48)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addComponent(btnKitapAra, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addComponent(btnOdunc, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addComponent(btnOgrenci, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addComponent(btnRapor, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addComponent(btnCikis, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(84, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnKitapAraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKitapAraActionPerformed
      new KitapAramaForm(servis).setVisible(true);
    }//GEN-LAST:event_btnKitapAraActionPerformed

    private void btnOduncActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOduncActionPerformed
        new OduncForm(servis).setVisible(true);
    }//GEN-LAST:event_btnOduncActionPerformed

    private void btnOgrenciActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOgrenciActionPerformed
       new OgrenciKitapForm(servis).setVisible(true);
    }//GEN-LAST:event_btnOgrenciActionPerformed

    private void btnRaporActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRaporActionPerformed
     new RaporForm(servis).setVisible(true);
    }//GEN-LAST:event_btnRaporActionPerformed

    private void btnCikisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCikisActionPerformed
        System.exit(0);
    }//GEN-LAST:event_btnCikisActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
         try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> new AnaEkran().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCikis;
    private javax.swing.JButton btnKitapAra;
    private javax.swing.JButton btnOdunc;
    private javax.swing.JButton btnOgrenci;
    private javax.swing.JButton btnRapor;
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables
}

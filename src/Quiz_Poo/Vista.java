package Quiz_Poo;

public class Vista extends javax.swing.JFrame {

    String[] preguntas = {"Como se llama la Mascota de Nintendo", "De que Color es Sonic", "En cual juego puedes Atrapar Criaturas con Pokebolas", "Que compañia creo la consola Play Station", "Cual es el nombre de el hermano de Mario", "A que Animal hace alucion Pikachu", "Que juego consiste en construir con bloques", "Quien secuestra siempre a la princesa Peach", "De que deporte se trata el juego FIFA", "Cual es la consolad de la marca Xbox"};
    String[][] opciones = {{"Link", "Donkey Kong", "Mario"}, {"Amarillo", "Verde", "Azul"}, {"Mario Bros", "Halo", "Pokemon"}, {"Xbox", "Kalley", "Sony"}, {"Bowser", "Daisy", "Luigi"}, {"Tigre", "Perro", "Raton"}, {"Zelda", "Call of Duty", "Minecraft"}, {"Mario", "Toad", "Bowser"}, {"Basket", "Tenis", "Futbol"}, {"Play Sation", "Nintendo Switch", "Xbox 360"}};
    int index = 0, correct = 0;

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Vista.class.getName());

    public Vista() {
        initComponents();
        setTitle("Quiz_Poo");
        setLocationRelativeTo(null);
        this.agregra_pregunta();
    }

    public void agregra_pregunta() {
        //Math.random
        txt_Pregunta.setText(preguntas[0]);
        btn_Opcion1.setText(opciones[0][0]);
        btn_Opcion2.setText(opciones[0][1]);
        btn_Opcion3.setText(opciones[0][2]);

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btn_Opcion1 = new javax.swing.JRadioButton();
        btn_Opcion2 = new javax.swing.JRadioButton();
        btn_Opcion3 = new javax.swing.JRadioButton();
        btn_Botonseguir = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        txt_Pregunta = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btn_Opcion1.setText("jRadioButton1");
        btn_Opcion1.setBorder(null);
        btn_Opcion1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        btn_Opcion1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_Opcion1ActionPerformed(evt);
            }
        });
        getContentPane().add(btn_Opcion1, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 150, 100, 40));

        btn_Opcion2.setText("jRadioButton2");
        btn_Opcion2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        btn_Opcion2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_Opcion2ActionPerformed(evt);
            }
        });
        getContentPane().add(btn_Opcion2, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 200, 100, 40));

        btn_Opcion3.setText("jRadioButton3");
        btn_Opcion3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        getContentPane().add(btn_Opcion3, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 250, 100, 50));

        btn_Botonseguir.setBackground(new java.awt.Color(255, 153, 102));
        btn_Botonseguir.setFont(new java.awt.Font("Algerian", 0, 18)); // NOI18N
        btn_Botonseguir.setForeground(new java.awt.Color(255, 255, 255));
        btn_Botonseguir.setText("Siguiente");
        btn_Botonseguir.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btn_Botonseguir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_BotonseguirActionPerformed(evt);
            }
        });
        getContentPane().add(btn_Botonseguir, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 320, 230, 90));

        jPanel1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        txt_Pregunta.setBackground(new java.awt.Color(255, 255, 204));
        txt_Pregunta.setFont(new java.awt.Font("Algerian", 0, 24)); // NOI18N
        txt_Pregunta.setForeground(new java.awt.Color(255, 255, 255));
        txt_Pregunta.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txt_Pregunta.setText("Pregunta");
        txt_Pregunta.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txt_Pregunta, javax.swing.GroupLayout.DEFAULT_SIZE, 514, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txt_Pregunta, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 530, 120));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_Opcion1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_Opcion1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn_Opcion1ActionPerformed

    private void btn_BotonseguirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_BotonseguirActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn_BotonseguirActionPerformed

    private void btn_Opcion2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_Opcion2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn_Opcion2ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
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
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new Vista().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_Botonseguir;
    private javax.swing.JRadioButton btn_Opcion1;
    private javax.swing.JRadioButton btn_Opcion2;
    private javax.swing.JRadioButton btn_Opcion3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel txt_Pregunta;
    // End of variables declaration//GEN-END:variables
}

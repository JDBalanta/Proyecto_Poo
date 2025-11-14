package Quiz_Poo;

import javax.swing.JOptionPane;

public class Vista extends javax.swing.JFrame {

    String[] preguntas = {"Como se llama la Mascota de Nintendo", "De que Color es Sonic", "En cual juego puedes Atrapar Criaturas con Pokebolas", "Que compañia creo la consola Play Station", "Cual es el nombre de el hermano de Mario", "A que Animal hace alucion Pikachu", "Que juego consiste en construir con bloques", "Quien secuestra siempre a la princesa Peach", "De que deporte se trata el juego FIFA", "Cual es la consolad de la marca Xbox"};
    String[][] opciones = {{"Link", "Donkey Kong", "Mario"}, {"Amarillo", "Azul", "Verde"}, {"Mario Bros", "Halo", "Pokemon"}, {"Xbox", "Kalley", "Sony"}, {"Bowser", "Daisy", "Luigi"}, {"Tigre", "Perro", "Raton"}, {"Zelda", "Call of Duty", "Minecraft"}, {"Mario", "Toad", "Bowser"}, {"Basket", "Tenis", "Futbol"}, {"Play Sation", "Nintendo Switch", "Xbox 360"}};
    int[] respuestas = {2, 2, 2, 2, 2, 2, 2, 2, 2, 2};  
    int index = 0,correct=0;
    private Object jRadioButton1;
    
    public Vista() {
        initComponents();
        setTitle("Quiz_Poo");
        setLocationRelativeTo(null);
        this.pasarPregunta();
        setSize(600,420);
    }

   
    
    public void pasarPregunta() {
        Lbl_Pregunta.setText(preguntas[index]);
        btn_Opcion1.setText(opciones[index] [0]);
        btn_Opcion2.setText(opciones[index] [1]);
        btn_Opcion3.setText(opciones[index] [2]);
    }
    
    public void validarRespuesta(String opcionUser) {
        
        String correcta = opciones[index][respuestas[index]];
        System.out.println("Opc " + correcta);
        
        if (correcta.equals(opcionUser)){ 
            JOptionPane.showMessageDialog(null, "Respuesta correcta");
            // Sumar respuestas correctas
        } else {
            JOptionPane.showMessageDialog(null, "Respuesta incorrecta");
        }
        // pasar siguiente pregunta     
        index += 1;
        this.pasarPregunta();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton1 = new javax.swing.JButton();
        jPanel_Q_Container = new javax.swing.JPanel();
        Lbl_Pregunta = new javax.swing.JLabel();
        btn_Opcion3 = new javax.swing.JButton();
        btn_Opcion1 = new javax.swing.JButton();
        btn_Opcion2 = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        jButton1.setText("jButton1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel_Q_Container.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        Lbl_Pregunta.setBackground(new java.awt.Color(255, 255, 204));
        Lbl_Pregunta.setFont(new java.awt.Font("Algerian", 0, 24)); // NOI18N
        Lbl_Pregunta.setForeground(new java.awt.Color(255, 255, 255));
        Lbl_Pregunta.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Lbl_Pregunta.setText("Pregunta");
        Lbl_Pregunta.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        javax.swing.GroupLayout jPanel_Q_ContainerLayout = new javax.swing.GroupLayout(jPanel_Q_Container);
        jPanel_Q_Container.setLayout(jPanel_Q_ContainerLayout);
        jPanel_Q_ContainerLayout.setHorizontalGroup(
            jPanel_Q_ContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_Q_ContainerLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Lbl_Pregunta, javax.swing.GroupLayout.DEFAULT_SIZE, 544, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel_Q_ContainerLayout.setVerticalGroup(
            jPanel_Q_ContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_Q_ContainerLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Lbl_Pregunta, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(10, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel_Q_Container, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 560, 120));

        btn_Opcion3.setText("jButton3");
        btn_Opcion3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_Opcion3ActionPerformed(evt);
            }
        });
        getContentPane().add(btn_Opcion3, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 140, 180, 80));

        btn_Opcion1.setText("jButton1");
        btn_Opcion1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_Opcion1ActionPerformed(evt);
            }
        });
        getContentPane().add(btn_Opcion1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 140, 180, 80));

        btn_Opcion2.setText("jButton2");
        btn_Opcion2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_Opcion2ActionPerformed(evt);
            }
        });
        getContentPane().add(btn_Opcion2, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 140, 180, 80));

        jPanel1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 556, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 136, Short.MAX_VALUE)
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 230, 560, 140));
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 370, -1, 10));
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 370, -1, 10));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_Opcion1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_Opcion1ActionPerformed
        // TODO add your handling code here:
        String opcionElegida = btn_Opcion1.getText();
        this.validarRespuesta(opcionElegida);
    }//GEN-LAST:event_btn_Opcion1ActionPerformed

    private void btn_Opcion2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_Opcion2ActionPerformed
        // TODO add your handling code here:
        String opcionElegida = btn_Opcion2.getText();
        this.validarRespuesta(opcionElegida);
    }//GEN-LAST:event_btn_Opcion2ActionPerformed

    private void btn_Opcion3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_Opcion3ActionPerformed
        // TODO add your handling code here:
        String opcionElegida = btn_Opcion3.getText();
        System.out.println("Qui" + opcionElegida);
        this.validarRespuesta(opcionElegida);
    }//GEN-LAST:event_btn_Opcion3ActionPerformed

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
    private javax.swing.JLabel Lbl_Pregunta;
    private javax.swing.JButton btn_Opcion1;
    private javax.swing.JButton btn_Opcion2;
    private javax.swing.JButton btn_Opcion3;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel_Q_Container;
    // End of variables declaration//GEN-END:variables
}

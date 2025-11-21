package Quiz_Poo;

import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.Icon;

public class Vista extends javax.swing.JFrame {

    String[] preguntas = {"¿Que tipo de clase es personaje?", "Que hacen las clases hijo?", "¿Para que sirven los getters?", "¿Para que se usa el metodo aleatorio?", "¿Que controla controlJuego?", "Un error en validacion causa?", "No inicializar variable causa?", "vista y logica deben separarse para?", "Problema al cargar imagenes?", "Principio para agregar personajes nuevos"};
    String[][] opciones = {{"Final", "Abstracta", "Estatica"}, {"Duplican codigo", "Eliminan metodos", "Heredan y sobrescriben"}, {" proteger atributos", "crear botones", "cambiar color"}, {"cambiar fondo", "decisiones del juego", "crear ventanas"}, {"El tamaño del Jframe", "progreso y vidas", "El color del texto"}, {"Respuestas incorrectas ", "cierre del proyecto", "duplicar botones"}, {"mayor velocidad ", "valores null", "mas botones"}, {"decorar mejor ", "mantener el codigo", "crear mas ventanas"}, {"se vuelven negras", "rutas invalidas", "no cargan Jlabels"}, {"Abierto / Cerrado", "Recursividad", "Herencia Multiple"}};
    String[]imagenes = {"1.jpg", "2.png"};
    int[] respuestas = {1, 2, 0, 1, 1, 1, 1, 1, 1, 0};  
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
        this.ponerImagen(imagenes[index]);
    }
    
    public void ponerImagen(String urlImagen) {
        try {
            String ulr_img = "/Quiz_Poo/"+urlImagen;
            ImageIcon ruta_img = new ImageIcon(getClass().getResource(""+ulr_img));
            System.out.println("url  "+ruta_img);
            Image img = ruta_img.getImage().getScaledInstance(
                    Lbl_Imagen.getWidth(),
                    Lbl_Imagen.getHeight(),
                    Image.SCALE_SMOOTH);
            Lbl_Imagen.setIcon(new ImageIcon(img));
        } catch (Exception e) {
        }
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
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        Lbl_Imagen = new javax.swing.JLabel();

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
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 370, -1, 10));
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 370, -1, 10));

        Lbl_Imagen.setText("jLabel3");
        getContentPane().add(Lbl_Imagen, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 230, 540, 140));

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
    private javax.swing.JLabel Lbl_Imagen;
    private javax.swing.JLabel Lbl_Pregunta;
    private javax.swing.JButton btn_Opcion1;
    private javax.swing.JButton btn_Opcion2;
    private javax.swing.JButton btn_Opcion3;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel_Q_Container;
    // End of variables declaration//GEN-END:variables
}

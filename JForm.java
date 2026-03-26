/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package pkg23vvi1;

import java.util.LinkedList;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author student
 */
public class JForm extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(JForm.class.getName());
    
    private final LinkedList<RecIntegral> integralRecords = new LinkedList<>();

    public JForm() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jButtonAdd = new javax.swing.JButton();
        jButtonDeleted = new javax.swing.JButton();
        jButtonSolve = new javax.swing.JButton();
        jButtonClear = new javax.swing.JButton();
        jButtonFill = new javax.swing.JButton();
        jTextFieldLowerBound = new javax.swing.JTextField();
        jTextFieldStepBound = new javax.swing.JTextField();
        jTextFieldUpperBound = new javax.swing.JTextField();
        jScrollPane4 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Интегралы - LinkedList");

        jPanel1.setBackground(new java.awt.Color(173, 216, 230));

        jLabel1.setText("Формула: sin(x)");
        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 12));

        jLabel2.setText("Нижний порог");

        jLabel3.setText("Верхний порог");

        jLabel4.setText("Шаг");

        jButtonAdd.setBackground(new java.awt.Color(240, 220, 120));
        jButtonAdd.setText("Добавить");
        jButtonAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonAddActionPerformed(evt);
            }
        });

        jButtonDeleted.setBackground(new java.awt.Color(240, 220, 120));
        jButtonDeleted.setText("Удалить");
        jButtonDeleted.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonDeletedActionPerformed(evt);
            }
        });

        jButtonSolve.setBackground(new java.awt.Color(240, 220, 120));
        jButtonSolve.setText("Вычислить");
        jButtonSolve.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonSolveActionPerformed(evt);
            }
        });

        jButtonClear.setBackground(new java.awt.Color(255, 150, 150));
        jButtonClear.setText("Очистить");
        jButtonClear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonClearActionPerformed(evt);
            }
        });

        jButtonFill.setBackground(new java.awt.Color(150, 255, 150));
        jButtonFill.setText("Заполнить");
        jButtonFill.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonFillActionPerformed(evt);
            }
        });

        jTextFieldLowerBound.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextFieldLowerBoundActionPerformed(evt);
            }
        });

        jTextFieldStepBound.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextFieldStepBoundActionPerformed(evt);
            }
        });

        jTable1.setBackground(new java.awt.Color(147, 175, 157));
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Нижний порог", "Верхний порог", "Шаг", "Результат"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Double.class, java.lang.Double.class, java.lang.Double.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                true, true, true, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.setSelectionBackground(new java.awt.Color(204, 238, 188));
        jTable1.setSelectionForeground(new java.awt.Color(51, 51, 51));
        jScrollPane4.setViewportView(jTable1);

        // === ИСПРАВЛЕННАЯ КОМПОНОВКА С КНОПКОЙ ЗАПОЛНИТЬ ===
        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane4)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4)
                            .addComponent(jLabel2)
                            .addComponent(jLabel1)
                            .addComponent(jLabel3))
                        .addGap(47, 47, 47)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jTextFieldLowerBound, javax.swing.GroupLayout.DEFAULT_SIZE, 151, Short.MAX_VALUE)
                            .addComponent(jTextFieldUpperBound)
                            .addComponent(jTextFieldStepBound))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 80, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jButtonAdd, javax.swing.GroupLayout.DEFAULT_SIZE, 110, Short.MAX_VALUE)
                            .addComponent(jButtonDeleted, javax.swing.GroupLayout.DEFAULT_SIZE, 110, Short.MAX_VALUE)
                            .addComponent(jButtonSolve, javax.swing.GroupLayout.DEFAULT_SIZE, 110, Short.MAX_VALUE)
                            .addComponent(jButtonClear, javax.swing.GroupLayout.DEFAULT_SIZE, 110, Short.MAX_VALUE)
                            .addComponent(jButtonFill, javax.swing.GroupLayout.DEFAULT_SIZE, 110, Short.MAX_VALUE))))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(22, 22, 22)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jTextFieldLowerBound, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButtonAdd))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jTextFieldUpperBound, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButtonDeleted))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jTextFieldStepBound, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButtonSolve))
                .addGap(18, 18, 18)
                .addComponent(jButtonClear)
                .addGap(10, 10, 10)
                .addComponent(jButtonFill)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>                        

    // МЕТОД ВЫЧИСЛЕНИЯ ДЛЯ sin(x)
    private void jButtonSolveActionPerformed(java.awt.event.ActionEvent evt) {                                             
    int selectedRow = jTable1.getSelectedRow();
    
    if (selectedRow == -1) {
        javax.swing.JOptionPane.showMessageDialog(this, 
            "Выберите строку в таблице для вычисления!", 
            "Внимание", 
            javax.swing.JOptionPane.WARNING_MESSAGE);
        return;
    }
    
    if (selectedRow < integralRecords.size()) {
        RecIntegral rec = integralRecords.get(selectedRow);
        
        // 🔹 Вызываем метод вычисления из класса RecIntegral 🔹
        String result = rec.compute();
        rec.setResult(result);
        
        jTable1.setValueAt(result, selectedRow, 3);
    }
}                                            

    // МЕТОД УДАЛЕНИЯ
    private void jButtonDeletedActionPerformed(java.awt.event.ActionEvent evt) {                                               
        DefaultTableModel tModel = (DefaultTableModel) jTable1.getModel();
        int selectedRow = jTable1.getSelectedRow();
        
        if (selectedRow != -1) {
            if (selectedRow < integralRecords.size()) {
                integralRecords.remove(selectedRow);
            }
            tModel.removeRow(selectedRow);
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, 
                "Выберите строку для удаления!", 
                "Внимание", 
                javax.swing.JOptionPane.WARNING_MESSAGE);
        }
    }                                              

    // МЕТОД ДОБАВЛЕНИЯ
    private void jButtonAddActionPerformed(java.awt.event.ActionEvent evt) {                                           
        try {
            double low = Double.parseDouble(jTextFieldLowerBound.getText());
            double up = Double.parseDouble(jTextFieldUpperBound.getText());
            double step = Double.parseDouble(jTextFieldStepBound.getText());
            
            if (step <= 0) {
                javax.swing.JOptionPane.showMessageDialog(this, 
                    "Шаг должен быть больше 0!", 
                    "Ошибка ввода", 
                    javax.swing.JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (low >= up) {
                javax.swing.JOptionPane.showMessageDialog(this, 
                    "Нижняя граница должна быть меньше верхней!", 
                    "Ошибка ввода", 
                    javax.swing.JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            RecIntegral newRecord = new RecIntegral(low, up, step, "");
            integralRecords.addLast(newRecord);
            
            DefaultTableModel tModel = (DefaultTableModel) jTable1.getModel();
            tModel.addRow(new Object[]{low, up, step, ""});
            
            jTextFieldLowerBound.setText("");
            jTextFieldUpperBound.setText("");
            jTextFieldStepBound.setText("");
            
        } catch (NumberFormatException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, 
                "Введите корректные числовые значения!", 
                "Ошибка ввода", 
                javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }                                          

    // МЕТОД ОЧИСТКИ
private void jButtonClearActionPerformed(java.awt.event.ActionEvent evt) {
    // Очищается ТОЛЬКО таблица
    DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
    model.setRowCount(0);
    
    // НЕ очищается коллекцию - данные остаются для "Заполнить"
    
    // Очищается поля ввода 
    jTextFieldLowerBound.setText("");
    jTextFieldUpperBound.setText("");
    jTextFieldStepBound.setText("");
    
}

    // МЕТОД ЗАПОЛНЕНИЯ
    private void jButtonFillActionPerformed(java.awt.event.ActionEvent evt) {
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);
        
        for (RecIntegral rec : integralRecords) {
            model.addRow(new Object[]{
                rec.getLowerBound(),
                rec.getUpperBound(),
                rec.getStep(),
                rec.getResult()
            });
        }
    }

    private void jTextFieldLowerBoundActionPerformed(java.awt.event.ActionEvent evt) {                                                     
    }                                                    

    private void jTextFieldStepBoundActionPerformed(java.awt.event.ActionEvent evt) {                                                    
    }                                                   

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

        java.awt.EventQueue.invokeLater(() -> new JForm().setVisible(true));
    }

    // Variables declaration - do not modify                     
    private javax.swing.JButton jButtonAdd;
    private javax.swing.JButton jButtonClear;
    private javax.swing.JButton jButtonDeleted;
    private javax.swing.JButton jButtonFill;
    private javax.swing.JButton jButtonSolve;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextFieldLowerBound;
    private javax.swing.JTextField jTextFieldStepBound;
    private javax.swing.JTextField jTextFieldUpperBound;
    // End of variables declaration                   
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package app;

import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;
import java.sql.SQLException;

public class MainForm extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MainForm.class.getName());

    private RoomRepository roomRepository;
    private List<Rooms> allRooms = new ArrayList<>();
    private DefaultListModel<String> listModel = new DefaultListModel<>();
    private DefaultTableModel tableModel;
    private Connect db;
    
    public MainForm(Connect db) {
        initComponents();
        
        this.db = db;
        roomRepository = new RoomRepository(db);
        
        initializeList();
        initializeTable();
        loadRooms();
    }

    private void initializeList() {
        cmbFilter.removeAllItems();
        cmbFilter.addItem("Всички");
        cmbFilter.addItem("Да");
        cmbFilter.addItem("Не");
        cmbFilter.setSelectedIndex(0);
    }
    private void initializeTable() {
        // ...
    }
    private void loadRooms() {
        // ...
    }
    private void updateTable() {
        tableModel.setRowCount(0);
        String selectedType = lstItems.getSelectedValue();
        String selectedAvailability = (String) cmbFilter.getSelectedItem();
        for (Rooms room : allRooms) {
            boolean matchesType = false;
            boolean matchesAvailability = false;
            if (selectedType == null) {
                matchesType = true;
            } else {
                if (room.getTypeName().equals(selectedType)) {
                    matchesType = true;
                }
            }
            if (selectedAvailability == null || selectedAvailability.equals("Всички")) {
                matchesAvailability = true;
            } else {
                if (room.getAvailability().equals(selectedAvailability)) {
                    matchesAvailability = true;
                }
            }
            if (matchesType && matchesAvailability) {
                tableModel.addRow(new Object[]{
                    room.getTypeID(),
                    room.getTypeName(),
                    room.getBeds(),
                    room.getCostPerPerson(),
                    room.getAvailability()
                });
            }
            
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlFilter = new javax.swing.JPanel();
        lblFilter = new javax.swing.JLabel();
        cmbFilter = new javax.swing.JComboBox<>();
        pnlItems = new javax.swing.JPanel();
        scrItems = new javax.swing.JScrollPane();
        lstItems = new javax.swing.JList<>();
        scrTable = new javax.swing.JScrollPane();
        tblItems = new javax.swing.JTable();
        lblRoom = new javax.swing.JLabel();
        btnDelete = new javax.swing.JButton();
        btnAdd = new javax.swing.JButton();
        btnChangePrice = new javax.swing.JButton();
        lblStatus = new javax.swing.JLabel();
        jMenuBar1 = new javax.swing.JMenuBar();
        mnuFile = new javax.swing.JMenu();
        mnuExit = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblFilter.setText("Филтър:");

        cmbFilter.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Всички; Да; Не" }));
        cmbFilter.addActionListener(this::cmbFilterActionPerformed);

        javax.swing.GroupLayout pnlFilterLayout = new javax.swing.GroupLayout(pnlFilter);
        pnlFilter.setLayout(pnlFilterLayout);
        pnlFilterLayout.setHorizontalGroup(
            pnlFilterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFilterLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblFilter, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmbFilter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlFilterLayout.setVerticalGroup(
            pnlFilterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlFilterLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlFilterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblFilter, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(cmbFilter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        lstItems.addListSelectionListener(this::lstItemsValueChanged);
        scrItems.setViewportView(lstItems);

        tblItems.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tblItems.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblItemsMouseClicked(evt);
            }
        });
        scrTable.setViewportView(tblItems);

        lblRoom.setText("Няма избрана стая.");

        btnDelete.setText("Изтрий");
        btnDelete.addActionListener(this::btnDeleteActionPerformed);

        btnAdd.setText("Добави");
        btnAdd.addActionListener(this::btnAddActionPerformed);

        btnChangePrice.setText("Промени цената");
        btnChangePrice.addActionListener(this::btnChangePriceActionPerformed);

        javax.swing.GroupLayout pnlItemsLayout = new javax.swing.GroupLayout(pnlItems);
        pnlItems.setLayout(pnlItemsLayout);
        pnlItemsLayout.setHorizontalGroup(
            pnlItemsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlItemsLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlItemsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlItemsLayout.createSequentialGroup()
                        .addGroup(pnlItemsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlItemsLayout.createSequentialGroup()
                                .addComponent(lblRoom, javax.swing.GroupLayout.PREFERRED_SIZE, 267, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(pnlItemsLayout.createSequentialGroup()
                                .addComponent(scrItems, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(scrTable, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)))
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlItemsLayout.createSequentialGroup()
                        .addGap(0, 251, Short.MAX_VALUE)
                        .addComponent(btnChangePrice)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnAdd)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnDelete)
                        .addGap(26, 26, 26))))
        );
        pnlItemsLayout.setVerticalGroup(
            pnlItemsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlItemsLayout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addGroup(pnlItemsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(scrTable, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(scrItems, javax.swing.GroupLayout.DEFAULT_SIZE, 209, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addComponent(lblRoom)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(pnlItemsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnDelete)
                    .addComponent(btnAdd)
                    .addComponent(btnChangePrice))
                .addGap(23, 23, 23))
        );

        lblStatus.setText("Готово.");

        mnuFile.setText("File");

        mnuExit.setText("Изход");
        mnuFile.add(mnuExit);

        jMenuBar1.add(mnuFile);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlFilter, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pnlItems, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlFilter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlItems, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblStatus)
                .addGap(0, 14, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void lstItemsValueChanged(javax.swing.event.ListSelectionEvent evt) {//GEN-FIRST:event_lstItemsValueChanged
        if (!evt.getValueIsAdjusting()) {
            updateTable();
        }
    }//GEN-LAST:event_lstItemsValueChanged

    private void cmbFilterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbFilterActionPerformed
        updateTable();
    }//GEN-LAST:event_cmbFilterActionPerformed

    private void tblItemsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblItemsMouseClicked
        int selectedRow = tblItems.getSelectedRow();
        if (selectedRow == -1) {
            lblRoom.setText("Няма избрана стая.");
        } else {
            int modelRow = tblItems.convertRowIndexToModel(selectedRow);
            String typeName = (String) tableModel.getValueAt(modelRow, 1);
            int beds = (int) tableModel.getValueAt(modelRow, 2);
            double cost = (double) tableModel.getValueAt(modelRow, 3);
            String availability = (String) tableModel.getValueAt(modelRow, 4);
            lblRoom.setText(
                "Тип: " + typeName
                + " | Легла: " + beds
                + " | Цена на човек: " + cost
                + " евро | Предлага се: " + availability
            );
        }
        
    }//GEN-LAST:event_tblItemsMouseClicked

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        int selectedRow = tblItems.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, 
                    "Моля, изберете тип стая от таблицата!", 
                    "Предупреждение", 
                    JOptionPane.WARNING_MESSAGE);
        } else {
            int modelRow = tblItems.convertRowIndexToModel(selectedRow);
            int typeID = (int) tableModel.getValueAt(modelRow, 0);
            String typeName = (String) tableModel.getValueAt(modelRow, 1);
            int answer = JOptionPane.showConfirmDialog(this,
                    "Сигурни ли сте, че искате да изтриете тип стая " + typeName + "?",
                    "Потвърждение",
                    JOptionPane.YES_NO_OPTION);
            if (answer == JOptionPane.YES_OPTION) {
                try {
                    roomRepository.delete(typeID);
                    lstItems.clearSelection();
                    lblRoom.setText("Няма избрана стая.");
                    loadRooms();
                    lblStatus.setText("Записът е изтрит успешно.");
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(this,
                            "Грешка при изтриване: " + e.getMessage(),
                            "Грешка",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        AddRoomForm form  = new AddRoomForm(db);
        form.setVisible(true);
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnChangePriceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnChangePriceActionPerformed
        int selectedRow = tblItems.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Моля, изберете тип стая!",
                    "Предупреждение",
                    JOptionPane.WARNING_MESSAGE);
        } else {
            int modelRow = tblItems.convertRowIndexToModel(selectedRow);
            int typeID = (int) tableModel.getValueAt(modelRow, 0);
            String priceText = JOptionPane.showInputDialog(this,
                    "Въведете нова цена на човек.");
            if (priceText != null && !priceText.trim().isEmpty()) {
                try {
                    double newPrice = Double.parseDouble(priceText);
                    if (newPrice <= 0) {
                        JOptionPane.showMessageDialog(this, 
                                "Цената трябва да бъде положително число!",
                                "Грешка",
                                JOptionPane.ERROR_MESSAGE);
                    } else {
                        roomRepository.updatePrice(typeID, newPrice);
                        JOptionPane.showMessageDialog(this,
                                "Цената е проверена успешно!",
                                " Успех",
                                JOptionPane.INFORMATION_MESSAGE);
                        loadRooms();
                        lblRoom.setText("Няма избрана стая.");
                        lblStatus.setText("Цената е променена успешно.");
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this,
                            "Моля въведете валидна цена!",
                            "Грешка",
                            JOptionPane.ERROR_MESSAGE);
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(this,
                            "Грешка при промяна на цената: " + e.getMessage(),
                            "Грешка",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }//GEN-LAST:event_btnChangePriceActionPerformed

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
        try {
            Connect db = new Connect();
            MainForm form = new MainForm(db);
            form.setVisible(true);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Грешка при свързване с базата данни: " + e.getMessage(),
                    "Грешка",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnChangePrice;
    private javax.swing.JButton btnDelete;
    private javax.swing.JComboBox<String> cmbFilter;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JLabel lblFilter;
    private javax.swing.JLabel lblRoom;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JList<String> lstItems;
    private javax.swing.JMenuItem mnuExit;
    private javax.swing.JMenu mnuFile;
    private javax.swing.JPanel pnlFilter;
    private javax.swing.JPanel pnlItems;
    private javax.swing.JScrollPane scrItems;
    private javax.swing.JScrollPane scrTable;
    private javax.swing.JTable tblItems;
    // End of variables declaration//GEN-END:variables
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

/**
 *
 * @author tharu
 */
public class BookingForm extends javax.swing.JFrame {

    /**
     * Creates new form BookingForm
     */
    public BookingForm() {
        initComponents();
    setupTable();
    loadGuestsCombo();
    loadAvailableRoomsCombo();
    loadBookings();
    txtTotal.setEditable(false);

    }
    private void setupTable() {
    javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel();
    model.addColumn("Booking ID");
    model.addColumn("Guest");
    model.addColumn("Room");
    model.addColumn("Check-in");
    model.addColumn("Check-out");
    model.addColumn("Total");
    model.addColumn("Status");
    tblBookings.setModel(model);
}

private void loadGuestsCombo() {
    try {
        cmbGuest.removeAllItems();
        java.sql.Connection conn = util.DBConnection.getInstance().getConnection();
        java.sql.Statement st = conn.createStatement();
        java.sql.ResultSet rs = st.executeQuery("SELECT guest_id, full_name FROM guests");

        while (rs.next()) {
            cmbGuest.addItem(rs.getInt("guest_id") + " - " + rs.getString("full_name"));
        }
    } catch (java.sql.SQLException e) {
        javax.swing.JOptionPane.showMessageDialog(this, "Error loading guests: " + e.getMessage());
    }
}

private void loadAvailableRoomsCombo() {
    try {
        cmbRoom.removeAllItems();
        java.sql.Connection conn = util.DBConnection.getInstance().getConnection();
        java.sql.Statement st = conn.createStatement();
        java.sql.ResultSet rs = st.executeQuery("SELECT room_id, room_number, price_per_night FROM rooms WHERE status='Available'");

        while (rs.next()) {
            cmbRoom.addItem(rs.getInt("room_id") + " - Room " + rs.getString("room_number") + " (Rs." + rs.getDouble("price_per_night") + "/night)");
        }
    } catch (java.sql.SQLException e) {
        javax.swing.JOptionPane.showMessageDialog(this, "Error loading rooms: " + e.getMessage());
    }
}

private void loadBookings() {
    try {
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblBookings.getModel();
        model.setRowCount(0);

        java.sql.Connection conn = util.DBConnection.getInstance().getConnection();
        String sql = "SELECT b.booking_id, g.full_name, r.room_number, b.check_in_date, b.check_out_date, b.total_amount, b.status " +
                     "FROM bookings b " +
                     "JOIN guests g ON b.guest_id = g.guest_id " +
                     "JOIN rooms r ON b.room_id = r.room_id " +
                     "ORDER BY b.booking_id DESC";
        java.sql.Statement st = conn.createStatement();
        java.sql.ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            Object[] row = {
                rs.getInt("booking_id"),
                rs.getString("full_name"),
                rs.getString("room_number"),
                rs.getDate("check_in_date"),
                rs.getDate("check_out_date"),
                rs.getDouble("total_amount"),
                rs.getString("status")
            };
            model.addRow(row);
        }
    } catch (java.sql.SQLException e) {
        javax.swing.JOptionPane.showMessageDialog(this, "Error loading bookings: " + e.getMessage());
    }
}

private void clearFields() {
    txtCheckIn.setText("");
    txtCheckOut.setText("");
    txtTotal.setText("");
    if (cmbGuest.getItemCount() > 0) cmbGuest.setSelectedIndex(0);
    if (cmbRoom.getItemCount() > 0) cmbRoom.setSelectedIndex(0);
}

// Extracts the price from the combo box text, e.g. "1 - Room 101 (Rs.5000.0/night)"
private double getSelectedRoomPrice() {
    String selected = cmbRoom.getSelectedItem().toString();
    String priceStr = selected.substring(selected.indexOf("Rs.") + 3, selected.indexOf("/night"));
    return Double.parseDouble(priceStr);
}

private int getSelectedRoomId() {
    String selected = cmbRoom.getSelectedItem().toString();
    return Integer.parseInt(selected.split(" - ")[0]);
}

private int getSelectedGuestId() {
    String selected = cmbGuest.getSelectedItem().toString();
    return Integer.parseInt(selected.split(" - ")[0]);
}

// Validates and calculates nights between two dates; throws our custom exception on bad input
private long calculateNights(String checkIn, String checkOut) throws exception.InvalidBookingException {
    try {
        java.time.LocalDate inDate = java.time.LocalDate.parse(checkIn);
        java.time.LocalDate outDate = java.time.LocalDate.parse(checkOut);

        if (!outDate.isAfter(inDate)) {
            throw new exception.InvalidBookingException("Check-out date must be after check-in date.");
        }

        long nights = java.time.temporal.ChronoUnit.DAYS.between(inDate, outDate);
        return nights;

    } catch (java.time.format.DateTimeParseException e) {
        throw new exception.InvalidBookingException("Please enter dates in yyyy-mm-dd format (e.g. 2026-07-15).");
    }
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        cmbGuest = new javax.swing.JComboBox<>();
        cmbRoom = new javax.swing.JComboBox<>();
        txtCheckIn = new javax.swing.JTextField();
        txtCheckOut = new javax.swing.JTextField();
        txtTotal = new javax.swing.JTextField();
        btnCalculate = new javax.swing.JButton();
        btnBook = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblBookings = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setBackground(new java.awt.Color(248, 250, 252));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 13));
        jLabel1.setForeground(new java.awt.Color(71, 85, 105));
        jLabel1.setText("Select Guest :");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 13));
        jLabel2.setForeground(new java.awt.Color(71, 85, 105));
        jLabel2.setText("Select Room :");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 13));
        jLabel3.setForeground(new java.awt.Color(71, 85, 105));
        jLabel3.setText("Check-in Date :");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 13));
        jLabel4.setForeground(new java.awt.Color(71, 85, 105));
        jLabel4.setText("Check-out Date :");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 13));
        jLabel5.setForeground(new java.awt.Color(71, 85, 105));
        jLabel5.setText("Total Amount :");

        cmbGuest.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbGuest.setBackground(new java.awt.Color(255, 255, 255));
        cmbGuest.setFont(new java.awt.Font("Segoe UI", 0, 13));

        cmbRoom.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbRoom.setBackground(new java.awt.Color(255, 255, 255));
        cmbRoom.setFont(new java.awt.Font("Segoe UI", 0, 13));

        txtCheckIn.setBackground(new java.awt.Color(255, 255, 255));
        txtCheckIn.setFont(new java.awt.Font("Segoe UI", 0, 13));

        txtCheckOut.setBackground(new java.awt.Color(255, 255, 255));
        txtCheckOut.setFont(new java.awt.Font("Segoe UI", 0, 13));

        txtTotal.setBackground(new java.awt.Color(241, 245, 249));
        txtTotal.setFont(new java.awt.Font("Segoe UI", 1, 13));
        txtTotal.setForeground(new java.awt.Color(37, 99, 235));

        btnCalculate.setBackground(new java.awt.Color(100, 116, 139));
        btnCalculate.setForeground(new java.awt.Color(255, 255, 255));
        btnCalculate.setFont(new java.awt.Font("Segoe UI", 1, 13));
        btnCalculate.setText("Calculate");
        btnCalculate.setFocusPainted(false);
        btnCalculate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCalculateActionPerformed(evt);
            }
        });

        btnBook.setBackground(new java.awt.Color(37, 99, 235));
        btnBook.setForeground(new java.awt.Color(255, 255, 255));
        btnBook.setFont(new java.awt.Font("Segoe UI", 1, 13));
        btnBook.setText("Book");
        btnBook.setFocusPainted(false);
        btnBook.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBookActionPerformed(evt);
            }
        });

        btnClear.setBackground(new java.awt.Color(100, 116, 139));
        btnClear.setForeground(new java.awt.Color(255, 255, 255));
        btnClear.setFont(new java.awt.Font("Segoe UI", 1, 13));
        btnClear.setText("Clear");
        btnClear.setFocusPainted(false);
        btnClear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearActionPerformed(evt);
            }
        });

        btnBack.setBackground(new java.awt.Color(100, 116, 139));
        btnBack.setForeground(new java.awt.Color(255, 255, 255));
        btnBack.setFont(new java.awt.Font("Segoe UI", 1, 13));
        btnBack.setText("Back");
        btnBack.setFocusPainted(false);
        btnBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBackActionPerformed(evt);
            }
        });

        tblBookings.setModel(new javax.swing.table.DefaultTableModel(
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
        tblBookings.setFont(new java.awt.Font("Segoe UI", 0, 13));
        tblBookings.setRowHeight(24);
        tblBookings.setSelectionBackground(new java.awt.Color(219, 234, 254));
        tblBookings.setSelectionForeground(new java.awt.Color(15, 23, 42));
        tblBookings.setGridColor(new java.awt.Color(226, 232, 240));
        tblBookings.getTableHeader().setFont(new java.awt.Font("Segoe UI", 1, 13));
        tblBookings.getTableHeader().setBackground(new java.awt.Color(241, 245, 249));
        tblBookings.getTableHeader().setForeground(new java.awt.Color(15, 23, 42));
        jScrollPane1.setViewportView(tblBookings);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE)
                                    .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE)
                                    .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(cmbGuest, 0, 120, Short.MAX_VALUE)
                                    .addComponent(cmbRoom, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(txtCheckIn)
                                    .addComponent(txtCheckOut)
                                    .addComponent(txtTotal)))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnCalculate)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnBook)
                                .addGap(21, 21, 21)
                                .addComponent(btnClear)))
                        .addGap(31, 31, 31)
                        .addComponent(btnBack))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 385, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(85, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(cmbGuest, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(cmbRoom, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtCheckIn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtCheckOut, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtTotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCalculate)
                    .addComponent(btnBook)
                    .addComponent(btnClear)
                    .addComponent(btnBack))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 204, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(85, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnBookActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBookActionPerformed
        // TODO add your handling code here:
    if (cmbGuest.getItemCount() == 0 || cmbRoom.getItemCount() == 0) {
        javax.swing.JOptionPane.showMessageDialog(this, "Guest and Room selection required.");
        return;
    }

    String checkIn = txtCheckIn.getText().trim();
    String checkOut = txtCheckOut.getText().trim();

    try {
        long nights = calculateNights(checkIn, checkOut);
        double price = getSelectedRoomPrice();
        double total = nights * price;

        int guestId = getSelectedGuestId();
        int roomId = getSelectedRoomId();

        java.sql.Connection conn = util.DBConnection.getInstance().getConnection();

        // Insert the booking
        String sql = "INSERT INTO bookings (guest_id, room_id, check_in_date, check_out_date, total_amount, status, created_by) " +
                     "VALUES (?, ?, ?, ?, ?, 'Booked', ?)";
        java.sql.PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, guestId);
        ps.setInt(2, roomId);
        ps.setDate(3, java.sql.Date.valueOf(checkIn));
        ps.setDate(4, java.sql.Date.valueOf(checkOut));
        ps.setDouble(5, total);
        ps.setInt(6, 1); // staff_id 1 = admin, from our sample data

        ps.executeUpdate();

        // Update the room status to Occupied
        String updateRoomSql = "UPDATE rooms SET status='Occupied' WHERE room_id=?";
        java.sql.PreparedStatement ps2 = conn.prepareStatement(updateRoomSql);
        ps2.setInt(1, roomId);
        ps2.executeUpdate();

        javax.swing.JOptionPane.showMessageDialog(this, "Booking confirmed! Total: Rs." + total);

        clearFields();
        loadAvailableRoomsCombo(); // refresh since one room is now occupied
        loadBookings();

    } catch (exception.InvalidBookingException e) {
        javax.swing.JOptionPane.showMessageDialog(this, e.getMessage());
    } catch (java.sql.SQLException e) {
        javax.swing.JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
    }

    }//GEN-LAST:event_btnBookActionPerformed

    private void btnCalculateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCalculateActionPerformed
        // TODO add your handling code here:
    if (cmbRoom.getItemCount() == 0) {
        javax.swing.JOptionPane.showMessageDialog(this, "No available rooms to book.");
        return;
    }

    String checkIn = txtCheckIn.getText().trim();
    String checkOut = txtCheckOut.getText().trim();

    try {
        long nights = calculateNights(checkIn, checkOut);
        double price = getSelectedRoomPrice();
        double total = nights * price;
        txtTotal.setText(String.valueOf(total));

    } catch (exception.InvalidBookingException e) {
        javax.swing.JOptionPane.showMessageDialog(this, e.getMessage());
        txtTotal.setText("");
    }

    }//GEN-LAST:event_btnCalculateActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        // TODO add your handling code here:
    clearFields();

    }//GEN-LAST:event_btnClearActionPerformed

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        // TODO add your handling code here:
    this.dispose();
    new view.Dashboard().setVisible(true);

    }//GEN-LAST:event_btnBackActionPerformed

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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(BookingForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(BookingForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(BookingForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(BookingForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new BookingForm().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnBook;
    private javax.swing.JButton btnCalculate;
    private javax.swing.JButton btnClear;
    private javax.swing.JComboBox<String> cmbGuest;
    private javax.swing.JComboBox<String> cmbRoom;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblBookings;
    private javax.swing.JTextField txtCheckIn;
    private javax.swing.JTextField txtCheckOut;
    private javax.swing.JTextField txtTotal;
    // End of variables declaration//GEN-END:variables
}

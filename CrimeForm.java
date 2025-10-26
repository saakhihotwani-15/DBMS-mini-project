


   
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class CrimeForm extends javax.swing.JFrame {

    // JDBC variables
    private Connection con;
    private PreparedStatement ps;
    private ResultSet rs;

    public CrimeForm() {
        initComponents();
        connect();
        fetchData();
    }

    // Database connection
    private void connect() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost/crime_db", "root", "");
            System.out.println("Database Connected Successfully");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Database Connection Failed: " + e.getMessage());
        }
    }

    private void fetchData() {
        try {
            ps = con.prepareStatement("SELECT * FROM crime");
            rs = ps.executeQuery();
            DefaultTableModel model = (DefaultTableModel) jTableCrime.getModel();
            model.setRowCount(0);
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("criminal_name"),
                    rs.getString("crime_type"),
                    rs.getString("crime_date"),
                    rs.getString("location"),
                    rs.getString("status")
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Fetch Data Failed: " + e.getMessage());
        }
    }

    

    // CRUD methods
    private void addRecord() {
        try {
            ps = con.prepareStatement("INSERT INTO crime (criminal_name, crime_type, crime_date, location, status) VALUES (?,?,?,?,?)");
            ps.setString(1, jTextField_Name.getText());
            ps.setString(2, jTextFieldType.getText());
            ps.setString(3, jTextFieldDate.getText());
            ps.setString(4, jTextFieldLocation.getText());
            ps.setString(5, jTextFieldStatus.getText());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Record Added!");
            fetchData();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Add Failed: " + e.getMessage());
        }
    }

    private void updateRecord() {
        try {
            int id = Integer.parseInt(JOptionPane.showInputDialog("Enter Crime ID to Update:"));
            ps = con.prepareStatement("UPDATE crime SET criminal_name=?, crime_type=?, crime_date=?, location=?, status=? WHERE id=?");
            ps.setString(1, jTextField_Name.getText());
            ps.setString(2, jTextFieldType.getText());
            ps.setString(3, jTextFieldDate.getText());
            ps.setString(4, jTextFieldLocation.getText());
            ps.setString(5, jTextFieldStatus.getText());
            ps.setInt(6, id);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Record Updated!");
            fetchData();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Update Failed: " + e.getMessage());
        }
    }

    private void deleteRecord() {
        try {
            int id = Integer.parseInt(JOptionPane.showInputDialog("Enter Crime ID to Delete:"));
            ps = con.prepareStatement("DELETE FROM crime WHERE id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Record Deleted!");
            fetchData();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Delete Failed: " + e.getMessage());
        }
    }

    private void searchRecord() {
        try {
            String name = JOptionPane.showInputDialog("Enter Criminal Name:");
            ps = con.prepareStatement("SELECT * FROM crime WHERE criminal_name LIKE ?");
            ps.setString(1, "%" + name + "%");
            rs = ps.executeQuery();
            DefaultTableModel model = (DefaultTableModel) jTableCrime.getModel();
            model.setRowCount(0);
            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("criminal_name"),
                        rs.getString("crime_type"),
                        rs.getString("crime_date"),
                        rs.getString("location"),
                        rs.getString("status")
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Search Failed: " + e.getMessage());
        }
    }

    // Variables
//    private JLabel Criminal_name, Crime_type, Crime_date, Crime_location, Crime_status;
//    private JTextField jTextField_Name, jTextFieldType, jTextFieldDate, jTextFieldLocation, jTextFieldStatus;
//    private JButton jButtonAdd, jButtonUpdate, jButtonDelete, jButtonSearch, jButtonViewAll;
//    private JTable jTableCrime;
//    private JScrollPane jScrollPane;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CrimeForm().setVisible(true));
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        Criminal_name = new javax.swing.JLabel();
        jTextField_Name = new javax.swing.JTextField();
        Add = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        ID = new javax.swing.JTable();
        Crime_type = new javax.swing.JLabel();
        Crime_date = new javax.swing.JLabel();
        Crime_location = new javax.swing.JLabel();
        Crime_status = new javax.swing.JLabel();
        jTextField_date = new javax.swing.JTextField();
        jTextField_location = new javax.swing.JTextField();
        jTextField_status = new javax.swing.JTextField();
        Update = new javax.swing.JButton();
        Delete = new javax.swing.JButton();
        Search = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jTextField_type = new javax.swing.JTextField();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(jTable1);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        Criminal_name.setText("Criminal Name:");

        jTextField_Name.setText("jTextFieldName");
        jTextField_Name.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField_NameActionPerformed(evt);
            }
        });

        Add.setText("Add");
        Add.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddActionPerformed(evt);
            }
        });

        ID.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Criminal Name", "Crime Type", "Crime Date", "Location", "Status"
            }
        ));
        jScrollPane1.setViewportView(ID);

        Crime_type.setText("Crime Type:");

        Crime_date.setText("Crime Date:");

        Crime_location.setText("Location:");

        Crime_status.setText("Status:");

        jTextField_date.setText("jTextFieldDate");

        jTextField_location.setText("jTextFieldLocation");

        jTextField_status.setText("jTextFieldStatus");
        jTextField_status.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField_statusActionPerformed(evt);
            }
        });

        Update.setText("Update");

        Delete.setText("Delete");

        Search.setText("Search");

        jButton5.setText("View All");

        jTextField_type.setText("jTextFieldType");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(layout.createSequentialGroup()
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(Crime_type, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(Criminal_name, javax.swing.GroupLayout.DEFAULT_SIZE, 114, Short.MAX_VALUE))
                                    .addGap(0, 0, Short.MAX_VALUE))
                                .addComponent(Crime_location, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(Crime_date, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addComponent(Crime_status, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jTextField_status, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jTextField_location, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jTextField_date, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(30, 30, 30)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jTextField_type, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jTextField_Name, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(79, 79, 79)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(Delete, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 1, Short.MAX_VALUE))
                            .addComponent(Update, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(Search, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(Add, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(87, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(Criminal_name)
                    .addComponent(Add, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jTextField_Name))
                .addGap(6, 6, 6)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Update)
                    .addComponent(Crime_type)
                    .addComponent(jTextField_type, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Delete)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(Crime_date)
                        .addComponent(jTextField_date, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(Crime_location)
                        .addComponent(jTextField_location, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(Search, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jTextField_status, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Crime_status, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void AddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddActionPerformed

    }//GEN-LAST:event_AddActionPerformed

    private void jTextField_NameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_NameActionPerformed
    
    }//GEN-LAST:event_jTextField_NameActionPerformed

    private void jTextField_statusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_statusActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_statusActionPerformed

    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Add;
    private javax.swing.JLabel Crime_date;
    private javax.swing.JLabel Crime_location;
    private javax.swing.JLabel Crime_status;
    private javax.swing.JLabel Crime_type;
    private javax.swing.JLabel Criminal_name;
    private javax.swing.JButton Delete;
    private javax.swing.JTable ID;
    private javax.swing.JButton Search;
    private javax.swing.JButton Update;
    private javax.swing.JButton jButton5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField_Name;
    private javax.swing.JTextField jTextField_date;
    private javax.swing.JTextField jTextField_location;
    private javax.swing.JTextField jTextField_status;
    private javax.swing.JTextField jTextField_type;
    // End of variables declaration//GEN-END:variables
}


package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import database.DBConnection;

public class PaymentList extends JFrame {

    JTable table;
    DefaultTableModel model;
    JTextField txtSearch;

    public PaymentList(){

        setTitle("Payments");
        setSize(900,520);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel top =
          new JPanel(new FlowLayout(FlowLayout.LEFT));

        JButton btnAdd = new JButton("Add Payment");
        JButton btnDelete = new JButton("Delete");
        txtSearch = new JTextField(20);
        JButton btnSearch = new JButton("Search");

        top.add(btnAdd);
        top.add(btnDelete);
        top.add(new JLabel("Search:"));
        top.add(txtSearch);
        top.add(btnSearch);

        add(top, BorderLayout.NORTH);

        String[] cols = {
          "ID","Project",
          "Amount","Date","Method"};

        model = new DefaultTableModel(cols,0);
        table = new JTable(model);

        loadPayments();
        add(new JScrollPane(table),
            BorderLayout.CENTER);

        JButton refresh = new JButton("Refresh");
        add(refresh, BorderLayout.SOUTH);

        btnAdd.addActionListener(
          e -> new PaymentForm());

        btnDelete.addActionListener(
          e -> deletePayment());

        btnSearch.addActionListener(
          e -> search());

        refresh.addActionListener(
          e -> loadPayments());

        setVisible(true);
    }

    private void loadPayments(){

        model.setRowCount(0);

        try{
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
              "SELECT pay.*, p.title " +
              "FROM payments pay " +
              "LEFT JOIN projects p " +
              "ON pay.project_id=p.project_id");

            while(rs.next()){

                model.addRow(new Object[]{
                  rs.getInt("payment_id"),
                  rs.getString("title"),
                  rs.getDouble("amount"),
                  rs.getString("payment_date"),
                  rs.getString("payment_method")
                });
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    private void search(){

        String key =
          txtSearch.getText().toLowerCase();
        model.setRowCount(0);

        try{
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
              "SELECT pay.*, p.title " +
              "FROM payments pay " +
              "LEFT JOIN projects p " +
              "ON pay.project_id=p.project_id");

            while(rs.next()){

                String title =
                  rs.getString("title").toLowerCase();

                if(title.contains(key)){

                    model.addRow(new Object[]{
                      rs.getInt("payment_id"),
                      rs.getString("title"),
                      rs.getDouble("amount"),
                      rs.getString("payment_date"),
                      rs.getString("payment_method")
                    });
                }
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    private void deletePayment(){

        int row = table.getSelectedRow();

        if(row==-1){
            JOptionPane.showMessageDialog(this,
              "Select payment first!");
            return;
        }

        int id =
          Integer.parseInt(
            table.getValueAt(row,0).toString());

        try{
            Connection con = DBConnection.getConnection();
            PreparedStatement pst =
              con.prepareStatement(
              "DELETE FROM payments WHERE payment_id=?");

            pst.setInt(1,id);
            pst.executeUpdate();

            JOptionPane.showMessageDialog(this,
              "Payment Deleted!");
            loadPayments();

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}

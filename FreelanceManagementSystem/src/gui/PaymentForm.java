package gui;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import database.DBConnection;

public class PaymentForm extends JFrame {

    JComboBox<String> cmbProject;
    JTextField txtAmount, txtDate, txtMethod;

    public PaymentForm() {

        setTitle("Add Payment");
        setSize(450,420);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lbl = new JLabel("Add Payment");
        lbl.setFont(new Font("Segoe UI",Font.BOLD,20));
        lbl.setBounds(150,20,200,30);
        add(lbl);

        addLabel("Project",70);
        addLabel("Amount",120);
        addLabel("Method",170);
        addLabel("Date",220);

        cmbProject = new JComboBox<>();
        cmbProject.setBounds(170,70,200,30);
        add(cmbProject);
        loadProjects();

        txtAmount = addField(120);
        txtMethod = addField(170);
        txtDate   = addField(220);

        JButton btnSave = new JButton("Save Payment");
        btnSave.setBounds(150,280,150,40);
        add(btnSave);

        btnSave.addActionListener(e -> savePayment());
        setVisible(true);
    }

    private void addLabel(String text,int y){
        JLabel l = new JLabel(text);
        l.setBounds(40,y,120,25);
        add(l);
    }

    private JTextField addField(int y){
        JTextField t = new JTextField();
        t.setBounds(170,y,200,30);
        add(t);
        return t;
    }

    // Load projects instead of clients
    private void loadProjects(){
        try{
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs =
              st.executeQuery(
              "SELECT project_id,title FROM projects");

            while(rs.next()){
                cmbProject.addItem(
                  rs.getInt("project_id") + " - " +
                  rs.getString("title"));
            }
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    private void savePayment(){

        try{
            String selected =
              cmbProject.getSelectedItem().toString();
            int projectId =
              Integer.parseInt(selected.split(" - ")[0]);

            Connection con = DBConnection.getConnection();

            String sql =
              "INSERT INTO payments" +
              "(project_id,amount,payment_date,payment_method)" +
              "VALUES(?,?,?,?)";

            PreparedStatement pst =
              con.prepareStatement(sql);

            pst.setInt(1, projectId);
            pst.setDouble(2,
              Double.parseDouble(txtAmount.getText()));
            pst.setString(3, txtDate.getText());
            pst.setString(4, txtMethod.getText());

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this,
              "Payment Added Successfully!");

        }catch(Exception ex){
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this,
              "Invalid input! Check values.");
        }
    }
}

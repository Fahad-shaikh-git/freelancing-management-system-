package gui;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import database.DBConnection;

public class ProjectForm extends JFrame {

    JComboBox<String> cmbClient;
    JTextField txtTitle, txtBudget,
               txtStatus, txtStart, txtEnd;
    JTextArea txtDesc;

    public ProjectForm() {

        setTitle("Add Project");
        setSize(480,600);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lbl = new JLabel("Add New Project");
        lbl.setFont(new Font("Segoe UI",Font.BOLD,20));
        lbl.setBounds(150,20,200,30);
        add(lbl);

        addLabel("Client",70);
        addLabel("Title",120);
        addLabel("Description",170);
        addLabel("Budget",290);
        addLabel("Status",340);
        addLabel("Start Date",390);
        addLabel("End Date",440);

        cmbClient = new JComboBox<>();
        cmbClient.setBounds(170,70,220,30);
        add(cmbClient);
        loadClients();

        txtTitle = addField(120);

        txtDesc = new JTextArea();
        txtDesc.setBounds(170,170,220,90);
        add(txtDesc);

        txtBudget = addField(290);
        txtStatus = addField(340);
        txtStart  = addField(390);
        txtEnd    = addField(440);

        JButton btnSave = new JButton("Save Project");
        btnSave.setBounds(160,500,150,40);
        add(btnSave);

        btnSave.addActionListener(e -> saveProject());
        setVisible(true);
    }

    private void addLabel(String text,int y){
        JLabel l = new JLabel(text);
        l.setBounds(40,y,120,25);
        add(l);
    }

    private JTextField addField(int y){
        JTextField t = new JTextField();
        t.setBounds(170,y,220,30);
        add(t);
        return t;
    }

    // Load clients in dropdown
    private void loadClients(){
        try{
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs =
              st.executeQuery("SELECT client_id,name FROM clients");

            while(rs.next()){
                cmbClient.addItem(
                  rs.getInt("client_id") + " - " +
                  rs.getString("name"));
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    private void saveProject(){

        try{
            String selected =
              cmbClient.getSelectedItem().toString();
            int clientId =
              Integer.parseInt(selected.split(" - ")[0]);

            Connection con = DBConnection.getConnection();

            String sql =
              "INSERT INTO projects" +
              "(client_id,title,description,budget," +
              "status,start_date,end_date)" +
              "VALUES(?,?,?,?,?,?,?)";

            PreparedStatement pst =
              con.prepareStatement(sql);

            pst.setInt(1, clientId);
            pst.setString(2, txtTitle.getText());
            pst.setString(3, txtDesc.getText());
            pst.setDouble(4,
              Double.parseDouble(txtBudget.getText()));
            pst.setString(5, txtStatus.getText());
            pst.setString(6, txtStart.getText());
            pst.setString(7, txtEnd.getText());

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this,
              "Project Added Successfully!");

        }catch(Exception ex){
            JOptionPane.showMessageDialog(this,
              "Invalid data format!");
        }
    }
}

package gui;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import database.DBConnection;

public class ClientForm extends JFrame {

    JTextField txtName, txtEmail, txtPhone, txtCountry;

    public ClientForm() {

        setTitle("Add Client");
        setSize(400,450);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lbl = new JLabel("Add New Client");
        lbl.setFont(new Font("Segoe UI",Font.BOLD,18));
        lbl.setBounds(120,20,200,30);
        add(lbl);

        addLabel("Name",60);
        addLabel("Email",120);
        addLabel("Phone",180);
        addLabel("Country",240);

        txtName = addField(60);
        txtEmail = addField(120);
        txtPhone = addField(180);
        txtCountry = addField(240);

        JButton btnSave = new JButton("Save Client");
        btnSave.setBounds(120,320,150,40);
        add(btnSave);

        btnSave.addActionListener(e -> saveClient());
        setVisible(true);
    }

    private void addLabel(String text,int y){
        JLabel l = new JLabel(text);
        l.setBounds(50,y,100,25);
        add(l);
    }

    private JTextField addField(int y){
        JTextField t = new JTextField();
        t.setBounds(150,y,180,30);
        add(t);
        return t;
    }

    private void saveClient(){

        try{
            Connection con = DBConnection.getConnection();
            String sql =
              "INSERT INTO clients(name,email,phone,country) VALUES(?,?,?,?)";

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, txtName.getText());
            pst.setString(2, txtEmail.getText());
            pst.setString(3, txtPhone.getText());
            pst.setString(4, txtCountry.getText());

            pst.executeUpdate();
            JOptionPane.showMessageDialog(this,
              "Client Added Successfully!");

            txtName.setText("");
            txtEmail.setText("");
            txtPhone.setText("");
            txtCountry.setText("");

        }catch(Exception ex){
            ex.printStackTrace();
        }
    }
}

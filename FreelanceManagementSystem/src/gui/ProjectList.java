package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import database.DBConnection;

public class ProjectList extends JFrame {

    JTable table;
    DefaultTableModel model;
    JTextField txtSearch;

    public ProjectList(){

        setTitle("Projects");
        setSize(950,550);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel top =
          new JPanel(new FlowLayout(FlowLayout.LEFT));

        JButton btnAdd = new JButton("Add Project");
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
          "ID","Client","Title",
          "Budget","Status","Start","End"};

        model = new DefaultTableModel(cols,0);
        table = new JTable(model);

        loadProjects();
        add(new JScrollPane(table),
            BorderLayout.CENTER);

        JButton refresh = new JButton("Refresh");
        add(refresh, BorderLayout.SOUTH);

        btnAdd.addActionListener(
          e -> new ProjectForm());

        btnDelete.addActionListener(
          e -> deleteProject());

        btnSearch.addActionListener(
          e -> search());

        refresh.addActionListener(
          e -> loadProjects());

        setVisible(true);
    }

    private void loadProjects(){

        model.setRowCount(0);

        try{
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
              "SELECT p.*, c.name FROM projects p " +
              "LEFT JOIN clients c " +
              "ON p.client_id=c.client_id");

            while(rs.next()){

                model.addRow(new Object[]{
                  rs.getInt("project_id"),
                  rs.getString("name"),
                  rs.getString("title"),
                  rs.getDouble("budget"),
                  rs.getString("status"),
                  rs.getString("start_date"),
                  rs.getString("end_date")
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
              "SELECT p.*, c.name FROM projects p " +
              "LEFT JOIN clients c " +
              "ON p.client_id=c.client_id");

            while(rs.next()){

                String title =
                  rs.getString("title").toLowerCase();

                if(title.contains(key)){

                    model.addRow(new Object[]{
                      rs.getInt("project_id"),
                      rs.getString("name"),
                      rs.getString("title"),
                      rs.getDouble("budget"),
                      rs.getString("status"),
                      rs.getString("start_date"),
                      rs.getString("end_date")
                    });
                }
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    private void deleteProject(){

        int row = table.getSelectedRow();

        if(row==-1){
            JOptionPane.showMessageDialog(this,
              "Select project first!");
            return;
        }

        int id =
          Integer.parseInt(
            table.getValueAt(row,0).toString());

        try{
            Connection con = DBConnection.getConnection();
            PreparedStatement pst =
              con.prepareStatement(
              "DELETE FROM projects WHERE project_id=?");

            pst.setInt(1,id);
            pst.executeUpdate();

            JOptionPane.showMessageDialog(this,
              "Project Deleted!");
            loadProjects();

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}

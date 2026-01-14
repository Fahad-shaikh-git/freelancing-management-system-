package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.util.HashMap;
import database.DBConnection;

public class ClientList extends JFrame {

    JTable table;
    DefaultTableModel model;
    JTextField txtSearch;

    // DSA
    HashMap<Integer, String[]> clientMap = new HashMap<>();

    public ClientList(){

        setTitle("All Clients");
        setSize(800,550);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Top panel
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JButton btnAdd = new JButton("Add Client");
        txtSearch = new JTextField(20);
        JButton btnSearch = new JButton("Search");

        top.add(btnAdd);
        top.add(new JLabel("Search:"));
        top.add(txtSearch);
        top.add(btnSearch);

        add(top, BorderLayout.NORTH);

        // Table
        String[] cols = {"ID","Name","Email","Phone","Country"};
        model = new DefaultTableModel(cols,0);
        table = new JTable(model);

        loadClients();
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Bottom
        JButton refresh = new JButton("Refresh");
        add(refresh, BorderLayout.SOUTH);

        // Actions
        btnAdd.addActionListener(e -> new ClientForm());

        btnSearch.addActionListener(e -> searchClient());

        refresh.addActionListener(e -> loadClients());

        setVisible(true);
    }

    private void loadClients(){

        model.setRowCount(0);
        clientMap.clear();

        try{
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM clients");

            while(rs.next()){

                int id = rs.getInt("client_id");
                String name = rs.getString("name");
                String email = rs.getString("email");
                String phone = rs.getString("phone");
                String country = rs.getString("country");

                clientMap.put(id,
                        new String[]{name,email,phone,country});

                model.addRow(
                        new Object[]{id,name,email,phone,country});
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    private void searchClient(){

        String keyword = txtSearch.getText().toLowerCase();
        model.setRowCount(0);

        for(Integer id : clientMap.keySet()){

            String[] data = clientMap.get(id);

            if(data[0].toLowerCase().contains(keyword) ||
               data[1].toLowerCase().contains(keyword) ||
               data[2].toLowerCase().contains(keyword) ||
               data[3].toLowerCase().contains(keyword)){

                model.addRow(
                        new Object[]{id,
                        data[0],data[1],data[2],data[3]});
            }
        }
    }
}

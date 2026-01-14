package main;

import gui.Dashboard;

public class Main {

    public static void main(String[] args) {

        javax.swing.SwingUtilities.invokeLater(() -> {
            new Dashboard();
        });

    }
}

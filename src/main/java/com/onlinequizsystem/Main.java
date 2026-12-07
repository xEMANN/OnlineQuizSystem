package com.onlinequizsystem;

import com.onlinequizsystem.gui.Home;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            Home home = new Home();
            home.setVisible(true);
        });

    }
}



package com.ssams;

import javax.swing.UIManager;

import javax.swing.*;

import com.ssams.gui.LoginFrame;

public class Main {

    public static void main(String[] args) {

        try {

            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {

                if ("Nimbus".equals(info.getName())) {

                    UIManager.setLookAndFeel(info.getClassName());

                    break;

                }

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));

    }

}
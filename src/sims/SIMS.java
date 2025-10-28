package sims;

import sims.view.LoginFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Main entry point for Student Information Management System
 * COMP603/ENSE600 Project 2
 * 2025 Semester 2
 * 
 * @author Your Name
 * @version 2.0
 */
public class SIMS {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("Could not set look and feel: " + e.getMessage());
        }
        
        SwingUtilities.invokeLater(() -> {
            System.out.println("========================================");
            System.out.println("Student Information Management System");
            System.out.println("Version 2.0 - With User Authentication");
            System.out.println("========================================");
            
            LoginFrame loginFrame = new LoginFrame();
            loginFrame.setVisible(true);
        });
    }
}

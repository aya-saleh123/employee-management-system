package src.Frontend;

import javax.swing.*;

import src.Frontend.loginframe.LoginFrame;
import src.Frontend.mainframe.Theme;
import src.Backend.employee.EmployeeManager;

public class FrontendApp {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            try {
                for (UIManager.LookAndFeelInfo info :
                        UIManager.getInstalledLookAndFeels()) {

                    if ("Nimbus".equals(info.getName())) {
                        UIManager.setLookAndFeel(info.getClassName());
                        break;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            Theme.applySwingDefaults();

            EmployeeManager.loadFromFile();

            new LoginFrame().setVisible(true);
        });
    }
}
package ma.cabinetMed;

import ma.cabinetMed.config.AppFactory;
import ma.cabinetMed.model.SituationFinancière;
import ma.cabinetMed.presentation.vue.frames.FinanceFrame;
import ma.cabinetMed.presentation.vue.frames.LoginFrame;

import javax.swing.*;

public class CabinetMedApplication {
    public static void main(String[] args) throws UnsupportedLookAndFeelException, ClassNotFoundException, InstantiationException, IllegalAccessException {
        UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        SwingUtilities.invokeLater(() -> {
            try {
                new LoginFrame(); // Afficher LoginFrame au lieu de FinanceFrame
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}

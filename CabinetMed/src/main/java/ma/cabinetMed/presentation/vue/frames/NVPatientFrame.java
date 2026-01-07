package ma.cabinetMed.presentation.vue.frames;

import javax.swing.*;
import java.awt.*;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class NVPatientFrame extends JFrame {

    public NVPatientFrame() {
        setTitle("Nouveau Patient");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(600, 450);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(245, 247, 250));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Title
        JLabel lblTitle = new JLabel("Ajouter un Nouveau Patient", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setForeground(new Color(43, 90, 83));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));
        mainPanel.add(lblTitle, BorderLayout.NORTH);

        // Form Panel
        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));
        formPanel.setBackground(new Color(245, 247, 250));

        JLabel lblID = new JLabel("ID :");
        JTextField txtID = new JTextField();

        JLabel lblNom = new JLabel("Nom :");
        JTextField txtNom = new JTextField();

        JLabel lblPrenom = new JLabel("Prénom :");
        JTextField txtPrenom = new JTextField();

        JLabel lblEmail = new JLabel("Email :");
        JTextField txtEmail = new JTextField();

        JLabel lblCIN = new JLabel("CIN :");
        JTextField txtCIN = new JTextField();

        JLabel lblSexe = new JLabel("Sexe :");
        JComboBox<String> comboSexe = new JComboBox<>(new String[]{"Homme", "Femme"});

        formPanel.add(lblID);
        formPanel.add(txtID);
        formPanel.add(lblNom);
        formPanel.add(txtNom);
        formPanel.add(lblPrenom);
        formPanel.add(txtPrenom);
        formPanel.add(lblEmail);
        formPanel.add(txtEmail);
        formPanel.add(lblCIN);
        formPanel.add(txtCIN);
        formPanel.add(lblSexe);
        formPanel.add(comboSexe);

        // Buttons Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setBackground(new Color(245, 247, 250));

        JButton btnSave = new JButton("Enregistrer");
        btnSave.setBackground(new Color(43, 90, 83));
        btnSave.setForeground(Color.WHITE);
        btnSave.setFont(new Font("Arial", Font.BOLD, 14));
        btnSave.setFocusPainted(false);

        JButton btnCancel = new JButton("Annuler");
        btnCancel.setBackground(new Color(192, 57, 43));
        btnCancel.setForeground(Color.WHITE);
        btnCancel.setFont(new Font("Arial", Font.BOLD, 14));
        btnCancel.setFocusPainted(false);

        buttonPanel.add(btnSave);
        buttonPanel.add(btnCancel);

        // Add Listeners for Buttons
        btnSave.addActionListener(e -> {
            // Récupérer les informations des champs
            String id = txtID.getText().trim();
            String nom = txtNom.getText().trim();
            String prenom = txtPrenom.getText().trim();
            String email = txtEmail.getText().trim();
            String cin = txtCIN.getText().trim();
            String sexe = (String) comboSexe.getSelectedItem();

            // Vérifier que tous les champs sont remplis
            if (id.isEmpty() || nom.isEmpty() || prenom.isEmpty() || email.isEmpty() || cin.isEmpty() || sexe.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Veuillez remplir tous les champs.", "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String patientData = id + "-" + nom + "-" + prenom + "-" + email + "-" + cin + "-" + sexe;

            String filePath = "myFileBase" + File.separator+"Patients.txt";

            // Écrire dans le fichier Patients.txt
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) {
                writer.write(patientData);
                writer.newLine();
                JOptionPane.showMessageDialog(this, "Patient enregistré avec succès !");
                dispose(); // Fermer la fenêtre
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Erreur lors de l'enregistrement dans le fichier.", "Erreur", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        });

        btnCancel.addActionListener(e -> dispose());

        // Add Panels to Main Panel
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Add Main Panel to Frame
        add(mainPanel);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(NVPatientFrame::new);
    }
}


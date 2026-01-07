package ma.cabinetMed.presentation.vue.frames;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class MedicalDashboardFrame extends JFrame {

    // Couleurs du thème (identique au LoginFrame)
    private static final Color PRIMARY_COLOR = new Color(176, 195, 195); // Couleur principale
    private static final Color BACKGROUND_COLOR = new Color(245, 247, 250); // Couleur de fond
    private static final Color TEXT_COLOR = new Color(84, 110, 110); // Couleur du texte
    private static final Color BUTTON_HOVER_COLOR = new Color(150, 170, 170); // Couleur au survol

    public MedicalDashboardFrame() {
        setTitle("Dashboard Médical");
        setSize(1400, 900);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panneau principal avec grille 4 sections
        JPanel mainPanel = new JPanel(new GridLayout(2, 2, 10, 10)); // Divisé en 4 sections
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(BACKGROUND_COLOR);

        // Ajouter les panneaux spécifiques
        JPanel ordonnancePanel = createOrdonnancePanel();
        JPanel actesPanel = createActesPanel();
        JPanel prescriptionPanel = createPrescriptionPanel();
        JPanel interventionPanel = createInterventionPanel();

        mainPanel.add(ordonnancePanel);
        mainPanel.add(actesPanel);
        mainPanel.add(prescriptionPanel);
        mainPanel.add(interventionPanel);

        // Ajouter le panneau latéral
        JPanel sidePanel = createSidePanel();

        // Conteneur principal
        JPanel containerPanel = new JPanel(new BorderLayout());
        containerPanel.add(sidePanel, BorderLayout.WEST);
        containerPanel.add(mainPanel, BorderLayout.CENTER);

        add(containerPanel);
    }

    private JPanel createSidePanel() {
        JPanel sidePanel = new JPanel();
        sidePanel.setLayout(new BoxLayout(sidePanel, BoxLayout.Y_AXIS));
        sidePanel.setBackground(PRIMARY_COLOR);
        sidePanel.setPreferredSize(new Dimension(220, getHeight()));

        // Logo
        JPanel logoPanel = new JPanel();
        logoPanel.setBackground(PRIMARY_COLOR);
        logoPanel.setMaximumSize(new Dimension(250, 150));
        ImageIcon logoIcon = new ImageIcon("C:\\Users\\Aya Ibrahimi\\Desktop\\CabinetMed\\src\\main\\resources\\images\\logo-nbg.png");
        Image resizedImage = logoIcon.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH); // Agrandir le logo à 120x120 pixels
        ImageIcon resizedIcon = new ImageIcon(resizedImage);

        JLabel logoLabel = new JLabel(resizedIcon);
        logoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        logoPanel.add(logoLabel);
        sidePanel.add(logoPanel);

        JLabel appNameLabel = new JLabel("");
        appNameLabel.setFont(new Font("Arial", Font.BOLD, 20));
        appNameLabel.setForeground(Color.WHITE);
        appNameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        sidePanel.add(appNameLabel);
        sidePanel.add(Box.createVerticalStrut(20));

        // Menu items
        String[] menuItems = {"Dashboard", "Gestion Medical", "Patients", "Situation Financière"};
        Class<?>[] frameClasses = {DentisteFrame.class, MedicalDashboardFrame.class, PatientDFrame.class, FinanceFrame.class};

        for (int i = 0; i < menuItems.length; i++) {
            String item = menuItems[i];
            Class<?> frameClass = frameClasses[i];

            JButton menuButton = new JButton(item) {
                @Override
                protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                    // Fond du bouton
                    if (getModel().isRollover()) {
                        g2.setColor(BUTTON_HOVER_COLOR); // Couleur au survol
                    } else {
                        g2.setColor(PRIMARY_COLOR); // Couleur par défaut
                    }
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20); // Bordures arrondies

                    // Texte
                    g2.setColor(Color.WHITE);
                    FontMetrics metrics = g2.getFontMetrics();
                    int x = (getWidth() - metrics.stringWidth(getText())) / 2;
                    int y = ((getHeight() - metrics.getHeight()) / 2) + metrics.getAscent();
                    g2.drawString(getText(), x, y);

                    g2.dispose();
                }

                @Override
                public Dimension getPreferredSize() {
                    return new Dimension(180, 40); // Taille uniforme des boutons
                }
            };

            menuButton.setAlignmentX(Component.CENTER_ALIGNMENT);
            menuButton.setFont(new Font("Arial", Font.PLAIN, 16));
            menuButton.setFocusPainted(false);
            menuButton.setBorderPainted(false);
            menuButton.setContentAreaFilled(false);

            menuButton.addActionListener(e -> {
                try {
                    JFrame frame = (JFrame) frameClass.getDeclaredConstructor().newInstance();
                    frame.setVisible(true);
                    this.dispose();
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Erreur lors de l'ouverture de " + item, "Erreur", JOptionPane.ERROR_MESSAGE);
                }
            });

            sidePanel.add(menuButton);
            sidePanel.add(Box.createRigidArea(new Dimension(0, 10)));
        }

        return sidePanel;
    }

    private JPanel createOrdonnancePanel() {
        JPanel ordonnancePanel = new JPanel(new BorderLayout());
        ordonnancePanel.setBorder(BorderFactory.createTitledBorder("Ordonnances"));
        ordonnancePanel.setBackground(BACKGROUND_COLOR);

        String[] columnNames = {"ID", "DateEmission", "Patient", "Prescription"};
        List<Object[]> ordonnancesList = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("myFileBase" +File.separator+"ordonnance.txt"))) {
            String line;
            br.readLine();
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length == 4) {
                    ordonnancesList.add(new Object[]{parts[0], parts[1], parts[2], parts[3]});
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        Object[][] data = ordonnancesList.toArray(new Object[0][0]);
        JTable ordonnanceTable = new JTable(new DefaultTableModel(data, columnNames));
        ordonnanceTable.setBackground(BACKGROUND_COLOR);
        ordonnanceTable.setForeground(TEXT_COLOR);
        JScrollPane scrollPane = new JScrollPane(ordonnanceTable);

        JButton addOrdonnanceButton = createStyledButton("Ajouter Ordonnance");
        addOrdonnanceButton.addActionListener(e -> {
            try {
                // Saisie des détails de l'ordonnance
                String id = JOptionPane.showInputDialog(ordonnancePanel, "Entrez l'ID de l'ordonnance :", "Nouvelle Ordonnance", JOptionPane.PLAIN_MESSAGE);
                if (id == null || id.isEmpty()) return;

                String dateEmission = JOptionPane.showInputDialog(ordonnancePanel, "Entrez la date d'émission (YYYY-MM-DD) :", "Nouvelle Ordonnance", JOptionPane.PLAIN_MESSAGE);
                if (dateEmission == null || dateEmission.isEmpty()) return;

                String patient = JOptionPane.showInputDialog(ordonnancePanel, "Entrez le nom du patient :", "Nouvelle Ordonnance", JOptionPane.PLAIN_MESSAGE);
                if (patient == null || patient.isEmpty()) return;

                String prescriptions = JOptionPane.showInputDialog(ordonnancePanel, "Entrez les prescriptions (séparées par des virgules) :", "Nouvelle Ordonnance", JOptionPane.PLAIN_MESSAGE);
                if (prescriptions == null || prescriptions.isEmpty()) return;

                // Construire la ligne à ajouter
                String newOrdonnance = String.format("%s;%s;%s;[%s]", id, dateEmission, patient, prescriptions);

                // Ajouter au fichier
                try (BufferedWriter bw = new BufferedWriter(new FileWriter("myFileBase" +File.separator+"ordonnance.txt", true))) {
                    bw.write(newOrdonnance);
                    bw.newLine();
                }

                // Ajouter au tableau
                DefaultTableModel model = (DefaultTableModel) ordonnanceTable.getModel();
                model.addRow(new Object[]{id, dateEmission, patient, prescriptions});

                JOptionPane.showMessageDialog(ordonnancePanel, "Ordonnance ajoutée avec succès !", "Succès", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(ordonnancePanel, "Erreur lors de l'ajout de l'ordonnance.", "Erreur", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(ordonnancePanel, "Erreur inattendue : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        });
        ordonnancePanel.add(scrollPane, BorderLayout.CENTER);
        ordonnancePanel.add(addOrdonnanceButton, BorderLayout.SOUTH);

        return ordonnancePanel;
    }

    private JPanel createActesPanel() {
        JPanel actesPanel = new JPanel(new BorderLayout());
        actesPanel.setBorder(BorderFactory.createTitledBorder("Actes Disponibles"));
        actesPanel.setBackground(BACKGROUND_COLOR);

        String[] columnNames = {"ID", "Libellé", "Prix de Base", "Catégorie"};
        List<Object[]> actesList = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("myFileBase" +File.separator+"acte.txt"))) {
            String line;
            br.readLine();
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length == 4) {
                    actesList.add(new Object[]{parts[0], parts[1], parts[2], parts[3]});
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        Object[][] data = actesList.toArray(new Object[0][0]);
        JTable actesTable = new JTable(new DefaultTableModel(data, columnNames));
        actesTable.setBackground(BACKGROUND_COLOR);
        actesTable.setForeground(TEXT_COLOR);
        JScrollPane scrollPane = new JScrollPane(actesTable);
        actesPanel.add(scrollPane, BorderLayout.CENTER);

        return actesPanel;
    }

    private JPanel createPrescriptionPanel() {
        JPanel prescriptionPanel = new JPanel(new BorderLayout());
        prescriptionPanel.setBorder(BorderFactory.createTitledBorder("Prescriptions"));
        prescriptionPanel.setBackground(BACKGROUND_COLOR);

        String[] columnNames = {"ID", "Medicament", "Ordonnance Id", "Posologie"};
        List<Object[]> prescriptionsList = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("myFileBase" +File.separator+"prescription_medicale.txt"))) {
            String line;
            br.readLine(); // Skip header
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length == 4) {
                    prescriptionsList.add(new Object[]{parts[0], parts[1], parts[2], parts[3]});
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        Object[][] data = prescriptionsList.toArray(new Object[0][0]);
        DefaultTableModel tableModel = new DefaultTableModel(data, columnNames);
        JTable prescriptionTable = new JTable(tableModel);
        prescriptionTable.setBackground(BACKGROUND_COLOR);
        prescriptionTable.setForeground(TEXT_COLOR);
        JScrollPane scrollPane = new JScrollPane(prescriptionTable);

        JButton addPrescriptionButton = createStyledButton("Ajouter Prescription");
        addPrescriptionButton.addActionListener(e -> {
            try {
                String id = JOptionPane.showInputDialog(prescriptionPanel, "Entrez l'ID de la prescription :", "Nouvelle Prescription", JOptionPane.PLAIN_MESSAGE);
                if (id == null || id.isEmpty()) return;

                String medicament = JOptionPane.showInputDialog(prescriptionPanel, "Entrez le médicament :", "Nouvelle Prescription", JOptionPane.PLAIN_MESSAGE);
                if (medicament == null || medicament.isEmpty()) return;

                String ordonnanceId = JOptionPane.showInputDialog(prescriptionPanel, "Entrez l'ID de l'ordonnance :", "Nouvelle Prescription", JOptionPane.PLAIN_MESSAGE);
                if (ordonnanceId == null || ordonnanceId.isEmpty()) return;

                String posologie = JOptionPane.showInputDialog(prescriptionPanel, "Entrez la posologie :", "Nouvelle Prescription", JOptionPane.PLAIN_MESSAGE);
                if (posologie == null || posologie.isEmpty()) return;

                String newPrescription = String.format("%s;%s;%s;%s", id, medicament, ordonnanceId, posologie);

                try (BufferedWriter bw = new BufferedWriter(new FileWriter("myFileBase" +File.separator+"prescription_medicale.txt", true))) {
                    bw.write(newPrescription);
                    bw.newLine();
                }

                tableModel.addRow(new Object[]{id, medicament, ordonnanceId, posologie});
                JOptionPane.showMessageDialog(prescriptionPanel, "Prescription ajoutée avec succès !", "Succès", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(prescriptionPanel, "Erreur lors de l'ajout de la prescription.", "Erreur", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(prescriptionPanel, "Erreur inattendue : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        });

        prescriptionPanel.add(scrollPane, BorderLayout.CENTER);
        prescriptionPanel.add(addPrescriptionButton, BorderLayout.SOUTH);

        return prescriptionPanel;
    }

    private JPanel createInterventionPanel() {
        JPanel interventionPanel = new JPanel(new BorderLayout());
        interventionPanel.setBorder(BorderFactory.createTitledBorder("Interventions"));
        interventionPanel.setBackground(BACKGROUND_COLOR);

        String[] columnNames = {"ID", "Note Médecin", "Acte", "Consultation", "Dent", "Prix Patient"};
        List<Object[]> interventionsList = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("myFileBase" +File.separator+"intervention.txt"))) {
            String line;
            br.readLine(); // Skip header
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length == 6) {
                    interventionsList.add(new Object[]{
                            Long.parseLong(parts[0]), parts[1], parts[2], parts[3], Long.parseLong(parts[4]), Double.parseDouble(parts[5])
                    });
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        Object[][] data = interventionsList.toArray(new Object[0][0]);
        DefaultTableModel tableModel = new DefaultTableModel(data, columnNames);
        JTable interventionTable = new JTable(tableModel);
        interventionTable.setBackground(BACKGROUND_COLOR);
        interventionTable.setForeground(TEXT_COLOR);
        JScrollPane scrollPane = new JScrollPane(interventionTable);

        JButton addInterventionButton = createStyledButton("Ajouter Intervention");
        addInterventionButton.addActionListener(e -> {
            try {
                String id = JOptionPane.showInputDialog(interventionPanel, "Entrez l'ID de l'intervention :", "Nouvelle Intervention", JOptionPane.PLAIN_MESSAGE);
                if (id == null || id.isEmpty()) return;

                String noteMedecin = JOptionPane.showInputDialog(interventionPanel, "Entrez la note du médecin :", "Nouvelle Intervention", JOptionPane.PLAIN_MESSAGE);
                if (noteMedecin == null || noteMedecin.isEmpty()) return;

                String acte = JOptionPane.showInputDialog(interventionPanel, "Entrez l'acte médical :", "Nouvelle Intervention", JOptionPane.PLAIN_MESSAGE);
                if (acte == null || acte.isEmpty()) return;

                String consultation = JOptionPane.showInputDialog(interventionPanel, "Entrez la consultation :", "Nouvelle Intervention", JOptionPane.PLAIN_MESSAGE);
                if (consultation == null || consultation.isEmpty()) return;

                String dent = JOptionPane.showInputDialog(interventionPanel, "Entrez le numéro de dent :", "Nouvelle Intervention", JOptionPane.PLAIN_MESSAGE);
                if (dent == null || dent.isEmpty()) return;

                String prixPatient = JOptionPane.showInputDialog(interventionPanel, "Entrez le prix payé par le patient :", "Nouvelle Intervention", JOptionPane.PLAIN_MESSAGE);
                if (prixPatient == null || prixPatient.isEmpty()) return;

                String newIntervention = String.format("%s;%s;%s;%s;%s;%s", id, noteMedecin, acte, consultation, dent, prixPatient);

                try (BufferedWriter bw = new BufferedWriter(new FileWriter("myFileBase" +File.separator+"intervention.txt", true))) {
                    bw.write(newIntervention);
                    bw.newLine();
                }

                tableModel.addRow(new Object[]{Long.parseLong(id), noteMedecin, acte, consultation, Long.parseLong(dent), Double.parseDouble(prixPatient)});
                JOptionPane.showMessageDialog(interventionPanel, "Intervention ajoutée avec succès !", "Succès", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(interventionPanel, "Erreur lors de l'ajout de l'intervention.", "Erreur", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(interventionPanel, "Erreur inattendue : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        });

        interventionPanel.add(scrollPane, BorderLayout.CENTER);
        interventionPanel.add(addInterventionButton, BorderLayout.SOUTH);

        return interventionPanel;
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Fond du bouton
                if (getModel().isRollover()) {
                    g2.setColor(BUTTON_HOVER_COLOR); // Couleur au survol
                } else {
                    g2.setColor(PRIMARY_COLOR); // Couleur par défaut
                }
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20); // Bordures arrondies

                // Texte
                g2.setColor(Color.WHITE);
                FontMetrics metrics = g2.getFontMetrics();
                int x = (getWidth() - metrics.stringWidth(getText())) / 2;
                int y = ((getHeight() - metrics.getHeight()) / 2) + metrics.getAscent();
                g2.drawString(getText(), x, y);

                g2.dispose();
            }

            @Override
            public Dimension getPreferredSize() {
                return new Dimension(180, 40); // Taille uniforme des boutons
            }
        };

        button.setFont(new Font("Arial", Font.PLAIN, 16));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);

        return button;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MedicalDashboardFrame().setVisible(true));
    }
}
package ma.cabinetMed.presentation.vue.frames;

import ma.cabinetMed.model.Patient;
import ma.cabinetMed.model.enums.Sexe;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PatientFrame extends JFrame {

    // Couleurs du thème
    private static final Color PRIMARY_COLOR = new Color(176, 195, 195); // Couleur principale
    private static final Color BACKGROUND_COLOR = new Color(245, 247, 250); // Couleur de fond
    private static final Color TEXT_COLOR = new Color(84, 110, 110); // Couleur du texte
    private static final Color BUTTON_HOVER_COLOR = new Color(150, 170, 170); // Couleur au survol

    private List<Patient> loadPatients(String filePath) {
        List<Patient> patients = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            br.readLine(); // Skip the header
            while ((line = br.readLine()) != null) {
                String[] data = line.split("-");
                if (data.length == 6) {
                    Long id = Long.parseLong(data[0]);
                    String nom = data[1];
                    String prenom = data[2];
                    String email = data[3];
                    String cin = data[4];
                    Sexe sexe = Sexe.valueOf(data[5].toUpperCase());
                    patients.add(new Patient(id, nom, prenom, email, cin, sexe));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return patients;
    }

    private Map<String, double[]> loadFinancialData(String situationFilePath) {
        Map<String, double[]> financialData = new HashMap<>();

        // Load financial data
        try (BufferedReader br = new BufferedReader(new FileReader(situationFilePath))) {
            String line;
            br.readLine(); // Skip the header
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length >= 5) {
                    String patientId = data[1]; // Use idPatient directly from the file
                    double reste = Double.parseDouble(data[3]);
                    double recu = Double.parseDouble(data[4]);

                    // Aggregate financial data
                    financialData.putIfAbsent(patientId, new double[]{0, 0, 0});
                    financialData.get(patientId)[0] += reste + recu; // Total à payer
                    financialData.get(patientId)[1] += recu;         // Total reçu
                    financialData.get(patientId)[2] += reste;        // Total reste
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return financialData;
    }

    private void createPatientPanel(JPanel container, Patient patient) {
        JPanel cardPanel = new JPanel();
        cardPanel.setLayout(new BorderLayout());
        cardPanel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
        cardPanel.setBackground(Color.WHITE);
        cardPanel.setPreferredSize(new Dimension(300, 150));

        // Header with patient name and sex
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        headerPanel.setBackground(PRIMARY_COLOR);
        JLabel nameLabel = new JLabel(patient.getNom() + " " + patient.getPrenom());
        nameLabel.setFont(new Font("Arial", Font.BOLD, 14));
        nameLabel.setForeground(Color.WHITE);
        headerPanel.add(nameLabel);

        JLabel sexLabel = new JLabel("(" + patient.getSexe() + ")");
        sexLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        sexLabel.setForeground(Color.WHITE);
        headerPanel.add(sexLabel);

        cardPanel.add(headerPanel, BorderLayout.NORTH);

        // Body with patient details
        JPanel bodyPanel = new JPanel(new GridLayout(4, 1, 5, 5));
        bodyPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        bodyPanel.setBackground(Color.WHITE);

        bodyPanel.add(new JLabel("ID: " + patient.getId()));
        bodyPanel.add(new JLabel("Email: " + patient.getEmail()));
        bodyPanel.add(new JLabel("CIN: " + patient.getCin()));
        bodyPanel.add(new JLabel("Total Reste: " + String.format("%.2f DH", patient.getTotalReste())));

        cardPanel.add(bodyPanel, BorderLayout.CENTER);

        container.add(cardPanel);
    }

    private JPanel createPatientGrid(List<Patient> patients) {
        JPanel gridPanel = new JPanel(new GridLayout(0, 3, 10, 10)); // 3 columns, dynamic rows
        gridPanel.setBackground(BACKGROUND_COLOR);
        gridPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        for (Patient patient : patients) {
            createPatientPanel(gridPanel, patient);
        }

        return gridPanel;
    }

    private void addPatientToFile(Patient patient) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("myFileBase" +File.separator+"Patients.txt", true))) {
            writer.write(patient.getId() + "-" + patient.getNom() + "-" + patient.getPrenom() + "-" +
                    patient.getEmail() + "-" + patient.getCin() + "-" + patient.getSexe());
            writer.newLine();
            System.out.println("Patient ajouté dans le fichier : " + patient);
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erreur lors de l'ajout du patient dans le fichier", "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showAddPatientForm() {
        JFrame formFrame = new JFrame("Ajouter un Nouveau Patient");
        formFrame.setSize(400, 300);
        formFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        formFrame.setLocationRelativeTo(null);

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridBagLayout());
        formPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        formPanel.setBackground(BACKGROUND_COLOR);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);

        // Titre du formulaire
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        JLabel titleLabel = new JLabel("Ajouter un Nouveau Patient");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setForeground(TEXT_COLOR);
        formPanel.add(titleLabel, gbc);

        // Champs du formulaire
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        formPanel.add(new JLabel("ID:"), gbc);

        gbc.gridx = 1;
        JTextField idField = new JTextField(20);
        formPanel.add(idField, gbc);

        gbc.gridy = 2;
        gbc.gridx = 0;
        formPanel.add(new JLabel("Nom:"), gbc);

        gbc.gridx = 1;
        JTextField nomField = new JTextField(20);
        formPanel.add(nomField, gbc);

        gbc.gridy = 3;
        gbc.gridx = 0;
        formPanel.add(new JLabel("Prénom:"), gbc);

        gbc.gridx = 1;
        JTextField prenomField = new JTextField(20);
        formPanel.add(prenomField, gbc);

        gbc.gridy = 4;
        gbc.gridx = 0;
        formPanel.add(new JLabel("Email:"), gbc);

        gbc.gridx = 1;
        JTextField emailField = new JTextField(20);
        formPanel.add(emailField, gbc);

        gbc.gridy = 5;
        gbc.gridx = 0;
        formPanel.add(new JLabel("CIN:"), gbc);

        gbc.gridx = 1;
        JTextField cinField = new JTextField(20);
        formPanel.add(cinField, gbc);

        gbc.gridy = 6;
        gbc.gridx = 0;
        formPanel.add(new JLabel("Sexe:"), gbc);

        gbc.gridx = 1;
        JComboBox<Sexe> sexeComboBox = new JComboBox<>(Sexe.values());
        formPanel.add(sexeComboBox, gbc);

        // Boutons Enregistrer et Annuler
        gbc.gridy = 7;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(BACKGROUND_COLOR);

        JButton saveButton = new JButton("Enregistrer");
        saveButton.setBackground(PRIMARY_COLOR);
        saveButton.setForeground(Color.WHITE);
        saveButton.setFont(new Font("Arial", Font.BOLD, 14));
        saveButton.setFocusPainted(false);
        saveButton.setBorderPainted(false);
        saveButton.addActionListener(e -> {
            try {
                Long id = Long.parseLong(idField.getText());
                String nom = nomField.getText();
                String prenom = prenomField.getText();
                String email = emailField.getText();
                String cin = cinField.getText();
                Sexe sexe = (Sexe) sexeComboBox.getSelectedItem();

                // Créer le patient
                Patient newPatient = new Patient(id, nom, prenom, email, cin, sexe);
                System.out.println("Nouveau patient créé : " + newPatient);

                // Ajouter le patient au fichier
                addPatientToFile(newPatient);

                // Rafraîchir la liste des patients
                refreshPatientList();

                // Message de succès
                JOptionPane.showMessageDialog(formFrame, "Patient ajouté avec succès!");
                formFrame.dispose();  // Fermer la fenêtre
            } catch (NumberFormatException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(formFrame, "Veuillez entrer des informations valides!", "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        });

        JButton cancelButton = new JButton("Annuler");
        cancelButton.setBackground(PRIMARY_COLOR);
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setFont(new Font("Arial", Font.BOLD, 14));
        cancelButton.setFocusPainted(false);
        cancelButton.setBorderPainted(false);
        cancelButton.addActionListener(e -> formFrame.dispose());

        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        formPanel.add(buttonPanel, gbc);

        formFrame.add(formPanel);
        formFrame.setVisible(true);
    }

    private void refreshPatientList() {
        // Recharger les patients depuis le fichier
        List<Patient> patients = loadPatients("myFileBase" +File.separator+"Patients.txt");

        // Recharger les données financières
        Map<String, double[]> financialData = loadFinancialData("myFileBase" +File.separator+"SituationsFinancieres.txt");

        // Mapper les données financières aux patients
        for (Patient patient : patients) {
            String patientId = String.valueOf(patient.getId());
            if (financialData.containsKey(patientId)) {
                double[] finance = financialData.get(patientId);
                patient.setTotalPayer(finance[0]); // Total à payer
                patient.setTotalRecu(finance[1]);  // Total reçu
                patient.setTotalReste(finance[2]); // Total reste
            }
        }

        // Mettre à jour l'affichage de la grille des patients
        JPanel mainPanel = (JPanel) getContentPane().getComponent(1); // Récupérer le panneau principal
        mainPanel.removeAll(); // Supprimer tous les composants actuels

        JPanel gridPanel = createPatientGrid(patients); // Recréer la grille avec les nouveaux patients
        JScrollPane scrollPane = new JScrollPane(gridPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Rafraîchir l'interface utilisateur
        mainPanel.revalidate();
        mainPanel.repaint();
    }

    public PatientFrame() {
        setTitle("Gestion des Patients");
        setSize(1400, 900);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        List<Patient> patients = loadPatients("myFileBase" +File.separator+"Patients.txt");

        // Load financial data directly from SituationsFinancieres.txt
        Map<String, double[]> financialData = loadFinancialData("myFileBase" +File.separator+"SituationsFinancieres.txt");

        // Map financial data to patients
        for (Patient patient : patients) {
            String patientId = String.valueOf(patient.getId()); // Convert patient ID to String for matching
            if (financialData.containsKey(patientId)) {
                double[] finance = financialData.get(patientId);
                patient.setTotalPayer(finance[0]); // Total to pay
                patient.setTotalRecu(finance[1]);  // Total received
                patient.setTotalReste(finance[2]); // Total remaining
            }
        }

        JButton addPatientButton = new JButton("Ajouter un Patient");
        addPatientButton.addActionListener(e -> showAddPatientForm());

        // Création d'un panneau pour le bouton
        JPanel buttonPanel = new JPanel();
        addPatientButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        addPatientButton.setBackground(PRIMARY_COLOR); // Utilisation de la couleur principale
        addPatientButton.setForeground(Color.WHITE);
        addPatientButton.setFont(new Font("Arial", Font.BOLD, 16));
        addPatientButton.setFocusPainted(false);
        addPatientButton.setBorderPainted(false);
        addPatientButton.setMaximumSize(new Dimension(200, 50));
        buttonPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.add(addPatientButton);

        // Panneau latéral
        JPanel sidePanel = new JPanel();
        sidePanel.setLayout(new BoxLayout(sidePanel, BoxLayout.Y_AXIS));
        sidePanel.setBackground(PRIMARY_COLOR);
        sidePanel.setPreferredSize(new Dimension(250, getHeight()));

        // Logo et éléments de menu dans le panneau latéral
        JPanel logoPanel = new JPanel();
        logoPanel.setBackground(PRIMARY_COLOR);
        logoPanel.setMaximumSize(new Dimension(250, 150)); // Ajustez la taille du panneau logo

        ImageIcon logoIcon = new ImageIcon("C:\\Users\\Aya Ibrahimi\\Desktop\\CabinetMed\\src\\main\\resources\\images\\logo-nbg.png");
        Image resizedImage = logoIcon.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH); // Agrandir le logo
        ImageIcon resizedIcon = new ImageIcon(resizedImage);

        JLabel logoLabel = new JLabel(resizedIcon, JLabel.CENTER);
        logoLabel.setForeground(Color.WHITE);
        logoLabel.setFont(new Font("Arial", Font.BOLD, 16));
        logoLabel.setHorizontalTextPosition(JLabel.RIGHT);
        logoLabel.setVerticalTextPosition(JLabel.BOTTOM);
        logoPanel.add(logoLabel);
        sidePanel.add(logoPanel);

        // Espacement
        sidePanel.add(Box.createVerticalStrut(20));

        // Menu items
        String[] menuItems = {"Dashboard", "Rendez vous", "Patient", "Comptabilité"};
        Class<?>[] frameClasses = {SecretaireFrame.class, AgendaFrame.class, PatientFrame.class, ComptabiliteFrame.class};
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

            // Ajouter l'ActionListener pour chaque bouton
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

        // Panneau principal avec la liste des patients
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());

        JPanel gridPanel = createPatientGrid(patients);
        JScrollPane scrollPane = new JScrollPane(gridPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Mise en place de la mise en page avec le bouton d'ajout
        setLayout(new BorderLayout());
        add(sidePanel, BorderLayout.WEST);
        add(mainPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.NORTH);  // Ajout du bouton en haut
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(PatientFrame::new);
    }
}
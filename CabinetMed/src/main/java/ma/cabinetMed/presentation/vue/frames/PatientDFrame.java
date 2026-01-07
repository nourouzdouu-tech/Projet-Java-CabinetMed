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

public class PatientDFrame extends JFrame {

    // Couleurs du thème (identique aux autres frames)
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
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));
        panel.setBackground(Color.WHITE);
        panel.setPreferredSize(new Dimension(600, 180));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridheight = 0;

        // Load the appropriate image based on Sexe
        String profileImagePath;
        if (patient.getSexe() == Sexe.HOMME) {
            profileImagePath = "C:\\Users\\Aya Ibrahimi\\Desktop\\CabinetMed\\src\\main\\resources\\images\\utilisateur.png";
        } else if (patient.getSexe() == Sexe.FEMME) {
            profileImagePath = "C:\\Users\\Aya Ibrahimi\\Desktop\\CabinetMed\\src\\main\\resources\\images\\utilisateur.png";
        } else {
            profileImagePath = "C:\\Users\\Aya Ibrahimi\\Desktop\\CabinetMed\\src\\main\\resources\\images\\utilisateur.png";
        }

        // Load and resize the image
        ImageIcon originalIcon = new ImageIcon(profileImagePath);
        Image img = originalIcon.getImage(); // Get the original image
        Image resizedImg = img.getScaledInstance(50, 50, Image.SCALE_SMOOTH); // Resize the image (adjust size as needed)
        ImageIcon resizedIcon = new ImageIcon(resizedImg);

        JLabel profileIcon = new JLabel(resizedIcon);
        panel.add(profileIcon, gbc);

        // Patient details
        gbc.gridheight = 1;
        gbc.gridx = 1;
        panel.add(new JLabel("ID: " + patient.getId()), gbc);

        gbc.gridy = 1;
        panel.add(new JLabel("Nom: " + patient.getNom() + " " + patient.getPrenom()), gbc);

        gbc.gridy = 2;
        panel.add(new JLabel("Email: " + patient.getEmail()), gbc);

        gbc.gridy = 3;
        panel.add(new JLabel("CIN: " + patient.getCin()), gbc);

        gbc.gridy = 4;
        panel.add(new JLabel("Sexe: " + patient.getSexe()), gbc);

        // Financial details
        gbc.gridx = 2;
        gbc.gridy = 0;
        panel.add(new JLabel("Total à payer: " + String.format("%.2f DH", patient.getTotalPayer())), gbc);

        gbc.gridy = 1;
        panel.add(new JLabel("Total reçu: " + String.format("%.2f DH", patient.getTotalRecu())), gbc);

        gbc.gridy = 2;
        panel.add(new JLabel("Total reste: " + String.format("%.2f DH", patient.getTotalReste())), gbc);

        container.add(panel);
    }

    private JPanel scrollablePanel;

    public PatientDFrame() {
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

        JPanel scrollablePanel = new JPanel();
        scrollablePanel.setLayout(new BoxLayout(scrollablePanel, BoxLayout.Y_AXIS));
        scrollablePanel.setBackground(BACKGROUND_COLOR);

        for (Patient patient : patients) {
            createPatientPanel(scrollablePanel, patient);
        }

        JScrollPane scrollPane = new JScrollPane(scrollablePanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Mise en place de la mise en page
        setLayout(new BorderLayout());
        add(sidePanel, BorderLayout.WEST);
        add(mainPanel, BorderLayout.CENTER);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(PatientDFrame::new);
    }
}
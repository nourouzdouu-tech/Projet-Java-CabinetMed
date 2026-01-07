package ma.cabinetMed.presentation.vue.frames;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.List;

public class SecretaireFrame extends JFrame {

    // Couleurs du thème (identique aux autres frames)
    private static final Color PRIMARY_COLOR = new Color(176, 195, 195); // Couleur principale
    private static final Color BACKGROUND_COLOR = new Color(245, 247, 250); // Couleur de fond
    private static final Color TEXT_COLOR = new Color(84, 110, 110); // Couleur du texte
    private static final Color BUTTON_HOVER_COLOR = new Color(150, 170, 170); // Couleur au survol

    public SecretaireFrame() {
        setTitle("Espace Secrétaire");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1400, 900);
        setLocationRelativeTo(null);

        // Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BACKGROUND_COLOR);

        // Sidebar Panel
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(PRIMARY_COLOR);
        sidebar.setPreferredSize(new Dimension(250, getHeight()));

        // Logo and Title
        ImageIcon logoIcon = new ImageIcon("C:\\Users\\Aya Ibrahimi\\Desktop\\CabinetMed\\src\\main\\resources\\images\\logo-nbg.png");
        Image resizedImage = logoIcon.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
        JLabel logo = new JLabel(new ImageIcon(resizedImage));
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel title = new JLabel("");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setForeground(Color.WHITE); // White color

        sidebar.add(Box.createVerticalStrut(20)); // Espace avant le logo
        sidebar.add(logo); // Ajout du logo
        sidebar.add(Box.createVerticalStrut(20)); // Espace après le logo
        sidebar.add(title); // Ajout du titre
        sidebar.add(Box.createVerticalStrut(30)); // Espacement après le titre

        // Ajouter les boutons dans le sidebar
        String[] menuItems = {"Dashboard", "Rendez vous", "Patient", "Comptabilité"};
        Class<?>[] frameClasses = {SecretaireFrame.class, AgendaFrame.class, PatientFrame.class, ComptabiliteFrame.class};
        for (int i = 0; i < menuItems.length; i++) {
            String item = menuItems[i];
            Class<?> frameClass = frameClasses[i];

            JButton button = new JButton(item) {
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

            button.setAlignmentX(Component.CENTER_ALIGNMENT);
            button.setFont(new Font("Arial", Font.PLAIN, 16));
            button.setFocusPainted(false);
            button.setBorderPainted(false);
            button.setContentAreaFilled(false);

            button.addActionListener(e -> {
                try {
                    JFrame frame = (JFrame) frameClass.getDeclaredConstructor().newInstance();
                    frame.setVisible(true);
                    this.dispose();
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Erreur lors de l'ouverture de " + item, "Erreur", JOptionPane.ERROR_MESSAGE);
                }
            });

            sidebar.add(Box.createVerticalStrut(10)); // Espace entre les boutons
            sidebar.add(button);
        }

        // Add the sidebar to the mainPanel
        mainPanel.add(sidebar, BorderLayout.WEST);

        // Dashboard Panel
        JPanel dashboardPanel = new JPanel();
        dashboardPanel.setLayout(new GridLayout(3, 3, 50, 50));
        dashboardPanel.setBackground(BACKGROUND_COLOR);
        dashboardPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Load data from files
        String patientCount = "Nombre de patients : " + countPatients("myFileBase" +File.separator+"Patients.txt");
        String totalReceived = "Total Reçu : " + calculateTotalReceived("myFileBase" +File.separator+"SituationsFinancieres.txt") + " MAD";
        String rdvCount = "Nombre de RDV : " + countRendezVous("myFileBase" +File.separator+"rendezvous.txt");

        String[] dashboardTexts = {
                patientCount,
                rdvCount,
                totalReceived,
                "Autre Statistique"
        };

        // Define background colors for each card
        Color[] cardColors = {
                new Color(43, 90, 83),
                new Color(43, 90, 83),
                new Color(43, 90, 83),
                new Color(43, 90, 83)
        };

        for (int i = 0; i < dashboardTexts.length; i++) {
            JPanel card = new JPanel();
            card.setBackground(cardColors[i]);
            card.setLayout(new BorderLayout());
            card.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
            card.setPreferredSize(new Dimension(150, 80)); // Smaller cards

            JLabel cardLabel = new JLabel("<html><center>" + dashboardTexts[i].replace("\n", "<br>") + "</center></html>");
            cardLabel.setFont(new Font("Arial", Font.BOLD, 20));
            cardLabel.setHorizontalAlignment(SwingConstants.CENTER);
            cardLabel.setForeground(Color.WHITE); // Texte en blanc

            card.add(cardLabel, BorderLayout.CENTER);
            dashboardPanel.add(card);
        }

        // Main Layout
        mainPanel.add(dashboardPanel, BorderLayout.CENTER);

        // Add to Frame
        add(mainPanel);
        setVisible(true);
    }

    private int countPatients(String filePath) {
        int count = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            br.readLine();
            while (br.readLine() != null) {
                count++;
            }
        } catch (IOException e) {
            System.err.println("Erreur lors de la lecture du fichier des patients : " + filePath);
        }
        return count;
    }

    private double calculateTotalReceived(String filePath) {
        double total = 0.0;
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            br.readLine();
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length > 4) {
                    total += Double.parseDouble(parts[4].trim());
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Erreur lors du calcul des montants reçus : " + filePath);
        }
        return total;
    }

    private int countRendezVous(String filePath) {
        int count = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            br.readLine();
            while (br.readLine() != null) {
                count++;
            }
        } catch (IOException e) {
            System.err.println("Erreur lors de la lecture du fichier des rendez-vous : " + filePath);
        }
        return count;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SecretaireFrame::new);
    }
}
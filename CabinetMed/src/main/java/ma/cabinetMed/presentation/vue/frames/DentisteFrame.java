package ma.cabinetMed.presentation.vue.frames;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DentisteFrame extends JFrame {

    // Couleurs du thème (identique aux autres frames)
    private static final Color PRIMARY_COLOR = new Color(176, 195, 195); // Couleur principale
    private static final Color BACKGROUND_COLOR = new Color(245, 247, 250); // Couleur de fond
    private static final Color TEXT_COLOR = new Color(84, 110, 110); // Couleur du texte
    private static final Color BUTTON_HOVER_COLOR = new Color(150, 170, 170); // Couleur au survol

    public DentisteFrame() {
        setTitle("Dentiste Dashboard");
        setSize(1400, 900);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panneau principal
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BACKGROUND_COLOR);

        // Panneau latéral (menu de navigation)
        JPanel sidePanel = createStyledSidePanel();
        mainPanel.add(sidePanel, BorderLayout.WEST);

        // Panneau supérieur (entête)
        JPanel headerPanel = createHeaderPanel();
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Panneau central (statistiques et rendez-vous)
        JPanel contentPanel = createContentPanel();
        mainPanel.add(contentPanel, BorderLayout.CENTER);

        add(mainPanel);
        setVisible(true);
    }

    private JPanel createStyledSidePanel() {
        JPanel sidePanel = new JPanel();
        sidePanel.setLayout(new BoxLayout(sidePanel, BoxLayout.Y_AXIS));
        sidePanel.setBackground(PRIMARY_COLOR);
        sidePanel.setPreferredSize(new Dimension(240, getHeight()));

        // Logo et nom de l'application
        JPanel logoPanel = new JPanel();
        logoPanel.setBackground(PRIMARY_COLOR);
        logoPanel.setMaximumSize(new Dimension(240, 150)); // Augmenter la hauteur pour le logo agrandi
        ImageIcon logoIcon = new ImageIcon("C:\\Users\\Aya Ibrahimi\\Desktop\\CabinetMed\\src\\main\\resources\\images\\logo-nbg.png");
        Image resizedImage = logoIcon.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH); // Logo agrandi
        ImageIcon resizedIcon = new ImageIcon(resizedImage);

        JLabel logoLabel = new JLabel(resizedIcon);
        logoPanel.add(logoLabel);

        JLabel appNameLabel = new JLabel("");
        appNameLabel.setFont(new Font("Arial", Font.BOLD, 22));
        appNameLabel.setForeground(Color.WHITE);
        appNameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        logoPanel.add(appNameLabel);

        sidePanel.add(logoPanel);
        sidePanel.add(Box.createVerticalStrut(30));

        // Menu items avec icônes
        String[] menuItems = {"Dashboard", "Gestion Medical", "Patients", "Situation Financiere"};
        Class<?>[] frameClasses = {DentisteFrame.class, MedicalDashboardFrame.class, PatientFrame.class, FinanceFrame.class};
        ImageIcon[] icons = {
                new ImageIcon("C:\\Users\\Aya Ibrahimi\\Desktop\\CabinetMed\\src\\main\\java\\ma\\cabinetMed\\presentation\\vue\\pics\\dashboard.png"),
                new ImageIcon("C:\\Users\\Aya Ibrahimi\\Desktop\\CabinetMed\\src\\main\\java\\ma\\cabinetMed\\presentation\\vue\\pics\\medical.png"),
                new ImageIcon("C:\\Users\\Aya Ibrahimi\\Desktop\\CabinetMed\\src\\main\\java\\ma\\cabinetMed\\presentation\\vue\\pics\\patients.png"),
                new ImageIcon("C:\\Users\\Aya Ibrahimi\\Desktop\\CabinetMed\\src\\main\\java\\ma\\cabinetMed\\presentation\\vue\\pics\\finance.png")
        };

        for (int i = 0; i < menuItems.length; i++) {
            JButton menuButton = new JButton(menuItems[i], icons[i]) {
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

                    // Texte et icône
                    g2.setColor(Color.WHITE);
                    FontMetrics metrics = g2.getFontMetrics();
                    int x = (getWidth() - metrics.stringWidth(getText())) / 2;
                    int y = ((getHeight() - metrics.getHeight()) / 2) + metrics.getAscent();
                    g2.drawString(getText(), x, y);

                    // Dessiner l'icône
                    ImageIcon icon = (ImageIcon) getIcon();
                    if (icon != null) {
                        Image img = icon.getImage();
                        g2.drawImage(img, 10, (getHeight() - icon.getIconHeight()) / 2, this);
                    }

                    g2.dispose();
                }

                @Override
                public Dimension getPreferredSize() {
                    return new Dimension(200, 50); // Taille uniforme des boutons
                }
            };

            menuButton.setAlignmentX(Component.CENTER_ALIGNMENT);
            menuButton.setFont(new Font("Arial", Font.PLAIN, 16));
            menuButton.setFocusPainted(false);
            menuButton.setBorderPainted(false);
            menuButton.setContentAreaFilled(false);
            menuButton.setIconTextGap(10);
            menuButton.setHorizontalAlignment(SwingConstants.LEFT);

            int index = i;
            menuButton.addActionListener(e -> {
                try {
                    JFrame frame = (JFrame) frameClasses[index].getDeclaredConstructor().newInstance();
                    frame.setVisible(true);
                    this.dispose();
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Erreur lors de l'ouverture de " + menuItems[index], "Erreur", JOptionPane.ERROR_MESSAGE);
                }
            });

            sidePanel.add(menuButton);
            sidePanel.add(Box.createVerticalStrut(15));
        }

        return sidePanel;
    }

    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setPreferredSize(new Dimension(getWidth(), 80));

        JLabel welcomeLabel = new JLabel("Good Morning, Dr. John", SwingConstants.LEFT);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 24));
        welcomeLabel.setForeground(Color.WHITE);
        welcomeLabel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        headerPanel.add(welcomeLabel, BorderLayout.WEST);

        return headerPanel;
    }

    private JPanel createContentPanel() {
        JPanel contentPanel = new JPanel(new GridLayout(2, 1, 20, 20));
        contentPanel.setBackground(BACKGROUND_COLOR);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Panneau des statistiques hebdomadaires
        JPanel weeklyStatsPanel = new JPanel(new GridLayout(1, 4, 20, 20));
        weeklyStatsPanel.setBackground(BACKGROUND_COLOR);

        String[] stats = {"Total Patients", "Phone Calls", "Appointments", "Unread Mails"};
        int[] statsValues = {17, 7, 14, 15};
        Color[] statColors = {new Color(43, 90, 83), new Color(43, 90, 83), new Color(43, 90, 83), new Color(43, 90, 83)};

        for (int i = 0; i < stats.length; i++) {
            JPanel statCard = new JPanel();
            statCard.setLayout(new BorderLayout());
            statCard.setBackground(statColors[i]);
            statCard.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(50, 50, 50), 2),
                    BorderFactory.createEmptyBorder(5, 5, 5, 5)));

            JLabel statLabel = new JLabel(stats[i], SwingConstants.CENTER);
            statLabel.setForeground(Color.WHITE);
            statLabel.setFont(new Font("Arial", Font.PLAIN, 16));

            JLabel statValue = new JLabel(String.valueOf(statsValues[i]), SwingConstants.CENTER);
            statValue.setForeground(Color.WHITE);
            statValue.setFont(new Font("Arial", Font.BOLD, 24));

            statCard.add(statLabel, BorderLayout.NORTH);
            statCard.add(statValue, BorderLayout.CENTER);

            weeklyStatsPanel.add(statCard);
        }

        // Panneau central (tableau des rendez-vous)
        JPanel appointmentsPanel = new JPanel(new BorderLayout());
        appointmentsPanel.setBackground(BACKGROUND_COLOR);
        appointmentsPanel.setBorder(BorderFactory.createTitledBorder("My Appointments"));

        String[] columnNames = {"ID", "Date/Heure", "Id Patient", "Dentiste", "Motif"};
        Object[][] data;

        List<Object[]> appointmentsList = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("myFileBase" + File.separator+"rendezvous.txt"))) {
            String line;
            br.readLine();
            while ((line = br.readLine()) != null) {
                String[] rowData = line.split(",");
                if (rowData.length == 5) {
                    appointmentsList.add(rowData);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        data = appointmentsList.toArray(new Object[0][0]);
        DefaultTableModel tableModel = new DefaultTableModel(data, columnNames);
        JTable appointmentsTable = new JTable(tableModel) {
            @Override
            public Component prepareRenderer(javax.swing.table.TableCellRenderer renderer, int row, int column) {
                Component component = super.prepareRenderer(renderer, row, column);
                if (row % 2 == 0) {
                    component.setBackground(new Color(240, 240, 240));
                } else {
                    component.setBackground(Color.WHITE);
                }
                if (isRowSelected(row)) {
                    component.setBackground(new Color(100, 150, 200));
                    component.setForeground(Color.WHITE);
                } else {
                    component.setForeground(Color.BLACK);
                }
                return component;
            }
        };

        appointmentsTable.setRowHeight(30);
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < appointmentsTable.getColumnCount(); i++) {
            appointmentsTable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        appointmentsTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        appointmentsTable.getTableHeader().setBackground(new Color(43, 90, 83));
        appointmentsTable.getTableHeader().setForeground(Color.WHITE);

        JScrollPane tableScrollPane = new JScrollPane(appointmentsTable);
        appointmentsPanel.add(tableScrollPane, BorderLayout.CENTER);

        contentPanel.add(weeklyStatsPanel);
        contentPanel.add(appointmentsPanel);

        return contentPanel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(DentisteFrame::new);
    }
}
package ma.cabinetMed.presentation.vue.frames;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class AgendaFrame extends JFrame {

    private JTable agendaTable;
    private DefaultTableModel tableModel;
    private JPanel formPanel;
    private static final String FILE_PATH = "myFileBase" +File.separator+"rendezvous.txt";

    // Couleurs du thème
    private static final Color PRIMARY_COLOR = new Color(176, 195, 195); // Couleur principale
    private static final Color BACKGROUND_COLOR = new Color(245, 247, 250); // Couleur de fond
    private static final Color TEXT_COLOR = new Color(84, 110, 110); // Couleur du texte
    private static final Color BUTTON_HOVER_COLOR = new Color(150, 170, 170); // Couleur au survol
    private static final Color TABLE_ROW_COLOR_1 = new Color(240, 248, 255); // Couleur de ligne alternée 1
    private static final Color TABLE_ROW_COLOR_2 = new Color(220, 230, 240); // Couleur de ligne alternée 2

    public AgendaFrame() {
        setTitle("Agenda Hebdomadaire");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1400, 900);
        setLocationRelativeTo(null);

        // Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BACKGROUND_COLOR);

        // Top Panel (Date Navigation)
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(PRIMARY_COLOR);
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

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

        JLabel title = new JLabel("Agenda");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setForeground(Color.WHITE);

        sidebar.add(Box.createVerticalStrut(20)); // Space before logo
        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(20)); // Space after logo
        sidebar.add(title);
        sidebar.add(Box.createVerticalStrut(30)); // Space after title

        // Sidebar Menu Buttons
        String[] menuItems = {"Dashboard", "Rendez vous", "Patient", "Comptabilité"};
        Class<?>[] frameClasses = {SecretaireFrame.class, AgendaFrame.class, PatientFrame.class, ComptabiliteFrame.class};

        for (int i = 0; i < menuItems.length; i++) {
            String item = menuItems[i];
            Class<?> frameClass = frameClasses[i];

            JButton button = createMenuButton(item, frameClass);
            sidebar.add(Box.createVerticalStrut(10)); // Espace entre les boutons
            sidebar.add(button);
        }

        // Table for Agenda (Center)
        String[] columns = {"ID", "Date", "Heure", "ID Patient", "ID Dentiste", "Motif"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Cells are not editable
            }
        };
        agendaTable = new JTable(tableModel);
        agendaTable.setRowHeight(30);
        agendaTable.setFont(new Font("Arial", Font.PLAIN, 14));

        // Alternance des couleurs des lignes
        agendaTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? TABLE_ROW_COLOR_1 : TABLE_ROW_COLOR_2); // Alternance de couleurs
                }
                return c;
            }
        });

        JScrollPane scrollPane = new JScrollPane(agendaTable);

        // Button to add a new rendez-vous
        JButton btnAddNewRendezVous = createStyledButton("Ajouter un Nouveau Rendez-vous");
        btnAddNewRendezVous.addActionListener(e -> showFormPanel());

        // Button to delete a selected rendez-vous
        JButton btnDeleteRendezVous = createStyledButton("Supprimer le Rendez-vous Sélectionné");
        btnDeleteRendezVous.addActionListener(e -> deleteSelectedRendezVous());

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.add(btnAddNewRendezVous);
        buttonPanel.add(btnDeleteRendezVous);

        // Add Components to Main Panel
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(sidebar, BorderLayout.WEST);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Load data from the file
        loadRendezVous(FILE_PATH);

        // Add Main Panel to Frame
        add(mainPanel);
        setVisible(true);
    }

    private JButton createMenuButton(String text, Class<?> frameClass) {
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

        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setFont(new Font("Arial", Font.PLAIN, 16));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);

        // Effet de survol
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(BUTTON_HOVER_COLOR); // Couleur plus foncée au survol
                button.repaint();
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(PRIMARY_COLOR); // Retour à la couleur principale
                button.repaint();
            }
        });

        // Action du bouton
        button.addActionListener(e -> {
            try {
                JFrame frame = (JFrame) frameClass.getDeclaredConstructor().newInstance();
                frame.setVisible(true);
                this.dispose();
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Erreur lors de l'ouverture de " + text, "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        });

        return button;
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(PRIMARY_COLOR);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);

        // Animation de survol
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(BUTTON_HOVER_COLOR); // Couleur plus foncée au survol
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(PRIMARY_COLOR); // Retour à la couleur principale
            }
        });

        return button;
    }

    private void loadRendezVous(String filePath) {
        tableModel.setRowCount(0);
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line = reader.readLine(); // Skip header
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 5) {
                    String dateTime = parts[1];
                    String date = dateTime.split("T")[0];
                    String time = dateTime.split("T")[1];

                    tableModel.addRow(new Object[]{
                            parts[0], // ID
                            date,     // Date
                            time,     // Heure
                            parts[2], // ID Patient
                            parts[3], // ID Dentiste
                            parts[4]  // Motif
                    });
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Erreur lors du chargement des rendez-vous : " + e.getMessage(),
                    "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showFormPanel() {
        formPanel = new JPanel(new GridLayout(7, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Formulaire d'ajout de rendez-vous"));
        formPanel.setBackground(BACKGROUND_COLOR);

        JTextField txtId = new JTextField();
        JTextField txtDate = new JTextField();
        JTextField txtTime = new JTextField();
        JTextField txtPatientId = new JTextField();
        JTextField txtDentistId = new JTextField();
        JTextField txtMotif = new JTextField();

        formPanel.add(new JLabel("ID:"));
        formPanel.add(txtId);
        formPanel.add(new JLabel("Date (YYYY-MM-DD):"));
        formPanel.add(txtDate);
        formPanel.add(new JLabel("Heure (HH:mm):"));
        formPanel.add(txtTime);
        formPanel.add(new JLabel("ID Patient:"));
        formPanel.add(txtPatientId);
        formPanel.add(new JLabel("ID Dentiste:"));
        formPanel.add(txtDentistId);
        formPanel.add(new JLabel("Motif:"));
        formPanel.add(txtMotif);

        JButton btnConfirm = createStyledButton("Confirmer l'ajout");
        btnConfirm.addActionListener(e -> addRendezVous(txtId, txtDate, txtTime, txtPatientId, txtDentistId, txtMotif));
        formPanel.add(new JLabel());
        formPanel.add(btnConfirm);

        JPanel mainPanel = (JPanel) getContentPane().getComponent(0);
        mainPanel.add(formPanel, BorderLayout.SOUTH);

        revalidate();
        repaint();
    }

    private void addRendezVous(JTextField txtId, JTextField txtDate, JTextField txtTime, JTextField txtPatientId, JTextField txtDentistId, JTextField txtMotif) {
        String id = txtId.getText();
        String date = txtDate.getText();
        String time = txtTime.getText();
        String patientId = txtPatientId.getText();
        String dentistId = txtDentistId.getText();
        String motif = txtMotif.getText();

        // Validation des champs
        if (id.isEmpty() || date.isEmpty() || time.isEmpty() || patientId.isEmpty() || dentistId.isEmpty() || motif.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tous les champs doivent être remplis.", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Validation de la date
        try {
            LocalDate.parse(date, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "Format de date invalide. Utilisez YYYY-MM-DD.", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Validation de l'heure
        if (!time.matches("^([01]?[0-9]|2[0-3]):[0-5][0-9]$")) {
            JOptionPane.showMessageDialog(this, "Format d'heure invalide. Utilisez HH:mm.", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }

        tableModel.addRow(new Object[]{id, date, time, patientId, dentistId, motif});
        saveRendezVousToFile(id, date, time, patientId, dentistId, motif);

        txtId.setText("");
        txtDate.setText("");
        txtTime.setText("");
        txtPatientId.setText("");
        txtDentistId.setText("");
        txtMotif.setText("");

        formPanel.setVisible(false);
    }

    private void saveRendezVousToFile(String id, String date, String time, String patientId, String dentistId, String motif) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            writer.write(id + "," + date + "T" + time + "," + patientId + "," + dentistId + "," + motif);
            writer.newLine();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Erreur lors de l'enregistrement du rendez-vous : " + e.getMessage(),
                    "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteSelectedRendezVous() {
        int selectedRow = agendaTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Veuillez sélectionner un rendez-vous à supprimer.", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Êtes-vous sûr de vouloir supprimer ce rendez-vous ?", "Confirmation", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            tableModel.removeRow(selectedRow);
            saveAllRendezVousToFile();
        }
    }

    private void saveAllRendezVousToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            writer.write("ID,Date,ID Patient,ID Dentiste,Motif\n"); // Écrire l'en-tête
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                String id = (String) tableModel.getValueAt(i, 0);
                String date = (String) tableModel.getValueAt(i, 1);
                String time = (String) tableModel.getValueAt(i, 2);
                String patientId = (String) tableModel.getValueAt(i, 3);
                String dentistId = (String) tableModel.getValueAt(i, 4);
                String motif = (String) tableModel.getValueAt(i, 5);
                writer.write(id + "," + date + "T" + time + "," + patientId + "," + dentistId + "," + motif);
                writer.newLine();
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Erreur lors de la sauvegarde des rendez-vous : " + e.getMessage(),
                    "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AgendaFrame::new);
    }
}
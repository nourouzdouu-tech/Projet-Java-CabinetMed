package ma.cabinetMed.presentation.vue.frames;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.util.Vector;

public class FinanceFrame extends JFrame {
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private final String[] columnNames = {"ID", "Patient", "Date", "Reste", "Recu", "Acte", "Praticien", "Status"};
    private final String[] statusOptions = {"en cours", "terminé"};

    // Couleurs du thème
    private static final Color PRIMARY_COLOR = new Color(176, 195, 195); // Couleur principale
    private static final Color BACKGROUND_COLOR = new Color(245, 247, 250); // Couleur de fond
    private static final Color TEXT_COLOR = new Color(84, 110, 110); // Couleur du texte
    private static final Color BUTTON_HOVER_COLOR = new Color(150, 170, 170); // Couleur au survol

    public FinanceFrame() {
        setTitle("Gestion Financière");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1400, 900);
        setLayout(new BorderLayout());

        // Panneau latéral (menu de navigation)
        JPanel sidePanel = createStyledSidePanel();
        add(sidePanel, BorderLayout.WEST);

        // Barre de recherche et bouton d'ajout
        JPanel topBar = createTopBar();
        add(topBar, BorderLayout.NORTH);

        // Tableau des données
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 7;
            }
        };

        table = new JTable(tableModel);
        table.setRowHeight(25);
        table.getColumnModel().getColumn(7).setCellEditor(new DefaultCellEditor(new JComboBox<>(statusOptions)));

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Charger les données depuis le fichier
        loadDataFromFile("myFileBase" + File.separator + "SituationsFinancieres.txt");

        // Filtrer les données en temps réel
        setupSearchFilter();
    }

    private JPanel createStyledSidePanel() {
        JPanel sidePanel = new JPanel();
        sidePanel.setLayout(new BoxLayout(sidePanel, BoxLayout.Y_AXIS));
        sidePanel.setBackground(PRIMARY_COLOR);
        sidePanel.setPreferredSize(new Dimension(200, getHeight()));

        // Panneau logo
        JPanel logoPanel = new JPanel();
        logoPanel.setBackground(PRIMARY_COLOR);
        logoPanel.setMaximumSize(new Dimension(250, 150));

        ImageIcon logoIcon = new ImageIcon("C:\\Users\\Aya Ibrahimi\\Desktop\\CabinetMed\\src\\main\\resources\\images\\logo-nbg.png");
        Image resizedImage = logoIcon.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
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

        // Boutons du menu
        String[] menuItems = {"Dashboard", "Gestion Medical", "Patients", "Situation Financiere"};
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
                        g2.setColor(BUTTON_HOVER_COLOR);
                    } else {
                        g2.setColor(PRIMARY_COLOR);
                    }
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);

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
                    return new Dimension(180, 40);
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

        return sidePanel;
    }

    private JPanel createTopBar() {
        JPanel topBar = new JPanel(new GridBagLayout());
        topBar.setBackground(PRIMARY_COLOR);
        topBar.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Contraintes pour le positionnement
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Label "Rechercher :"
        JLabel searchLabel = new JLabel("Rechercher : ");
        searchLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        searchLabel.setForeground(Color.WHITE);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;
        topBar.add(searchLabel, gbc);

        // Champ de recherche
        searchField = new JTextField();
        searchField.setPreferredSize(new Dimension(200, 30));
        searchField.setFont(new Font("Arial", Font.PLAIN, 14));
        searchField.setBorder(BorderFactory.createLineBorder(new Color(118, 140, 140), 1));

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1;
        topBar.add(searchField, gbc);

        // Bouton "Ajouter"
        JButton addButton = new JButton("Ajouter") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Fond du bouton
                if (getModel().isRollover()) {
                    g2.setColor(BUTTON_HOVER_COLOR);
                } else {
                    g2.setColor(PRIMARY_COLOR);
                }
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);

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
                return new Dimension(120, 40);
            }
        };

        addButton.setFont(new Font("Arial", Font.BOLD, 14));
        addButton.setFocusPainted(false);
        addButton.setBorderPainted(false);
        addButton.setContentAreaFilled(false);
        addButton.addActionListener(e -> showAddFinanceForm());

        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.weightx = 0;
        topBar.add(addButton, gbc);

        return topBar;
    }

    private void loadDataFromFile(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            br.readLine();
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                Vector<Object> row = new Vector<>();
                for (int i = 0; i < columnNames.length; i++) {
                    if (i < data.length) {
                        row.add(data[i]);
                    } else if (i == 7) {
                        row.add("en cours");
                    } else {
                        row.add("");
                    }
                }
                tableModel.addRow(row);
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Erreur lors du chargement des données : " + e.getMessage(),
                    "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void setupSearchFilter() {
        searchField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                filterTable();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                filterTable();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                filterTable();
            }
        });
    }

    private void filterTable() {
        String searchText = searchField.getText().toLowerCase();
        DefaultTableModel filteredModel = new DefaultTableModel(columnNames, 0);

        for (int i = 0; i < tableModel.getRowCount(); i++) {
            boolean matches = false;
            for (int j = 0; j < tableModel.getColumnCount(); j++) {
                Object value = tableModel.getValueAt(i, j);
                if (value != null && value.toString().toLowerCase().contains(searchText)) {
                    matches = true;
                    break;
                }
            }
            if (matches) {
                Vector<Object> row = new Vector<>();
                for (int j = 0; j < tableModel.getColumnCount(); j++) {
                    row.add(tableModel.getValueAt(i, j));
                }
                filteredModel.addRow(row);
            }
        }
        table.setModel(filteredModel);
        table.getColumnModel().getColumn(7).setCellEditor(new DefaultCellEditor(new JComboBox<>(statusOptions)));
    }

    private void showAddFinanceForm() {
        JFrame formFrame = new JFrame("Ajouter une Entrée Financière");
        formFrame.setSize(400, 400);
        formFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        formFrame.setLocationRelativeTo(null);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        formPanel.setBackground(BACKGROUND_COLOR);

        // Contraintes pour le positionnement
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        // Ajouter les champs du formulaire
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("ID:"), gbc);

        gbc.gridx = 1;
        JTextField idField = new JTextField(20);
        formPanel.add(idField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Patient:"), gbc);

        gbc.gridx = 1;
        JTextField patientField = new JTextField(20);
        formPanel.add(patientField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Date:"), gbc);

        gbc.gridx = 1;
        JTextField dateField = new JTextField(20);
        formPanel.add(dateField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        formPanel.add(new JLabel("Reste:"), gbc);

        gbc.gridx = 1;
        JTextField resteField = new JTextField(20);
        formPanel.add(resteField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        formPanel.add(new JLabel("Recu:"), gbc);

        gbc.gridx = 1;
        JTextField recuField = new JTextField(20);
        formPanel.add(recuField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 5;
        formPanel.add(new JLabel("Acte:"), gbc);

        gbc.gridx = 1;
        JTextField acteField = new JTextField(20);
        formPanel.add(acteField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 6;
        formPanel.add(new JLabel("Praticien:"), gbc);

        gbc.gridx = 1;
        JTextField praticienField = new JTextField(20);
        formPanel.add(praticienField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 7;
        formPanel.add(new JLabel("Status:"), gbc);

        gbc.gridx = 1;
        JComboBox<String> statusComboBox = new JComboBox<>(statusOptions);
        formPanel.add(statusComboBox, gbc);

        // Boutons Enregistrer et Annuler
        gbc.gridx = 0;
        gbc.gridy = 8;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;

        JButton saveButton = new JButton("Enregistrer");
        saveButton.addActionListener(e -> {
            try {
                // Récupérer les valeurs des champs
                String id = idField.getText();
                String patient = patientField.getText();
                String date = dateField.getText();
                String reste = resteField.getText();
                String recu = recuField.getText();
                String acte = acteField.getText();
                String praticien = praticienField.getText();
                String status = (String) statusComboBox.getSelectedItem();

                // Vérifier que tous les champs sont remplis
                if (id.isEmpty() || patient.isEmpty() || date.isEmpty() || reste.isEmpty() || recu.isEmpty() || acte.isEmpty() || praticien.isEmpty()) {
                    JOptionPane.showMessageDialog(formFrame, "Tous les champs doivent être remplis", "Erreur", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Ajouter la nouvelle entrée à la table
                Vector<Object> row = new Vector<>();
                row.add(id);
                row.add(patient);
                row.add(date);
                row.add(reste);
                row.add(recu);
                row.add(acte);
                row.add(praticien);
                row.add(status);
                tableModel.addRow(row);

                // Enregistrer dans le fichier
                saveDataToFile("myFileBase" + File.separator + "SituationsFinancieres.txt", row);

                // Fermer le formulaire
                formFrame.dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(formFrame, "Erreur lors de l'ajout de l'entrée : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        });

        JButton cancelButton = new JButton("Annuler");
        cancelButton.addActionListener(e -> formFrame.dispose());

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(BACKGROUND_COLOR);
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        formFrame.add(formPanel, BorderLayout.CENTER);
        formFrame.add(buttonPanel, BorderLayout.SOUTH);
        formFrame.setVisible(true);
    }

    private void saveDataToFile(String filePath, Vector<Object> row) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) {
            String line = String.join(",", row.toArray(new String[0]));
            writer.write(line);
            writer.newLine();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Erreur lors de l'enregistrement des données : " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FinanceFrame frame = new FinanceFrame();
            frame.setVisible(true);
        });
    }
}
package ma.cabinetMed.presentation.vue.frames;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.util.Vector;

public class ComptabiliteFrame extends JFrame {
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private final String[] columnNames = {"ID", "Patient", "Date", "Reste", "Recu", "Acte", "Praticien", "Status"};
    private final String[] statusOptions = {"en cours", "terminé"};

    // Couleurs du thème (identique aux autres frames)
    private static final Color PRIMARY_COLOR = new Color(176, 195, 195); // Couleur principale
    private static final Color BACKGROUND_COLOR = new Color(245, 247, 250); // Couleur de fond
    private static final Color TEXT_COLOR = new Color(84, 110, 110); // Couleur du texte
    private static final Color BUTTON_HOVER_COLOR = new Color(150, 170, 170); // Couleur au survol

    public ComptabiliteFrame() {
        setTitle("Gestion Financière");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1400, 900);
        setLayout(new BorderLayout());

        // Panneau latéral (menu de navigation)
        JPanel sidePanel = createStyledSidePanel();
        add(sidePanel, BorderLayout.WEST);

        // Barre de recherche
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
        loadDataFromFile("myFileBase" +File.separator+"SituationsFinancieres.txt");

        // Filtrer les données en temps réel
        setupSearchFilter();

        addAddButton(topBar);
    }

    private JPanel createStyledSidePanel() {
        JPanel sidePanel = new JPanel();
        sidePanel.setLayout(new BoxLayout(sidePanel, BoxLayout.Y_AXIS));
        sidePanel.setBackground(PRIMARY_COLOR);
        sidePanel.setPreferredSize(new Dimension(200, getHeight()));

        // Panneau logo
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

        // Boutons du menu
        String[] menuItems = {"Dashboard", "Rendez Vous", "Patient", "Comptabilite"};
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

        return sidePanel;
    }

    private JPanel createTopBar() {
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(PRIMARY_COLOR);
        topBar.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel searchLabel = new JLabel("Rechercher : ");
        searchLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        searchLabel.setForeground(Color.WHITE);

        searchField = new JTextField();
        searchField.setPreferredSize(new Dimension(200, 30));
        searchField.setFont(new Font("Arial", Font.PLAIN, 14));
        searchField.setBorder(BorderFactory.createLineBorder(new Color(118, 140, 140), 1));

        topBar.add(searchLabel, BorderLayout.WEST);
        topBar.add(searchField, BorderLayout.CENTER);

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

    private void addAddButton(JPanel topBar) {
        // Créer le bouton "Ajouter"
        JButton addButton = new JButton("Ajouter");
        addButton.setFont(new Font("Arial", Font.PLAIN, 14));
        addButton.addActionListener(e -> addNewRow());

        // Ajouter le bouton au panneau supérieur
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.add(addButton);
        topBar.add(buttonPanel, BorderLayout.EAST);
    }

    private void addNewRow() {
        // Prompt the user for input
        String id = JOptionPane.showInputDialog(this, "Id:");
        String patient = JOptionPane.showInputDialog(this, "Patient:");
        String date = JOptionPane.showInputDialog(this, "Date:");
        String reste = JOptionPane.showInputDialog(this, "Reste:");
        String recu = JOptionPane.showInputDialog(this, "Recu:");
        String acte = JOptionPane.showInputDialog(this, "Acte:");
        String praticien = JOptionPane.showInputDialog(this, "Praticien:");

        // Ajouter les données saisies dans une nouvelle ligne
        Vector<Object> newRow = new Vector<>();
        newRow.add(id);
        newRow.add(patient);
        newRow.add(date);
        newRow.add(reste);
        newRow.add(recu);
        newRow.add(acte);
        newRow.add(praticien);
        newRow.add("en cours");  // Valeur par défaut pour la colonne "Status"

        tableModel.addRow(newRow);

        // Sauvegarder les données dans le fichier
        saveDataToFile("myFileBase" +File.separator+"SituationsFinancieres.txt");
    }

    private void saveDataToFile(String filePath) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath, false))) {
            // Écrire les en-têtes
            bw.write(String.join(",", columnNames));
            bw.newLine();

            // Écrire les données du tableau
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                Vector<Object> row = new Vector<>();
                for (int j = 0; j < tableModel.getColumnCount(); j++) {
                    row.add(tableModel.getValueAt(i, j));
                }
                StringBuilder rowString = new StringBuilder();
                for (int j = 0; j < row.size(); j++) {
                    rowString.append(row.get(j).toString());
                    if (j < row.size() - 1) {
                        rowString.append(",");
                    }
                }

                bw.write(rowString.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Erreur lors de la sauvegarde des données : " + e.getMessage(),
                    "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ComptabiliteFrame frame = new ComptabiliteFrame();
            frame.setVisible(true);
        });
    }
}
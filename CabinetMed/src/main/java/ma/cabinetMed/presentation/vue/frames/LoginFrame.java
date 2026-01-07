package ma.cabinetMed.presentation.vue.frames;

import ma.cabinetMed.config.AppFactory;
import ma.cabinetMed.model.Utilisateur;
import ma.cabinetMed.repository.api.Exceptions.DaoException;

import javax.swing.*;
import javax.swing.border.AbstractBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.RoundRectangle2D;

public class LoginFrame extends JFrame {
    private JTextField txtEmail;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private static final Color PRIMARY_COLOR = new Color(176, 195, 195); // Nouvelle couleur principale (B0C3C3)
    private static final Color BACKGROUND_COLOR = new Color(245, 247, 250); // Couleur de fond (F5F7FA)
    private static final Color TEXT_COLOR = new Color(84, 110, 110); // Nouvelle couleur du texte (546E6E)
    private static final Color BUTTON_HOVER_COLOR = new Color(150, 170, 170); // Couleur du bouton au survol (plus foncée)

    public LoginFrame() {
        initComponents();
        setTitle("BoSourire - Authentification");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 500); // Taille de la fenêtre ajustée
        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true);
    }

    private void initComponents() {
        JPanel pnlMain = new JPanel(new BorderLayout(10, 20));
        pnlMain.setBackground(BACKGROUND_COLOR);
        pnlMain.setBorder(BorderFactory.createEmptyBorder(20, 30, 30, 30));

        // Header Panel avec le titre "Connexion"
        JPanel pnlHeader = new JPanel(new FlowLayout(FlowLayout.CENTER));
        pnlHeader.setOpaque(false);

        JLabel lblTitle = new JLabel("Connexion");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 28)); // Police plus grande
        lblTitle.setForeground(PRIMARY_COLOR); // Couleur du titre
        pnlHeader.add(lblTitle);

        // Input Panel avec les champs de saisie
        JPanel pnlInputs = new JPanel(new GridLayout(4, 1, 10, 15)); // Espacement augmenté
        pnlInputs.setOpaque(false);

        JLabel lblEmail = new JLabel("Username");
        lblEmail.setForeground(TEXT_COLOR);
        lblEmail.setFont(new Font("Arial", Font.BOLD, 16)); // Police plus grande

        txtEmail = createStyledTextField();

        JLabel lblPassword = new JLabel("Mot de passe");
        lblPassword.setForeground(TEXT_COLOR);
        lblPassword.setFont(new Font("Arial", Font.BOLD, 16)); // Police plus grande

        txtPassword = createStyledPasswordField();

        pnlInputs.add(lblEmail);
        pnlInputs.add(txtEmail);
        pnlInputs.add(lblPassword);
        pnlInputs.add(txtPassword);

        // Button Panel avec le bouton de connexion
        JPanel pnlButton = new JPanel(new FlowLayout(FlowLayout.CENTER));
        pnlButton.setOpaque(false);

        btnLogin = createStyledButton("Se connecter");
        btnLogin.addActionListener(new LoginActionListener());
        pnlButton.add(btnLogin);

        // Assemblage des panels
        pnlMain.add(pnlHeader, BorderLayout.NORTH);
        pnlMain.add(pnlInputs, BorderLayout.CENTER);
        pnlMain.add(pnlButton, BorderLayout.SOUTH);

        setContentPane(pnlMain);
    }

    private JTextField createStyledTextField() {
        JTextField field = new JTextField(25); // Largeur augmentée
        field.setForeground(TEXT_COLOR);
        field.setBackground(Color.WHITE);
        field.setFont(new Font("Arial", Font.PLAIN, 16)); // Police plus grande
        field.setBorder(BorderFactory.createCompoundBorder(
                new RoundBorder(25, new Color(189, 195, 199)), // Bordure arrondie
                BorderFactory.createEmptyBorder(12, 20, 12, 20) // Padding augmenté
        ));
        return field;
    }

    private JPasswordField createStyledPasswordField() {
        JPasswordField field = new JPasswordField(25); // Largeur augmentée
        field.setForeground(TEXT_COLOR);
        field.setBackground(Color.WHITE);
        field.setFont(new Font("Arial", Font.PLAIN, 16)); // Police plus grande
        field.setBorder(BorderFactory.createCompoundBorder(
                new RoundBorder(25, new Color(189, 195, 199)), // Bordure arrondie
                BorderFactory.createEmptyBorder(12, 20, 12, 20) // Padding augmenté
        ));
        return field;
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Ombre douce
                g2.setColor(new Color(0, 0, 0, 30));
                g2.fillRoundRect(2, 3, getWidth() - 4, getHeight() - 4, 30, 30);

                // Fond du bouton
                g2.setColor(getModel().isRollover() ? BUTTON_HOVER_COLOR : PRIMARY_COLOR);
                g2.fillRoundRect(0, 0, getWidth() - 2, getHeight() - 2, 30, 30);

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
                return new Dimension(250, 55); // Taille du bouton augmentée
            }
        };

        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 18)); // Police plus grande
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setRolloverEnabled(true);

        return button;
    }

    class RoundBorder extends AbstractBorder {
        private final int radius;
        private final Color color;

        public RoundBorder(int radius, Color color) {
            this.radius = radius;
            this.color = color;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.draw(new RoundRectangle2D.Float(x, y, width - 1, height - 1, radius, radius));
            g2.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(10, 20, 10, 20);
        }
    }

    private class LoginActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String username = txtEmail.getText().trim();
            String password = new String(txtPassword.getPassword());
            try {
                Utilisateur user = AppFactory.getUtilisateurController().getUtilisateurByUsername(username);
                if (user != null && user.getPassword().equals(password)) {
                    JOptionPane.showMessageDialog(LoginFrame.this, "Bienvenue " + user.getNom() + " !");

                    // Fermer la fenêtre de connexion
                    LoginFrame.this.dispose();

                    // Ouvrir une nouvelle fenêtre (par exemple, FinanceFrame)
                    new DentisteFrame(); // Remplacez FinanceFrame par la fenêtre souhaitée
                } else {
                    JOptionPane.showMessageDialog(LoginFrame.this, "Nom d'utilisateur ou mot de passe incorrect", "Erreur", JOptionPane.ERROR_MESSAGE);
                }
            } catch (DaoException ex) {
                JOptionPane.showMessageDialog(LoginFrame.this, "Erreur d'accès aux données", "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        new LoginFrame();
    }
}
package main;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;

public class MainFrame extends JFrame {
    private GestionEtudiants gestion = new GestionEtudiants();
    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField nomField, noteField;

    public MainFrame() {
        setTitle("Gestion des Étudiants");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // === PANNEAU PRINCIPAL ===
        JPanel panel = new JPanel(new BorderLayout(10, 10));

        // --- Partie haute : formulaire
        JPanel formPanel = new JPanel();
        formPanel.add(new JLabel("Nom :"));
        nomField = new JTextField(10);
        formPanel.add(nomField);

        formPanel.add(new JLabel("Note :"));
        noteField = new JTextField(5);
        formPanel.add(noteField);

        JButton addButton = new JButton("Ajouter");
        addButton.addActionListener(this::ajouterEtudiant);
        formPanel.add(addButton);

        panel.add(formPanel, BorderLayout.NORTH);

        // --- Partie centrale : tableau
        tableModel = new DefaultTableModel(new Object[]{"Nom", "Note"}, 0);
        table = new JTable(tableModel);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        // --- Partie basse : boutons
        JPanel buttonPanel = new JPanel();
        JButton loadButton = new JButton("Charger");
        JButton saveButton = new JButton("Sauvegarder");

        loadButton.addActionListener(e -> chargerEtudiants());
        saveButton.addActionListener(e -> sauvegarderEtudiants());

        buttonPanel.add(loadButton);
        buttonPanel.add(saveButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        add(panel);
    }

    private void ajouterEtudiant(ActionEvent e) {
        try {
            String nom = nomField.getText();
            double note = Double.parseDouble(noteField.getText());
            Etudiant etu = new Etudiant(nom, note);
            gestion.ajouterEtudiant(etu);
            tableModel.addRow(new Object[]{nom, note});
            nomField.setText("");
            noteField.setText("");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Veuillez entrer une note valide !", "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void chargerEtudiants() {
        gestion.chargerDepuisFichier();
        tableModel.setRowCount(0);
        for (Etudiant e : gestion.getListeEtudiants()) {
            tableModel.addRow(new Object[]{e.getNom(), e.getNote()});
        }
        JOptionPane.showMessageDialog(this, "Données chargées !");
    }

    private void sauvegarderEtudiants() {
        gestion.sauvegarderDansFichier();
        JOptionPane.showMessageDialog(this, "Données sauvegardées !");
    }
}

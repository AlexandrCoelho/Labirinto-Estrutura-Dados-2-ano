package ui.swing;

import ui.swing.theme.Theme;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

import static javax.swing.SwingUtilities.invokeLater;

public class InputPanel extends JPanel {

    private final JLabel promptLabel;
    private final JPanel controlsPanel;
    private final JTextField textField;
    private final JButton submitButton;
    private final JTextArea playerListDisplay; // New: Shows added players
    private final JButton startButton;         // New: Starts the game

    public InputPanel() {
        setLayout(new BorderLayout());
        setBackground(Theme.BG_DARK);
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        promptLabel = new JLabel("Waiting...");
        promptLabel.setFont(Theme.FONT_UI);
        promptLabel.setForeground(Theme.TEXT_MAIN);
        promptLabel.setHorizontalAlignment(SwingConstants.CENTER);
        promptLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        add(promptLabel, BorderLayout.NORTH);

        controlsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        controlsPanel.setBackground(Theme.BG_DARK);
        add(controlsPanel, BorderLayout.CENTER);

        // Text Input Components (Hidden by default)
        textField = new JTextField(20);
        textField.setFont(Theme.FONT_MONO);
        textField.setBackground(Theme.BG_PANEL);
        textField.setForeground(Theme.TEXT_MAIN);
        textField.setCaretColor(Theme.TEXT_MAIN);

        submitButton = createStyledButton("Add Player"); // Renamed for clarity in Lobby context, dynamic otherwise

        // Lobby Components
        playerListDisplay = new JTextArea(3, 40);
        playerListDisplay.setEditable(false);
        playerListDisplay.setFont(Theme.FONT_MONO);
        playerListDisplay.setBackground(Theme.BG_DARK);
        playerListDisplay.setForeground(Theme.TEXT_MUTED);
        playerListDisplay.setBorder(BorderFactory.createLineBorder(Theme.TEXT_MUTED));
        playerListDisplay.setVisible(false);

        startButton = createStyledButton("START GAME");
        startButton.setBackground(new Color(0, 100, 0)); // Dark Green
        startButton.setVisible(false);
    }

    public void showTextInput(String prompt, ActionListener onSubmit) {
        clear();
        promptLabel.setText(prompt);
        submitButton.setText("Submit"); // Reset text

        // Setup text field
        controlsPanel.add(textField);
        controlsPanel.add(submitButton);
        textField.setText("");

        // Remove old listeners
        for (var l : submitButton.getActionListeners()) submitButton.removeActionListener(l);
        for (var l : textField.getActionListeners()) textField.removeActionListener(l); // for Enter key

        ActionListener wrapper = e -> onSubmit.actionPerformed(e);
        submitButton.addActionListener(wrapper);
        textField.addActionListener(wrapper);

        revalidate();
        repaint();

        invokeLater(textField::requestFocusInWindow);
    }

    /**
     * Specialized UI for the Lobby (Adding multiple players).
     */
    public void showLobby(String prompt, ActionListener onAdd, ActionListener onStart) {
        clear();
        promptLabel.setText(prompt);
        submitButton.setText("Add Player");

        // Layout for Lobby
        controlsPanel.add(textField);
        controlsPanel.add(submitButton);
        controlsPanel.add(Box.createHorizontalStrut(20)); // Spacer
        controlsPanel.add(startButton);

        // Show list below (We need to add it to the main panel, not controls flow)
        add(playerListDisplay, BorderLayout.SOUTH);
        playerListDisplay.setText("Players joined: None");
        playerListDisplay.setVisible(true);
        startButton.setVisible(true);

        textField.setText("");

        // Clean Listeners
        for (var l : submitButton.getActionListeners()) submitButton.removeActionListener(l);
        for (var l : textField.getActionListeners()) textField.removeActionListener(l);
        for (var l : startButton.getActionListeners()) startButton.removeActionListener(l);

        // Add Listener
        ActionListener addWrapper = e -> {
            onAdd.actionPerformed(e);
            textField.setText(""); // Clear after adding
            textField.requestFocusInWindow();
        };

        submitButton.addActionListener(addWrapper);
        textField.addActionListener(addWrapper);
        startButton.addActionListener(onStart);

        revalidate();
        repaint();
        invokeLater(textField::requestFocusInWindow);
    }


    public void showOptions(String prompt, Object[] options, ActionListener onSelect) {
        clear();
        promptLabel.setText(prompt);

        for (int i = 0; i < options.length; i++) {
            Object opt = options[i];
            String text = opt.toString();

            // If it looks like a menu "1", "2", try to be smarter or just show button
            JButton btn = createStyledButton(text);
            final int index = i; // capture index
            btn.addActionListener(e -> {
                // Create new event with original option object as source
                java.awt.event.ActionEvent newEvent = new java.awt.event.ActionEvent(
                        opt,
                        java.awt.event.ActionEvent.ACTION_PERFORMED,
                        e.getActionCommand()
                );
                onSelect.actionPerformed(newEvent);
            });
            controlsPanel.add(btn);
        }

        revalidate();
        repaint();
    }

    private void clear() {
        controlsPanel.removeAll();
        remove(playerListDisplay); // Ensure list is removed from BorderLayout.SOUTH
        revalidate();
        repaint();
    }

    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(Theme.FONT_UI);
        btn.setBackground(Theme.BG_PANEL);
        btn.setForeground(Theme.TEXT_MAIN);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.TEXT_MUTED),
                BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Simple hover effect
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(Theme.TEXT_MUTED);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(Theme.BG_PANEL);
            }
        });

        return btn;
    }

    public String getInputText() {
        return textField.getText();
    }
}

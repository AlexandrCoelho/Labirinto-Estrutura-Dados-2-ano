package ui.swing;

import ui.swing.rpg.RPGPanel;
import ui.swing.theme.Theme;

import javax.swing.*;
import javax.swing.text.DefaultCaret;
import java.awt.*;

public class GameWindow extends JFrame {

    private final JTextArea textArea;
    private final GraphPanel graphPanel;
    private final RPGPanel rpgPanel;
    private final InputPanel inputPanel;
    private final JTabbedPane tabbedPane;
    private final CardLayout rootLayout;
    private final JPanel rootPanel;
    private final JPanel gameContainer; // Holds SplitPane + Input
        private final JPanel menuContainer; // Holds the Modern Menu
        private final JPanel editorContainer; // Holds the Visual Editor
        private EditorPanel editorToolbar;
    
        public GameWindow() {
            super("Maze Game - RPG Edition");
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setSize(1200, 850);
            setLocationRelativeTo(null);
    
            // Root Panel with CardLayout
            rootLayout = new CardLayout();
            rootPanel = new JPanel(rootLayout);
            setContentPane(rootPanel);
    
            // --- GAME CONTAINER (The existing layout) ---
            gameContainer = new JPanel(new BorderLayout());
            gameContainer.setBackground(Theme.BG_DARK);
    
            // --- Left Side: Console ---
            textArea = new JTextArea();
            textArea.setEditable(false);
            textArea.setFont(Theme.FONT_MONO);
            textArea.setBackground(Theme.BG_PANEL);
            textArea.setForeground(Theme.TEXT_MAIN);
            textArea.setMargin(new Insets(10, 10, 10, 10));
    
            DefaultCaret caret = (DefaultCaret) textArea.getCaret();
            caret.setUpdatePolicy(DefaultCaret.ALWAYS_UPDATE);
    
            JScrollPane scrollPane = new JScrollPane(textArea);
            scrollPane.setBorder(BorderFactory.createLineBorder(Theme.BG_DARK));
            scrollPane.setPreferredSize(new Dimension(350, 700));
    
            // --- Right Side: Views (Tabs) ---
            tabbedPane = new JTabbedPane();
            tabbedPane.setBackground(Theme.BG_DARK);
            tabbedPane.setForeground(Theme.TEXT_MAIN);
    
            // Tab 1: Graph View (Original)
            graphPanel = new GraphPanel();
            tabbedPane.addTab("Graph View", graphPanel);
    
            // Tab 2: RPG View (New)
            rpgPanel = new RPGPanel();
            tabbedPane.addTab("RPG Mode (2D)", rpgPanel);
    
            // Default to RPG
            tabbedPane.setSelectedIndex(1);
    
            JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, scrollPane, tabbedPane);
            splitPane.setDividerLocation(350);
            splitPane.setDividerSize(5);
            splitPane.setBackground(Theme.BG_DARK);
    
            gameContainer.add(splitPane, BorderLayout.CENTER);
    
            // --- Bottom: Input ---
            inputPanel = new InputPanel();
            gameContainer.add(inputPanel, BorderLayout.SOUTH);
    
            // --- MENU CONTAINER ---
            menuContainer = new JPanel();
            menuContainer.setLayout(new BoxLayout(menuContainer, BoxLayout.Y_AXIS));
            menuContainer.setBackground(Theme.BG_DARK);
            
            // --- EDITOR CONTAINER ---
            editorContainer = new JPanel(new BorderLayout());
            editorContainer.setBackground(Theme.BG_DARK);
            // It will share the graphPanel, but we need to re-parent it or use a separate one?
            // Using a separate GraphPanel for editor is safer to avoid conflict with Game Tab.
            // But reusing allows seamless transition. 
            // Let's assume we use the SAME graphPanel but re-parent it? No, simpler to create a new one or just use one for editor.
            // Let's use the EXISTING graphPanel instance but when showEditor is called, we assume the user is "editing".
            // Actually, for simplicity, I will add a `getEditorGraph()` method or just reuse the logic.
            // For now, let's keep Editor separate.
            
            // Add all to root
            rootPanel.add(menuContainer, "MENU");
            rootPanel.add(gameContainer, "GAME");
            rootPanel.add(editorContainer, "EDITOR");
    
            setVisible(true);
        }
        
        public void setupEditor(EditorPanel toolbar, GraphPanel editorGraph) {
            this.editorToolbar = toolbar;
            editorContainer.removeAll();
            editorContainer.add(toolbar, BorderLayout.NORTH);
            editorContainer.add(editorGraph, BorderLayout.CENTER);
            editorContainer.revalidate();
        }
        
        public void showEditor() {
            rootLayout.show(rootPanel, "EDITOR");
        }
        public void showMenu(Object[] options, java.awt.event.ActionListener onSelect) {
        menuContainer.removeAll();

        // Logo / Title
        JLabel title = new JLabel("Jogo do SKIP");
        title.setFont(Theme.FONT_UI.deriveFont(48f));
        title.setForeground(Theme.PLAYER_2);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        menuContainer.add(Box.createVerticalGlue());
        menuContainer.add(title);
        menuContainer.add(Box.createVerticalStrut(50));

        for (Object opt : options) {
            String text = opt.toString();
            // Clean up text "1. Play" -> "PLAY"
            if (text.contains(".")) {
                text = text.substring(text.indexOf(".") + 1).trim().toUpperCase();
            }

            JButton btn = new JButton(text);
            btn.setFont(Theme.FONT_UI.deriveFont(24f));
            btn.setAlignmentX(Component.CENTER_ALIGNMENT);
            btn.setMaximumSize(new Dimension(300, 60));
            btn.setBackground(Theme.BG_PANEL);
            btn.setForeground(Theme.TEXT_MAIN);
            btn.setFocusPainted(false);

            // Hover
            btn.addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseEntered(java.awt.event.MouseEvent evt) {
                    btn.setBackground(Theme.TEXT_MUTED);
                }

                public void mouseExited(java.awt.event.MouseEvent evt) {
                    btn.setBackground(Theme.BG_PANEL);
                }
            });

            btn.addActionListener(e -> {
                // Create new event with original option object as source
                java.awt.event.ActionEvent newEvent = new java.awt.event.ActionEvent(
                        opt,
                        java.awt.event.ActionEvent.ACTION_PERFORMED,
                        e.getActionCommand()
                );
                onSelect.actionPerformed(newEvent);
            });

            menuContainer.add(btn);
            menuContainer.add(Box.createVerticalStrut(20));
        }

        menuContainer.add(Box.createVerticalGlue());

        rootLayout.show(rootPanel, "MENU");
        menuContainer.revalidate();
        menuContainer.repaint();
    }

    public void showGame() {
        rootLayout.show(rootPanel, "GAME");
    }

    public void focusGraphView() {
        tabbedPane.setSelectedIndex(0);
    }

    public GraphPanel getGraphPanel() {
        return graphPanel;
    }

    public RPGPanel getRpgPanel() {
        return rpgPanel;
    }

    public InputPanel getInputPanel() {
        return inputPanel;
    }

    public void appendText(String text) {
        SwingUtilities.invokeLater(() -> {
            textArea.append(text + "\n");
        });
    }

    public void clear() {
        SwingUtilities.invokeLater(() -> {
            textArea.setText("");
        });
    }
}
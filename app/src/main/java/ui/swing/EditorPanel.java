package ui.swing;

import ui.swing.theme.Theme;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class EditorPanel extends JPanel {

    private final JButton addRoomBtn;
    private final JButton removeRoomBtn;
    private final JButton connectBtn;
    private final JButton disconnectBtn;
    private final JButton saveBtn;
    private final JButton exitBtn;
    private final JLabel statusLabel;

    public EditorPanel(ActionListener onAdd, ActionListener onRemove, ActionListener onConnect, 
                       ActionListener onDisconnect, ActionListener onSave, ActionListener onExit) {
        
        setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));
        setBackground(Theme.BG_PANEL);
        setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Theme.TEXT_MUTED));

        addRoomBtn = createButton("Add Room", onAdd);
        removeRoomBtn = createButton("Delete Room", onRemove);
        connectBtn = createButton("Connect", onConnect);
        disconnectBtn = createButton("Disconnect", onDisconnect);
        saveBtn = createButton("Save Map", onSave);
        exitBtn = createButton("Exit", onExit);

        add(addRoomBtn);
        add(removeRoomBtn);
        add(connectBtn);
        add(disconnectBtn);
        add(Box.createHorizontalStrut(20));
        add(saveBtn);
        add(exitBtn);
        
        statusLabel = new JLabel("Select a room to edit.");
        statusLabel.setForeground(Theme.TEXT_MAIN);
        statusLabel.setFont(Theme.FONT_UI);
        add(Box.createHorizontalStrut(20));
        add(statusLabel);
    }

    private JButton createButton(String text, ActionListener action) {
        JButton btn = new JButton(text);
        btn.setFont(Theme.FONT_UI);
        btn.setBackground(Theme.BG_DARK);
        btn.setForeground(Theme.TEXT_MAIN);
        btn.addActionListener(action);
        return btn;
    }
    
    public void setStatus(String text) {
        statusLabel.setText(text);
    }
}

package launcher.workshop;

import customexceptions.EmptyCollectionException;
import dataio.importer.IDataHuman;
import domain.graph.IRoom;
import domain.graph.Maze;
import domain.graph.Room;
import domain.graph.RoomType;
import domain.graph.resolutions.NormalResolution;
import ui.swing.EditorPanel;
import ui.swing.GameWindow;
import ui.swing.GraphPanel;
import ui.swing.SwingGameUI;
import ui.swing.SwingDataHuman;

import javax.swing.*;
import java.awt.*;

public class VisualMapEditor {

    private final IDataHuman input;
    private final Maze maze;
    private final GameWindow window;
    private final GraphPanel graphPanel;
    
    private IRoom selectedRoom;

    public VisualMapEditor(IDataHuman input, Maze maze, GameWindow window) {
        this.input = input;
        this.maze = maze;
        this.window = window;
        this.graphPanel = new GraphPanel(); // Dedicated graph panel for editing
    }

    public void openEditor() {
        // Setup Callbacks
        graphPanel.setEditorCallbacks(
            room -> {
                this.selectedRoom = room;
                updateStatus("Selected: " + room.getId());
            },
            point -> {
                this.selectedRoom = null;
                updateStatus("Ready.");
            }
        );

        // Setup Toolbar
        EditorPanel toolbar = new EditorPanel(
            e -> addRoom(),
            e -> removeRoom(),
            e -> {
                try {
                    connectRooms();
                } catch (EmptyCollectionException ex) {
                    throw new RuntimeException(ex);
                }
            },
            e -> disconnectRooms(),
            e -> saveMap(),
            e -> exitEditor()
        );
        
        // Initial Render
        graphPanel.updateState(maze, null); // No players in editor
        graphPanel.startPhysics(); // Start Animation
        
        // Switch View
        window.setupEditor(toolbar, graphPanel);
        window.showEditor();
        updateStatus("Editor Mode Active.");
        
        // We need to keep this thread alive or allow the Swing Event Dispatch Thread to handle it.
        // Since the main loop calls openMenu() -> openEditor(), and expects a return Maze,
        // we have a problem: This visual editor is event-driven, not a while loop!
        
        // Solution: We block here until "Exit" is clicked.
        waitForExit();
        
        graphPanel.stopPhysics(); // Stop Animation
    }

    private final Object exitLock = new Object();
    
    private void waitForExit() {
        synchronized (exitLock) {
            try {
                exitLock.wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    
    private void exitEditor() {
        synchronized (exitLock) {
            exitLock.notifyAll();
        }
    }

    private void updateStatus(String msg) {
        // We'd need to pass this to EditorPanel, but for now just print or ignore
        // Actually I can store reference to toolbar if I refactor openEditor
    }

    private void addRoom() {
        String id = input.getString("New Room ID:");
        if (id == null || id.isEmpty()) return;
        
        try {
            Room r = new Room(id, RoomType.NORMAL, new NormalResolution());
            maze.addRoom(r);
            refreshGraph();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(window, "Error: " + e.getMessage());
        }
    }

    private void removeRoom() {
        if (selectedRoom == null) {
            JOptionPane.showMessageDialog(window, "Select a room first!");
            return;
        }
        try {
            maze.removeRoom(selectedRoom.getId());
            selectedRoom = null;
            refreshGraph();
        } catch (EmptyCollectionException e) {
            e.printStackTrace();
        }
    }

    private void connectRooms() throws EmptyCollectionException {
        if (selectedRoom == null) {
            JOptionPane.showMessageDialog(window, "Select 'From' room first!");
            return;
        }
        
        String toId = input.getString("Connect " + selectedRoom.getId() + " to (ID):");
        IRoom toRoom = maze.getRoom(toId);
        
        if (toRoom != null) {
            maze.addHallway(selectedRoom, toRoom, new domain.events.implementations.NoneEvent());
            refreshGraph();
        } else {
             JOptionPane.showMessageDialog(window, "Target room not found.");
        }
    }
    
    private void disconnectRooms() {
         // Similar logic
    }

    private void saveMap() {
        // Logic handled by MapManager after return, but we can signal validity
        JOptionPane.showMessageDialog(window, "Map updated in memory. Exit to save to file.");
    }
    
    private void refreshGraph() {
        graphPanel.updateState(maze, null);
    }
}

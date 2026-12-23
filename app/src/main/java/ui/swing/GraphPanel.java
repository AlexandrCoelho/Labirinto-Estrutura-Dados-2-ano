package ui.swing;

import domain.character.Player;
import domain.graph.Hallway;
import domain.graph.IRoom;
import domain.graph.Maze;
import domain.graph.RoomType;
import ui.swing.layout.GraphPhysics;
import ui.swing.theme.Theme;
import customexceptions.EmptyCollectionException;
import utilitiesImpl.adt.listas.UnorderedListADT;
import utilitiesImpl.arraylists.ArrayUnorderedList;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Line2D;
import java.util.Iterator;
import java.util.Map;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.function.Consumer;

public class GraphPanel extends JPanel {

    private Maze maze;
    private UnorderedListADT<Player> playersList = new ArrayUnorderedList<>();
    private Map<String, Point> positions;
    private final GraphPhysics physics;
    
    // Editor State
    private IRoom selectedRoom;
    private IRoom hoveredRoom;
    private Consumer<IRoom> onRoomSelect;
    private Consumer<Point> onBackgroundClick;
    private Timer physicsTimer;
    private boolean isEditorMode = false;

    public GraphPanel() {
        setBackground(Theme.BG_DARK);
        this.physics = new GraphPhysics();
        
        // Mouse Interaction
        MouseAdapter ma = new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (positions == null) return;
                
                // Check Collision
                IRoom hit = getRoomAt(e.getPoint());
                
                if (hit != null) {
                    selectedRoom = hit;
                    if (onRoomSelect != null) onRoomSelect.accept(hit);
                } else {
                    selectedRoom = null;
                    if (onBackgroundClick != null) onBackgroundClick.accept(e.getPoint());
                }
                repaint();
            }

            @Override
            public void mouseMoved(MouseEvent e) {
                if (positions == null) return;
                IRoom hit = getRoomAt(e.getPoint());
                if (hit != hoveredRoom) {
                    hoveredRoom = hit;
                    repaint(); // Only repaint on change
                }
            }
        };
        
        addMouseListener(ma);
        addMouseMotionListener(ma);
        
        // Physics Timer (60 FPS)
        this.physicsTimer = new Timer(16, e -> {
            if (this.maze != null && getWidth() > 0 && getHeight() > 0) {
                 this.positions = physics.calculateLayout(this.maze, getWidth(), getHeight());
                 repaint();
            }
        });
    }
    
    public void startPhysics() {
        this.physicsTimer.start();
    }

    public void stopPhysics() {
        this.physicsTimer.stop();
    }
    
    private IRoom getRoomAt(Point click) {
        if (positions == null || maze == null) return null;
        
        int radius = 15; // 30px size / 2
        
        Iterator<IRoom> rooms = maze.getAllRoom();
        while (rooms.hasNext()) {
            IRoom r = rooms.next();
            Point p = positions.get(r.getId());
            if (p != null && p.distance(click) < radius) {
                return r;
            }
        }
        return null;
    }

    public void setEditorCallbacks(Consumer<IRoom> onSelect, Consumer<Point> onBg) {
        this.onRoomSelect = onSelect;
        this.onBackgroundClick = onBg;
        this.isEditorMode = true;
    }

    public void updateState(Maze maze, Iterator<Player> players) {
        this.maze = maze;

        this.playersList = new ArrayUnorderedList<>();
        if (players != null) {
            while (players.hasNext()) {
                playersList.addToRear(players.next());
            }
        }

        // Recalculate layout only if new or needed
        // For smoother animation, this should run on a timer, but we do one pass per turn here
        if (maze != null) {
            this.positions = physics.calculateLayout(maze, getWidth(), getHeight());
        }

        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (maze == null || positions == null) return;

        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        // 1. Draw Hallways
        try {
            g2d.setStroke(new BasicStroke(2f));
            g2d.setColor(Theme.HALLWAY);

            Iterator<Hallway> hallways = maze.getHallwayList();
            while (hallways.hasNext()) {
                Hallway h = hallways.next();
                Point p1 = positions.get(h.getRoomA().getId());
                Point p2 = positions.get(h.getRoomB().getId());

                if (p1 != null && p2 != null) {
                    g2d.draw(new Line2D.Double(p1.x, p1.y, p2.x, p2.y));
                    
                    // Draw Event Label on Hallway
                    if (h.getEvent() != null && h.getEvent().getType() != domain.events.EventType.NONE) {
                        int midX = (p1.x + p2.x) / 2;
                        int midY = (p1.y + p2.y) / 2;
                        
                        g2d.setFont(Theme.FONT_UI.deriveFont(9f));
                        g2d.setColor(Color.YELLOW);
                        String eventText = h.getEvent().getType().toString();
                        g2d.drawString(eventText, midX, midY);
                    }
                }
            }
        } catch (EmptyCollectionException e) {
        }

        // 2. Draw Rooms
        Iterator<IRoom> rooms = maze.getAllRoom();
        while (rooms.hasNext()) {
            IRoom room = rooms.next();
            Point p = positions.get(room.getId());
            if (p == null) continue;

            int size = 30;
            int offset = size / 2;

            // Determine Color
            Color roomColor = Theme.ROOM_NORMAL;
            if (room.getType() == RoomType.ENTRANCE) roomColor = Theme.ROOM_ENTRANCE;
            if (room.getType() == RoomType.TREASURE) roomColor = Theme.ROOM_EXIT;
            if (room.getType() == RoomType.ENIGMA) roomColor = new Color(189, 147, 249); // Purple for Enigma
            if (room.getType() == RoomType.LEVER) roomColor = new Color(255, 184, 108);  // Orange for Lever

            // Draw Glow
            if (room.equals(selectedRoom)) {
                g2d.setColor(Color.WHITE);
                g2d.setStroke(new BasicStroke(3));
                g2d.drawOval(p.x - offset - 6, p.y - offset - 6, size + 12, size + 12);
            }
            
            g2d.setColor(new Color(roomColor.getRed(), roomColor.getGreen(), roomColor.getBlue(), 50));
            g2d.fillOval(p.x - offset - 4, p.y - offset - 4, size + 8, size + 8);

            // Draw Fill
            g2d.setColor(roomColor);
            g2d.fillOval(p.x - offset, p.y - offset, size, size);

            // Draw ID
            g2d.setColor(Theme.BG_DARK);
            g2d.setFont(Theme.FONT_UI.deriveFont(Font.BOLD, 11f));
            FontMetrics fm = g2d.getFontMetrics();
            int w = fm.stringWidth(room.getId());
            g2d.drawString(room.getId(), p.x - (w / 2), p.y + (fm.getAscent() / 3));
            
            // Draw Room Type Below
            g2d.setColor(Theme.TEXT_MUTED);
            g2d.setFont(Theme.FONT_UI.deriveFont(9f));
            String typeStr = room.getType().toString();
            int tw = g2d.getFontMetrics().stringWidth(typeStr);
            g2d.drawString(typeStr, p.x - (tw / 2), p.y + offset + 12);
        }

        // 3. Draw Players
        if (!playersList.isEmpty()) {
            int pIndex = 0;
            for (Player player : playersList) {
                IRoom room = player.getCurrentRoom();
                Point p = positions.get(room.getId());

                if (p != null) {
                    // Offset players slightly if multiple in same room (simple logic)
                    int shift = pIndex * 10;

                    Color pColor = (pIndex % 2 == 0) ? Theme.PLAYER_1 : Theme.PLAYER_2;

                    g2d.setColor(pColor);
                    g2d.fillOval(p.x - 15 + shift, p.y - 30, 10, 10);

                    g2d.setColor(Color.WHITE);
                    g2d.setFont(Theme.FONT_UI.deriveFont(10f));
                    g2d.drawString(player.getName(), p.x - 20 + shift, p.y - 35);
                }
                pIndex++;
            }
        }
    }
}
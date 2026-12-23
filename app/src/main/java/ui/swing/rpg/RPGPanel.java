package ui.swing.rpg;

import domain.character.Player;
import domain.graph.IRoom;
import domain.graph.Maze;
import domain.graph.RoomType; // Added
import engine.PlayerQueue;
import ui.swing.theme.Theme;
import customexceptions.EmptyCollectionException;
import utilitiesImpl.adt.listas.UnorderedListADT;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class RPGPanel extends JPanel implements ActionListener {

    private final int TILE_SIZE = AssetManager.TILE_SIZE;
    private final int COLS = 15;
    private final int ROWS = 11;
    private final int WIDTH = COLS * TILE_SIZE;
    private final int HEIGHT = ROWS * TILE_SIZE;

    // Game Loop
    private final Timer timer;
    private Player cameraTarget; // The player currently being viewed/controlled
    private Maze currentMaze;
    private java.util.List<Player> allPlayersList = new java.util.ArrayList<>();
    private int focusedPlayerIndex = 0;

    // Position Tracking (Independent for each player)
    private final Map<Player, Point> playerPositions = new HashMap<>();
    // Velocity map for autonomous movement
    private final Map<Player, Point> playerVelocities = new HashMap<>();

    private int velocityX = 0;
    private int velocityY = 0;
    private final int SPEED = 4;
    private final java.util.Random random = new java.util.Random();

    // Attack State
    private boolean isAttacking = false;
    private int attackFrame = 0;

    // Map Data
    private IRoom currentRoom;
    private final Map<String, IRoom> doors = new HashMap<>(); // "UP" -> Room

    // Input Callback
    private ActionListener onDoorEnter;

    // Assets
    private final BufferedImage floorImg;
    private final BufferedImage wallImg;
    private final BufferedImage playerImg;
    private final BufferedImage doorImg;

    // Objects
    private final BufferedImage treasureImg;
    private final BufferedImage leverImg;
    private final BufferedImage enigmaImg;

    public RPGPanel() {
        this.setPreferredSize(new Dimension(WIDTH, HEIGHT));
        this.setBackground(Color.BLACK);
        this.setFocusable(true);
        this.addKeyListener(new KeyHandler());

        // Disable Tab focus traversal to use it for player switching
        this.setFocusTraversalKeysEnabled(false);

        // Add Tab KeyBinding (Global for this panel when window is focused)
        InputMap inputMap = getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = getActionMap();

        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_TAB, 0), "cyclePlayer");
        actionMap.put("cyclePlayer", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cyclePlayer();
            }
        });

        // Click to capture focus (Essential for WASD to work)
        this.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mousePressed(java.awt.event.MouseEvent e) {
                requestFocusInWindow();
            }
        });

        // Load Assets
        this.floorImg = AssetManager.getFloor();
        this.wallImg = AssetManager.getWall();
        this.playerImg = AssetManager.getPlayer();
        this.doorImg = AssetManager.getDoor();

        this.treasureImg = AssetManager.getTreasure();
        this.leverImg = AssetManager.getLever(false); // Static for now
        this.enigmaImg = AssetManager.getEnigmaScroll();

        // Start Game Loop (60 FPS)
        this.timer = new Timer(16, this);
        this.timer.start();
    }

    public void setOnDoorEnter(ActionListener listener) {
        this.onDoorEnter = listener;
    }

    public void updateState(Maze maze, Player activePlayer, Iterator<Player> players) {
        this.currentMaze = maze;

        // Refresh player list
        this.allPlayersList.clear();
        if (players != null) {
            while (players.hasNext()) {
                Player p = players.next();
                allPlayersList.add(p);

                // Initialize position if new
                if (!playerPositions.containsKey(p)) {
                    playerPositions.put(p, new Point(WIDTH / 2, HEIGHT / 2));
                }
            }
        }

        // If no camera target set, or target left game, default to active
        if (this.cameraTarget == null || !allPlayersList.contains(this.cameraTarget)) {
            this.cameraTarget = activePlayer;
            // Find index
            if (cameraTarget != null) {
                this.focusedPlayerIndex = allPlayersList.indexOf(cameraTarget);
            }
        }

        if (this.cameraTarget != null) {
            this.currentRoom = this.cameraTarget.getCurrentRoom();
        }

        // Map Neighbors to Doors
        mapDoors();

        repaint();
    }

    private void mapDoors() {
        doors.clear();
        if (currentMaze == null || currentRoom == null) return;

        try {
            Iterator<IRoom> neighbors = currentMaze.getNeighbors(currentRoom);

            int count = 0;
            while (neighbors.hasNext()) {
                IRoom n = neighbors.next();
                if (count == 0) doors.put("UP", n);
                else if (count == 1)
                    doors.put("RIGHT", n);
                else if (count == 2)
                    doors.put("DOWN", n);
                else if (count == 3)
                    doors.put("LEFT", n);
                count++;
            }
        } catch (EmptyCollectionException e) {
            // No neighbors, no doors.
        }
    }

        @Override

        public void actionPerformed(ActionEvent e) {

            updatePhysics();

            

            // Update Attack Animation

            if (isAttacking) {

                attackFrame++;

                

                // Trigger Hit Logic at Frame 5 (Mid-swing)

                if (attackFrame == 5) {

                    checkAttackCollision();

                }

    

                if (attackFrame > 10) { // 10 frames of animation

                    isAttacking = false;

                    attackFrame = 0;

                }

            }

            

            repaint();

        }

    

        private void checkAttackCollision() {

            if (cameraTarget == null || currentRoom == null) return;

            

            Point attackerPos = playerPositions.get(cameraTarget);

            if (attackerPos == null) return;

    

            int attackRange = TILE_SIZE + 20; // 1 tile + buffer

    

            for (Player target : allPlayersList) {

                if (target.equals(cameraTarget)) continue; // Don't hit self

                if (!target.getCurrentRoom().equals(currentRoom)) continue; // Must be in same room

                

                Point targetPos = playerPositions.get(target);

                if (targetPos == null) continue;

                

                // Calculate Distance

                double dist = attackerPos.distance(targetPos);

                

                if (dist < attackRange) {

                    // HIT!

                    target.takeDamage(10); // Deal 10 damage

                    

                    // Visual feedback? (Flash effect could be added later)

                    // System.out.println("Hit " + target.getName() + "!");

                }

            }

        }

    

        private void updatePhysics() {

    
        if (currentRoom == null) return;

        // Iterate over ALL players to update their positions (Independent movement)
        for (Player p : allPlayersList) {

            // We only care about moving players visually if they are in the current room
            if (!p.getCurrentRoom().equals(currentRoom)) continue;

            Point pos = playerPositions.get(p);
            if (pos == null) {
                pos = new Point(WIDTH / 2, HEIGHT / 2);
                playerPositions.put(p, pos);
            }

            int vx = 0, vy = 0;

            if (p.equals(cameraTarget)) {
                // Controlled by Keyboard
                vx = velocityX;
                vy = velocityY;
            } else {
                // Autonomous Wandering (Bots or other players)
                Point vel = playerVelocities.get(p);
                if (vel == null) {
                    vel = new Point(0, 0);
                    playerVelocities.put(p, vel);
                }

                // Randomly change direction (5% chance per frame)
                if (random.nextInt(100) < 5) {
                    vel.x = (random.nextInt(3) - 1) * 2; // -2, 0, 2
                    vel.y = (random.nextInt(3) - 1) * 2;
                }

                // Stop sometimes
                if (random.nextInt(100) < 2) {
                    vel.x = 0;
                    vel.y = 0;
                }

                vx = vel.x;
                vy = vel.y;
                playerVelocities.put(p, vel);
            }

            // Apply Velocity
            pos.x += vx;
            pos.y += vy;

            // Collision with Walls (Keep inside room)
            if (pos.y < TILE_SIZE) pos.y = TILE_SIZE;
            if (pos.x < TILE_SIZE) pos.x = TILE_SIZE;
            if (pos.x > WIDTH - TILE_SIZE * 2) pos.x = WIDTH - TILE_SIZE * 2;
            if (pos.y > HEIGHT - TILE_SIZE * 2) pos.y = HEIGHT - TILE_SIZE * 2;

            // Check Doors (Only for Camera Target currently, to trigger events)
            if (p.equals(cameraTarget)) {
                checkDoorCollision(pos);
            }
        }
    }

    private void checkDoorCollision(Point pos) {
        if (onDoorEnter == null) {
            return;
        }

        // Thresholds
        int center = WIDTH / 2;
        int midH = HEIGHT / 2;

        // NORTH DOOR
        if (doors.containsKey("UP") && pos.y <= TILE_SIZE && Math.abs(pos.x - center) < TILE_SIZE * 2) {
            triggerDoor(doors.get("UP"));
        }
        // SOUTH DOOR
        else if (doors.containsKey("DOWN") && pos.y >= HEIGHT - TILE_SIZE * 2 && Math.abs(pos.x - center) < TILE_SIZE * 2) {
            triggerDoor(doors.get("DOWN"));
        }
        // EAST DOOR
        else if (doors.containsKey("RIGHT") && pos.x >= WIDTH - TILE_SIZE * 2 && Math.abs(pos.y - midH) < TILE_SIZE * 2) {
            triggerDoor(doors.get("RIGHT"));
        }
        // WEST DOOR
        else if (doors.containsKey("LEFT") && pos.x <= TILE_SIZE && Math.abs(pos.y - midH) < TILE_SIZE * 2) {
            triggerDoor(doors.get("LEFT"));
        }
    }

    private void triggerDoor(IRoom target) {
        if (cameraTarget == null) return;

        // Reset physics to avoid multi-trigger
        velocityX = 0;
        velocityY = 0;

        // Reset Visual Position to Center for the NEXT room
        playerPositions.put(cameraTarget, new Point(WIDTH / 2, HEIGHT / 2));

        // Notify Controller
        ActionEvent event = new ActionEvent(target, ActionEvent.ACTION_PERFORMED, "DOOR");
        onDoorEnter.actionPerformed(event);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw Room
        for (int y = 0; y < ROWS; y++) {
            for (int x = 0; x < COLS; x++) {
                // Wall Border
                if (x == 0 || x == COLS - 1 || y == 0 || y == ROWS - 1) {
                    g.drawImage(wallImg, x * TILE_SIZE, y * TILE_SIZE, null);
                } else {
                    g.drawImage(floorImg, x * TILE_SIZE, y * TILE_SIZE, null);
                }
            }
        }

        // Draw Doors
        int midX = (COLS / 2) * TILE_SIZE;
        int midY = (ROWS / 2) * TILE_SIZE;

        if (doors.containsKey("UP")) {
            g.drawImage(doorImg, midX, 0, null);
        }

        if (doors.containsKey("DOWN")) {
            g.drawImage(doorImg, midX, (ROWS - 1) * TILE_SIZE, null);
        }

        if (doors.containsKey("LEFT")) {
            g.drawImage(doorImg, 0, midY, null);
        }

        if (doors.containsKey("RIGHT")) {
            g.drawImage(doorImg, (COLS - 1) * TILE_SIZE, midY, null);
        }

        // Draw Room Objects
        if (currentRoom != null) {
            int centerX = (WIDTH / 2) - (TILE_SIZE / 2);
            int centerY = (HEIGHT / 2) - (TILE_SIZE / 2);

            if (currentRoom.getType() == RoomType.TREASURE) {
                g.drawImage(treasureImg, centerX, centerY, null);

                g.setColor(Color.YELLOW);
                g.drawString("WIN!", centerX, centerY - 10);
            } else if (currentRoom.getType() == RoomType.LEVER) {
                currentRoom.getResolution();
                g.drawImage(leverImg, centerX, centerY, null);
            } else if (currentRoom.getType() == RoomType.ENIGMA) {
                g.drawImage(enigmaImg, centerX, centerY, null);
            }
        }

        // Draw ALL players in the current room using their independent positions
        if (!allPlayersList.isEmpty() && currentRoom != null) {
            for (Player p : allPlayersList) {
                if (p.getCurrentRoom().equals(currentRoom)) {

                    Point pos = playerPositions.get(p);
                    if (pos == null) pos = new Point(WIDTH / 2, HEIGHT / 2);

                    boolean isTarget = p.equals(cameraTarget);

                    // Draw Follower
                    drawFollower(g, p, pos.x, pos.y);

                    // Draw Player
                    drawPlayerCharacter(g, p, pos.x, pos.y, isTarget);

                    if (isTarget) {
                        drawHUD(g, p);
                    }
                }
            }
        }

        // Draw Room Info
        if (currentRoom != null) {
            g.setColor(new Color(0, 0, 0, 150));
            g.fillRoundRect(10, HEIGHT - 40, 200, 30, 10, 10);
            g.setColor(Color.WHITE);
            g.setFont(Theme.FONT_UI);
            g.drawString("Room: " + currentRoom.getId(), 20, HEIGHT - 20);
        }
    }

    private void drawPlayerCharacter(Graphics g, Player p, int x, int y, boolean isMain) {
        // Draw Shadow
        g.setColor(new Color(0, 0, 0, 100));
        g.fillOval(x + 5, y + TILE_SIZE - 5, TILE_SIZE - 10, 5);

        // Draw Body
        g.drawImage(playerImg, x, y, null);

        // Draw Sword 
        Graphics2D g2d = (Graphics2D) g;
        // Only main player attacks visually for now, or we could track attack state per player
        boolean attacking = isMain && isAttacking;
        drawSword(g2d, x, y, attacking);

        // Draw Name
        String name = p.getName();
        g.setFont(Theme.FONT_UI.deriveFont(isMain ? 12f : 10f));
        FontMetrics fm = g.getFontMetrics();
        int nameW = fm.stringWidth(name);
        int nameX = x + (TILE_SIZE / 2) - (nameW / 2);
        int nameY = y - 8;

        // Name Background
        g.setColor(new Color(0, 0, 0, 150));
        g.fillRoundRect(nameX - 2, nameY - 10, nameW + 4, 12, 4, 4);

        g.setColor(isMain ? Color.YELLOW : Color.CYAN);
        g.drawString(name, nameX, nameY);
    }

    private void drawSword(Graphics2D g, int x, int y, boolean swing) {
        int swordX = x + TILE_SIZE - 5;
        int swordY = y + 10;

        AffineTransform old = g.getTransform();

        if (swing) {
            // Attack Rotation Animation
            double angle = Math.toRadians(90 * (attackFrame / 10.0)); // 0 to 90 degrees
            g.rotate(angle, swordX, swordY + 10); // Pivot at handle
        }

        g.setColor(new Color(192, 192, 192)); // Blade Silver
        g.setStroke(new BasicStroke(2));
        g.drawLine(swordX, swordY, swordX + 10, swordY - 10);

        g.setColor(new Color(139, 69, 19)); // Hilt Brown
        g.setStroke(new BasicStroke(3));
        g.drawLine(swordX, swordY, swordX - 3, swordY + 3); // Handle
        g.drawLine(swordX - 2, swordY - 2, swordX + 2, swordY + 2); // Guard

        g.setTransform(old);
    }

    private void drawFollower(Graphics g, Player p, int x, int y) {
        domain.creature.Creature pet = p.getLeadCreature();
        if (pet != null) {
            int petX = x - 20;
            int petY = y + 10;

            // Bobbing animation
            long time = System.currentTimeMillis();
            petY += Math.sin(time / 200.0) * 3;

            // Simple Pet Shape (A Blob/Slime)
            g.setColor(Color.ORANGE);
            g.fillOval(petX, petY, 15, 15);
            g.setColor(Color.BLACK);
            g.drawOval(petX, petY, 15, 15);

            // Eyes
            g.setColor(Color.WHITE);
            g.fillOval(petX + 3, petY + 4, 4, 4);
            g.fillOval(petX + 8, petY + 4, 4, 4);
            g.setColor(Color.BLACK);
            g.fillOval(petX + 4, petY + 5, 2, 2);
            g.fillOval(petX + 9, petY + 5, 2, 2);
        }
    }

    private void drawHUD(Graphics g, Player p) {
        int hudX = 10;
        int hudY = 10;
        int hudW = 200;
        int hudH = 60;

        // Background
        g.setColor(new Color(30, 30, 30, 220));
        g.fillRoundRect(hudX, hudY, hudW, hudH, 10, 10);
        g.setColor(Color.WHITE);
        g.drawRoundRect(hudX, hudY, hudW, hudH, 10, 10);

        // Player Name
        g.setFont(Theme.FONT_UI.deriveFont(Font.BOLD, 14f));
        g.drawString(p.getName(), hudX + 10, hudY + 20);

        // Creature Info
        domain.creature.Creature pet = p.getLeadCreature();
        if (pet != null) {
            g.setFont(Theme.FONT_UI.deriveFont(12f));
            g.drawString("Pet: " + pet.getName(), hudX + 10, hudY + 40);

            // HP Bar
            int barW = 100;
            int barH = 8;
            int barX = hudX + 80;
            int barY = hudY + 45; // slightly below text

            // Adjust text position to be left of bar? No, simplified layout.
            // Let's put HP bar below name.

            g.drawString("HP:", hudX + 10, hudY + 55);

            // Calc Percentage
            double pct = (double) pet.getHealth() / pet.getMaxHealth();
            int fillW = (int) (barW * pct);

            g.setColor(Color.RED.darker());
            g.fillRect(hudX + 40, hudY + 47, barW, barH); // Bg

            g.setColor(Color.GREEN);
            g.fillRect(hudX + 40, hudY + 47, fillW, barH); // Fg

            g.setColor(Color.WHITE);
            g.drawRect(hudX + 40, hudY + 47, barW, barH); // Border
        } else {
            g.setFont(Theme.FONT_UI.deriveFont(Font.ITALIC, 11f));
            g.setColor(Color.LIGHT_GRAY);
            g.drawString("No creatures yet...", hudX + 10, hudY + 40);
        }
    }

    private void cyclePlayer() {
        if (allPlayersList.isEmpty()) return;

        focusedPlayerIndex = (focusedPlayerIndex + 1) % allPlayersList.size();
        this.cameraTarget = allPlayersList.get(focusedPlayerIndex);

        if (this.cameraTarget != null) {
            this.currentRoom = this.cameraTarget.getCurrentRoom();
            mapDoors();
        }
        repaint();
    }

    // Key Handler

    private class KeyHandler extends KeyAdapter {

        @Override

        public void keyPressed(KeyEvent e) {

            int key = e.getKeyCode();


            if (key == KeyEvent.VK_SPACE) {

                isAttacking = true;

                attackFrame = 0;

            }


            if (key == KeyEvent.VK_W || key == KeyEvent.VK_UP) {


                velocityY = -SPEED;
            }

            if (key == KeyEvent.VK_S || key == KeyEvent.VK_DOWN) {
                velocityY = SPEED;
            }

            if (key == KeyEvent.VK_A || key == KeyEvent.VK_LEFT) {
                velocityX = -SPEED;
            }

            if (key == KeyEvent.VK_D || key == KeyEvent.VK_RIGHT) {
                velocityX = SPEED;
            }

        }

        @Override
        public void keyReleased(KeyEvent e) {
            int key = e.getKeyCode();
            if (key == KeyEvent.VK_W || key == KeyEvent.VK_UP) {
                velocityY = 0;
            }

            if (key == KeyEvent.VK_S || key == KeyEvent.VK_DOWN) {
                velocityY = 0;
            }

            if (key == KeyEvent.VK_A || key == KeyEvent.VK_LEFT) {
                velocityX = 0;
            }

            if (key == KeyEvent.VK_D || key == KeyEvent.VK_RIGHT) {
                velocityX = 0;
            }
        }
    }
}

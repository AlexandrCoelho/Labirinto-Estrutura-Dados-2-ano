package ui.swing.layout;

import customexceptions.EmptyCollectionException;
import domain.graph.Hallway;
import domain.graph.IRoom;
import domain.graph.Maze;

import java.awt.*;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;

public class GraphPhysics {

    private final Map<String, Vector2D> positions = new HashMap<>();
    private final Map<String, Vector2D> velocities = new HashMap<>();

    private static class Vector2D {
        double x, y;

        Vector2D(double x, double y) {
            this.x = x;
            this.y = y;
        }
    }

    public Map<String, Point> calculateLayout(Maze maze, int width, int height) {
        if (maze == null) return new HashMap<>();

        initializePositions(maze, width, height);

        // Run simulation for N iterations
        for (int i = 0; i < 200; i++) {
            applyForces(maze, width, height);
        }

        Map<String, Point> renderMap = new HashMap<>();
        for (Map.Entry<String, Vector2D> entry : positions.entrySet()) {
            renderMap.put(entry.getKey(), new Point((int) entry.getValue().x, (int) entry.getValue().y));
        }

        return renderMap;
    }

    private void initializePositions(Maze maze, int width, int height) {
        Iterator<IRoom> rooms = maze.getAllRoom();
        Random rand = new Random();

        while (rooms.hasNext()) {
            IRoom room = rooms.next();

            if (!positions.containsKey(room.getId())) {
                positions.put(room.getId(), new Vector2D(rand.nextInt(width), rand.nextInt(height)));
                velocities.put(room.getId(), new Vector2D(0, 0));
            }
        }
    }

    private void applyForces(Maze maze, int w, int h) {
        double repulsion = 5000;
        double springLength = 100;
        double springK = 0.05;
        double damping = 0.9; // Friction

        try {
            // 1. Repulsion (Coulomb) - All nodes repel
            Iterator<IRoom> it1 = maze.getAllRoom();
            while (it1.hasNext()) {
                IRoom r1 = it1.next();
                Vector2D p1 = positions.get(r1.getId());
                Vector2D v1 = velocities.get(r1.getId());

                // Keep inside bounds force
                Vector2D centerForce = new Vector2D(w / 2.0 - p1.x, h / 2.0 - p1.y);
                v1.x += centerForce.x * 0.005;
                v1.y += centerForce.y * 0.005;

                Iterator<IRoom> it2 = maze.getAllRoom();
                while (it2.hasNext()) {
                    IRoom r2 = it2.next();
                    if (r1.equals(r2)) continue;

                    Vector2D p2 = positions.get(r2.getId());
                    double dx = p1.x - p2.x;
                    double dy = p1.y - p2.y;
                    double distSq = dx * dx + dy * dy;
                    if (distSq < 0.1) distSq = 0.1;

                    double force = repulsion / distSq;
                    double dist = Math.sqrt(distSq);

                    v1.x += (dx / dist) * force;
                    v1.y += (dy / dist) * force;
                }
            }

            // 2. Attraction (Hooke) - Connected nodes attract
            Iterator<Hallway> hallways = maze.getHallwayList();
            while (hallways.hasNext()) {
                Hallway hwy = hallways.next();
                String id1 = hwy.getRoomA().getId();
                String id2 = hwy.getRoomB().getId();

                Vector2D p1 = positions.get(id1);
                Vector2D p2 = positions.get(id2);
                Vector2D v1 = velocities.get(id1);
                Vector2D v2 = velocities.get(id2);

                double dx = p2.x - p1.x;
                double dy = p2.y - p1.y;
                double dist = Math.sqrt(dx * dx + dy * dy);

                double force = (dist - springLength) * springK;

                v1.x += (dx / dist) * force;
                v1.y += (dy / dist) * force;

                v2.x -= (dx / dist) * force;
                v2.y -= (dy / dist) * force;
            }

            // 3. Update Positions
            it1 = maze.getAllRoom();
            while (it1.hasNext()) {
                String id = it1.next().getId();
                Vector2D p = positions.get(id);
                Vector2D v = velocities.get(id);

                v.x *= damping;
                v.y *= damping;

                p.x += v.x;
                p.y += v.y;

                // Hard Bounds
                p.x = Math.max(20, Math.min(w - 20, p.x));
                p.y = Math.max(20, Math.min(h - 20, p.y));
            }

        } catch (EmptyCollectionException e) {
            // ignore
        }
    }
}

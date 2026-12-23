package ui.swing;

import dataio.importer.IDataHuman;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

import static javax.swing.SwingUtilities.invokeLater;

public class SwingDataHuman implements IDataHuman {

    private final GameWindow window;

    public SwingDataHuman(GameWindow window) {
        this.window = window;
    }

    @Override
    public String getString(String msg) {
        AtomicReference<String> result = new AtomicReference<>("");
        CountDownLatch latch = new CountDownLatch(1);

        // Standard Single Input
        invokeLater(() -> {
            window.getInputPanel().showTextInput(msg, e -> {
                result.set(window.getInputPanel().getInputText());
                latch.countDown();
            });
        });

        try {
            latch.await(); // Block game thread
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        return result.get();
    }

    @Override
    public int getNumber(String prompt) {
        while (true) {
            String input = getString(prompt);
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                // Ignore and loop
            }
        }
    }

    @Override
    public <T> T getIdArray(String message, T[] options) {
        if (options == null || options.length == 0) return null;

        // Detect Main Menu Context (Simple string check)
        boolean isMainMenu = message.contains("Main Menu") || message.contains("Choose:");

        AtomicReference<T> result = new AtomicReference<>(null);
        CountDownLatch latch = new CountDownLatch(1);

        invokeLater(() -> {
            if (isMainMenu) {
                // Show Full Screen Menu
                window.showMenu(options, e -> {
                    result.set((T) e.getSource());
                    latch.countDown();
                });
            } else {
                // Ensure we are in Game View for other inputs
                window.showGame();

                // 1. Show Buttons (Standard)
                window.getInputPanel().showOptions(message, options, e -> {
                    result.set((T) e.getSource());
                    latch.countDown();
                });

                // 2. Enable RPG Door Trigger (Alternative)
                if (options.length > 0 && options[0] instanceof domain.graph.IRoom) {
                    window.getRpgPanel().setOnDoorEnter(e -> {
                        domain.graph.IRoom target = (domain.graph.IRoom) e.getSource();

                        // Check if target is in options
                        for (T opt : options) {
                            if (opt.equals(target)) {
                                result.set((T) opt);
                                latch.countDown();
                                return;
                            }
                        }
                    });
                    // Ensure RPG Panel has focus for keys
                    invokeLater(() -> {
                        window.getRpgPanel().requestFocusInWindow();
                    });
                }
            }
        });

        try {
            latch.await();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Cleanup listener (Run on EDT to be safe)
        invokeLater(() -> window.getRpgPanel().setOnDoorEnter(null));

        return result.get();
    }

    @Override
    public <T> T getIdOptions(String message, Iterator<T> options) {
        List<T> list = new ArrayList<>();
        while (options.hasNext()) {
            list.add(options.next());
        }

        if (list.isEmpty()) {
            return null;
        }

        // Safe cast is tricky with generics array, but Object[] works for getIdArray logic
        @SuppressWarnings("unchecked")
        T[] array = (T[]) list.toArray();

        return getIdArray(message, array);
    }
}

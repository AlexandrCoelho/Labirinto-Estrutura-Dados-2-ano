import launcher.Configuration;

public class Main {

    public static void main(String[] args) {
        // Initialize UI and dependencies
        Configuration config = new Configuration();

        // Run game logic in a separate thread to avoid blocking Swing EDT (if applicable) 
        // and to allow Swing to handle events while game waits for input.
        new Thread(() -> {
            try {
                config.mainMenu().start();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }
}


package ui.consola;

/**
 * Facade tracker that aggregates specialized trackers.
 * Keeps backward compatibility with the original tracker API.
 */
public interface IGameTracker extends IGameLifecycleTracker, IPlayerActionTracker, IEnigmaTracker, IEventTracker {
}





package at.fhj.maryamchegini.safeshift;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

// Führt Datenbankoperationen im Hintergrund aus
public class AppExecutors {

    // Erstellt einen Hintergrund-Thread für Datenbankzugriffe
    private static final ExecutorService databaseExecutor =
            Executors.newSingleThreadExecutor();

    // Gibt den Executor für Hintergrundaufgaben zurück
    public static ExecutorService getDatabaseExecutor() {
        return databaseExecutor;
    }
}
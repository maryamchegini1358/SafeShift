package at.fhj.maryamchegini.safeshift;

import android.content.Context;

import androidx.room.Room;

// Verwaltet den Zugriff auf die Room-Datenbank
public class DatabaseClient {

    // Speichert eine gemeinsame Datenbankinstanz
    private static AppDatabase database;

    // Gibt die Datenbankinstanz zurück oder erstellt sie bei Bedarf
    public static AppDatabase getDatabase(Context context) {

        if (database == null) {

            // Erstellt die Room-Datenbank
            database = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "safeshift_database"
                    )
                    .fallbackToDestructiveMigration()
                    .allowMainThreadQueries()
                    .build();
        }

        return database;
    }
}
package at.fhj.maryamchegini.safeshift;

import androidx.room.Database;
import androidx.room.RoomDatabase;

// Definiert die Room-Datenbank der Anwendung

@Database(
        entities = {
                ChecklistEntity.class,
                PatientEntity.class
        },
        version = 3,
        exportSchema = false
)
public abstract class AppDatabase extends RoomDatabase {

    // Stellt den Zugriff auf die Datenbankabfragen bereit
    public abstract ChecklistDao checklistDao();

}

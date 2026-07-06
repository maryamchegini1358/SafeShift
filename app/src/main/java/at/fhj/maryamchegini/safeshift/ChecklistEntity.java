package at.fhj.maryamchegini.safeshift;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

// Definiert die Datenbanktabelle für gespeicherte Checklisten
@Entity(tableName = "checklists")
public class ChecklistEntity {

    // Primärschlüssel mit automatischer ID-Vergabe
    @PrimaryKey(autoGenerate = true)
    public int id;

    public String title;

    public String patientId;

    public String date;
}
package at.fhj.maryamchegini.safeshift;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

// Definiert die Datenbankabfragen für die Checklisten
@Dao
public interface ChecklistDao {

    // Speichert eine neue Checkliste in der Datenbank
    @Insert
    void insert(ChecklistEntity checklist);

    // Liest alle gespeicherten Checklisten in absteigender Reihenfolge
    @Query("SELECT * FROM checklists ORDER BY id DESC")
    List<ChecklistEntity> getAllChecklists();
}
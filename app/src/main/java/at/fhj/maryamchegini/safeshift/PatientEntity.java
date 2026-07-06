package at.fhj.maryamchegini.safeshift;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

// Definiert die Datenbanktabelle für Patienten
@Entity(tableName = "patients")
public class PatientEntity {

    // Primärschlüssel mit automatischer ID-Vergabe
    @PrimaryKey(autoGenerate = true)
    public int id;

    public String patientId;

    public String name;

    public String birthDate;
}
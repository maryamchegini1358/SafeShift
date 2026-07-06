package at.fhj.maryamchegini.safeshift;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;

import java.util.List;

// Zeigt alle gespeicherten Checklisten aus der Room-Datenbank an
public class HistoryActivity extends AppCompatActivity {

    TextView historyText;

    @Override
    // Wird beim Start der Activity automatisch aufgerufen
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        // Verknüpft das TextView mit der Activity
        historyText = findViewById(R.id.historyText);

        // Liest alle gespeicherten Checklisten aus der Datenbank
        List<ChecklistEntity> checklists =
                DatabaseClient
                        .getDatabase(this)
                        .checklistDao()
                        .getAllChecklists();

        if (checklists.isEmpty()) {

            historyText.setText("No saved checklists yet");

        } else {

            // Erstellt den Verlauf aller gespeicherten Checklisten
            StringBuilder historyBuilder = new StringBuilder();

            for (ChecklistEntity checklist : checklists) {

                historyBuilder
                        .append("✓ ")
                        .append(checklist.title)
                        .append("\n")

                        .append("Patient ID: ")
                        .append(checklist.patientId)
                        .append("\n")

                        .append("Date: ")
                        .append(checklist.date)
                        .append("\n\n");
            }

            // Zeigt den erstellten Verlauf auf dem Bildschirm an
            historyText.setText(historyBuilder.toString());
        }
    }
}
package at.fhj.maryamchegini.safeshift;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

// Hauptbildschirm der Anwendung
public class MainActivity extends AppCompatActivity {

    // Navigation buttons for the main menu
    Button startChecklistButton;
    Button historyButton;
    Button settingsButton;

    @Override
    // Wird beim Start der Activity aufgerufen
    protected void onCreate(Bundle savedInstanceState) {
        // Initialisiert die Elternklasse der Activity
        super.onCreate(savedInstanceState);
        // Lädt das Layout des Hauptbildschirms
        setContentView(R.layout.activity_main);

// Verknüpft die Buttons mit den Elementen aus dem XML-Layouts
        startChecklistButton = findViewById(R.id.startChecklistButton);
        historyButton = findViewById(R.id.historyButton);
        settingsButton = findViewById(R.id.settingsButton);

        // Öffnet die entsprechenden Activities über Button-Klicks
        startChecklistButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ChecklistActivity.class);
            startActivity(intent);
        });

        historyButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, HistoryActivity.class);
            startActivity(intent);
        });

        settingsButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SettingsActivity.class);
            startActivity(intent);
        });
    }
}
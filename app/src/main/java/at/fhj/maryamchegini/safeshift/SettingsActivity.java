package at.fhj.maryamchegini.safeshift;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;

// Zeigt die Einstellungsseite der Anwendung an
public class SettingsActivity extends AppCompatActivity {

    @Override
    // Wird beim Start der Activity automatisch aufgerufen
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Lädt das Layout der Einstellungen
        setContentView(R.layout.activity_settings);
    }
}
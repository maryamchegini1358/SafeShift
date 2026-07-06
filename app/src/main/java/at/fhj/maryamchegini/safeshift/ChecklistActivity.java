package at.fhj.maryamchegini.safeshift;

import androidx.activity.result.ActivityResultLauncher;
import androidx.appcompat.app.AppCompatActivity;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import com.journeyapps.barcodescanner.ScanContract;
import com.journeyapps.barcodescanner.ScanOptions;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

// Verwaltet die chirurgische Checkliste, den QR-Code-Scanner,
// die Patientenerkennung und den Beschleunigungssensor.
public class ChecklistActivity extends AppCompatActivity implements SensorEventListener {

    // Buttons zur Bedienung der Checkliste
    Button demoButton, scanQrButton, finishButton;

    // Checkboxen für die einzelnen Checklistenpunkte
    CheckBox check1, check2, check3;

    // Textfelder für Patienten- und Sensorinformationen
    TextView patientInfoText, sensorStatusText;

    // Speichert die aktuell gescannte Patienten-ID
    String scannedPatientId = null;

    // Verwaltet den Zugriff auf die Sensoren
    SensorManager sensorManager;

    // Beschleunigungssensor des Smartphones
    Sensor accelerometer;

    // Registriert den QR-Code-Scanner und verarbeitet das Scan-Ergebnis
    private final ActivityResultLauncher<ScanOptions> qrLauncher =
            registerForActivityResult(new ScanContract(), result -> {
                if (result.getContents() != null) {
                    // Speichert die gescannte Patienten-ID
                    scannedPatientId = result.getContents();
                    // Zeigt die Patienteninformationen an
                    showPatientInfo(scannedPatientId);

                    Toast.makeText(this,
                            "Patient ID scanned: " + scannedPatientId,
                            Toast.LENGTH_LONG).show();
                } else {
                    // Informiert den Benutzer über den abgebrochenen Scan
                    Toast.makeText(this,
                            "Scan cancelled",
                            Toast.LENGTH_SHORT).show();
                }
            });

    @Override
    // Wird beim Start der Activity automatisch aufgerufen
    protected void onCreate(Bundle savedInstanceState) {
        // Initialisiert die Elternklasse der Activity
        super.onCreate(savedInstanceState);
        // Lädt das Layout der Checkliste
        setContentView(R.layout.activity_checklist);

        // Verknüpft die UI-Elemente mit der Activity
        demoButton = findViewById(R.id.demoButton);
        scanQrButton = findViewById(R.id.scanQrButton);
        finishButton = findViewById(R.id.finishButton);

        patientInfoText = findViewById(R.id.patientInfoText);
        sensorStatusText = findViewById(R.id.sensorStatusText);

        check1 = findViewById(R.id.check1);
        check2 = findViewById(R.id.check2);
        check3 = findViewById(R.id.check3);

        // Initialisiert den SensorManager und den Beschleunigungssensor
        sensorManager = (SensorManager) getSystemService(SENSOR_SERVICE);
        accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);

        // Aktiviert den Demo-Modus mit einer vordefinierten Patienten-ID
        demoButton.setOnClickListener(v -> {
            // Speichert die Demo-Patienten-ID und zeigt die Patienteninformationen an
            scannedPatientId = "PAT-1001";
            showPatientInfo(scannedPatientId);

            Toast.makeText(this,
                    "Demo Patient ID: " + scannedPatientId,
                    Toast.LENGTH_LONG).show();
        });

        // Startet den QR-Code-Scanner
        scanQrButton.setOnClickListener(v -> {
            // Konfiguriert die Scan-Einstellungen
            ScanOptions options = new ScanOptions();
            options.setPrompt("Scan Patient QR Code");
            options.setBeepEnabled(true);
            options.setOrientationLocked(true);
            options.setDesiredBarcodeFormats(ScanOptions.QR_CODE);

            // Öffnet den QR-Code-Scanner
            qrLauncher.launch(options);
        });
        // Überprüft die Eingaben vor dem Speichern der Checkliste
        finishButton.setOnClickListener(v -> {
            // Prüft, ob ein Patient ausgewählt wurde
            if (scannedPatientId == null) {
                Toast.makeText(this,
                        "Please scan or select a Patient ID first",
                        Toast.LENGTH_LONG).show();
                return;
            }
            // Prüft, ob alle Checklistenpunkte bestätigt wurden
            if (check1.isChecked() && check2.isChecked() && check3.isChecked()) {
                // Erstellt den aktuellen Zeitstempel
                String currentDateTime =
                        new SimpleDateFormat("dd.MM.yyyy HH:mm",
                                Locale.getDefault()).format(new Date());
                // Erstellt einen neuen Checklisteneintrag
                ChecklistEntity checklist = new ChecklistEntity();
                checklist.title = "Surgical Checklist completed";
                checklist.patientId = scannedPatientId;
                checklist.date = currentDateTime;

                // Speichert die Checkliste im Hintergrund in der Room-Datenbank
                AppExecutors.getDatabaseExecutor().execute(() -> {

                    DatabaseClient
                            .getDatabase(this)
                            .checklistDao()
                            .insert(checklist);

                    // Aktualisiert die Benutzeroberfläche nach dem Speichern
                    runOnUiThread(() -> {
                        Toast.makeText(
                                this,
                                "Checklist completed and saved in background!",
                                Toast.LENGTH_LONG
                        ).show();
                        // Schließt die Activity nach erfolgreichem Speichern
                        finish();
                    });
                });

            } else {
                // Informiert den Benutzer über unvollständige Eingaben
                Toast.makeText(this,
                        "Please complete all checklist items",
                        Toast.LENGTH_LONG).show();
            }
        });
    }
    @Override
    // Wird aufgerufen, wenn die Activity wieder sichtbar wird
    protected void onResume() {
        super.onResume();
        // Registriert den Beschleunigungssensor
        if (accelerometer != null) {
            sensorManager.registerListener(this, accelerometer, SensorManager.SENSOR_DELAY_NORMAL);
        } else {
            // Zeigt eine Meldung an, falls kein Beschleunigungssensor verfügbar ist
            sensorStatusText.setText("Accelerometer not available");
        }
    }

    @Override
    // Wird aufgerufen, wenn die Activity in den Hintergrund wechselt
    protected void onPause() {
        super.onPause();

        // Beendet die Sensorüberwachung
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
    }

    @Override
    // Reagiert auf Änderungen der Sensordaten
    public void onSensorChanged(SensorEvent event) {

        // Liest die aktuellen Werte des Beschleunigungssensors
        float x = event.values[0];
        float y = event.values[1];
        float z = event.values[2];

        // Berechnet die Bewegungsstärke des Geräts
        double movement = Math.sqrt(x * x + y * y + z * z);

        // Aktualisiert den Sensorstatus basierend auf der Bewegung
        if (movement > 15) {
            sensorStatusText.setText("Sensor status: high movement detected");
        } else {
            sensorStatusText.setText("Sensor status: normal movement");
        }
    }

    @Override
    // Wird aufgerufen, wenn sich die Sensorgenauigkeit ändert
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }

    // Zeigt die Informationen des ausgewählten Patienten an
    private void showPatientInfo(String patientId) {

        String patientName;
        // Ordnet der Patienten-ID den entsprechenden Patientennamen zu
        if (patientId.equals("PAT-1001")) {
            patientName = "Lukas Gruber";
        } else if (patientId.equals("PAT-1002")) {
            patientName = "Anna Huber";
        } else if (patientId.equals("PAT-1003")) {
            patientName = "Florian Bauer";
        } else if (patientId.equals("PAT-1004")) {
            patientName = "Sophie Wagner";
        } else {
            patientName = "Unknown Patient";
        }

        // Zeigt die Patienteninformationen auf dem Bildschirm an
        patientInfoText.setText(
                "Patient ID: " + patientId + "\n" +
                        "Patient Name: " + patientName
        );
    }
}
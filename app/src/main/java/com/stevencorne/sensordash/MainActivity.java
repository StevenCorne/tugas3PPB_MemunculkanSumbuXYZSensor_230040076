package com.stevencorne.sensordash;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import java.util.Locale;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements SensorEventListener {

    private SensorManager sensorManager;
    private Sensor accelerometerSensor;
    private TextView sumbuX, sumbuY, sumbuZ;
    private Button buttonAccel;

    private boolean progress = false;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        sensorManager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
        sumbuX = findViewById(R.id.sumbuX);
        sumbuY = findViewById(R.id.sumbuY);
        sumbuZ = findViewById(R.id.sumbuZ);
        buttonAccel = findViewById(R.id.buttonAccel);

        if (sensorManager != null) {
            accelerometerSensor = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);

            if (accelerometerSensor == null) {

                sumbuX.setText("Error: Accelerometer tidak tersedia");
                sumbuY.setText("Error: Accelerometer tidak tersedia");
                sumbuZ.setText("Error: Accelerometer tidak tersedia");
            }

            buttonAccel.setOnClickListener(v -> {
                if (!progress) {
                    start();
                } else {
                    stop();
                }
            });

            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }
    }
    private void start() {
        if (accelerometerSensor != null) {
            sensorManager.registerListener(this, accelerometerSensor, SensorManager.SENSOR_DELAY_NORMAL);
            progress = true;
            buttonAccel.setText("Stop Accel");
            buttonAccel.setBackgroundColor(0xFFD32F2F);

        }
    }

    private void stop() {
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
            progress = false;
            buttonAccel.setText("Accel");
            buttonAccel.setBackgroundColor(0xFF1565C0);

            sumbuX.setText("x: ");
            sumbuY.setText("y: ");
            sumbuZ.setText("z: ");
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (progress) {
            start();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        if (event.sensor.getType() == Sensor.TYPE_ACCELEROMETER) {
            float x = event.values[0];
            float y = event.values[1];
            float z = event.values[2];

            sumbuX.setText("x: " + String.format(Locale.getDefault(), "%.1f", x));
            sumbuY.setText("y: " + String.format(Locale.getDefault(), "%.1f", y));
            sumbuZ.setText("z: " + String.format(Locale.getDefault(), "%.1f", z));
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }
}
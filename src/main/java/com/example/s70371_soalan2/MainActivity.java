package com.example.s70371_soalan2;

import android.content.Context;
import android.graphics.Color ;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity implements SensorEventListener {

    private SensorManager sensorManager ;
    private  Sensor accelerometer;

    private RelativeLayout rotateRootLayout;
    private TextView rotateCounterLabel;

    private int rotateCount = 0;

    private static final float ROTATE_THRESHOLD = 2.7f;
    private static final long ROTATE_COOLDOWN = 800L;

    private long lastRotateTime = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        rotateRootLayout = findViewById(R.id.rotateRootLayout);
        rotateCounterLabel = findViewById(R.id.rotateCounterLabel);
        sensorManager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
        if (sensorManager != null)
            accelerometer = sensorManager.getDefaultsensor(Sensor.TYPE_ACCELEROMETER);
    }
}
    @Override
    public void onSensorChanged(SensorEvent event) {
        if (event.sensor.getType() == Sensor.TYPE_ACCELEROMETER) {
            float x = event.values[0];
            float y = event.values[1];
            float z = event.values[2];

            float gX = x / 9.81f;
            float gY = y / 9.81f;
            float gZ = z / 9.81f;

            float gForce = (float) Math.sqrt(gX*gX+gY*gY+gZ*gZ);

            if (gforce > ROTATE_THRESHOLD) {
                long currentTime = System.currentTimeMillis();

                if (currentTime - lastRotateTime > ROTATE_COOLDOWN) {
                    performRotateAction(currentTime);
                }
            }
        }
    }

private void performRotateAction(long currentTime) {
    rotateCount++;
    shakeCounterLabel
}

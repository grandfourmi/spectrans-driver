package com.spectrans;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.spectrans.service.TripService;

public class CompletePointActivity extends AppCompatActivity {

    private TextView completeAddressText;
    private EditText actualTankCountInput;
    private EditText actualVolumeInput;

    private Button beforePhotoButton;
    private Button afterPhotoButton;
    private Button finishPointButton;

    private ImageView beforePhotoPreview;
    private ImageView afterPhotoPreview;

    private boolean beforePhotoDone = false;
    private boolean afterPhotoDone = false;

    private boolean waitingBeforePhoto = false;
    private boolean waitingAfterPhoto = false;

    private ActivityResultLauncher<Intent> cameraLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_complete_point);

        completeAddressText = findViewById(R.id.completeAddressText);
        actualTankCountInput = findViewById(R.id.actualTankCountInput);
        actualVolumeInput = findViewById(R.id.actualVolumeInput);

        beforePhotoButton = findViewById(R.id.beforePhotoButton);
        afterPhotoButton = findViewById(R.id.afterPhotoButton);
        finishPointButton = findViewById(R.id.finishPointButton);

        beforePhotoPreview = findViewById(R.id.beforePhotoPreview);
        afterPhotoPreview = findViewById(R.id.afterPhotoPreview);

        String address = getIntent().getStringExtra("address");
        int pointIndex = getIntent().getIntExtra("pointIndex", -1);
        long pointId = getIntent().getLongExtra("pointId", -1);

        completeAddressText.setText(address);

        cameraLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK) {

                        Bitmap photo = (Bitmap) result.getData()
                                .getExtras()
                                .get("data");

                        if (waitingBeforePhoto) {
                            beforePhotoDone = true;
                            beforePhotoButton.setText("Фото ДО сделано");
                            beforePhotoPreview.setImageBitmap(photo);
                            beforePhotoPreview.setVisibility(View.VISIBLE);
                            waitingBeforePhoto = false;
                        }

                        if (waitingAfterPhoto) {
                            afterPhotoDone = true;
                            afterPhotoButton.setText("Фото ПОСЛЕ сделано");
                            afterPhotoPreview.setImageBitmap(photo);
                            afterPhotoPreview.setVisibility(View.VISIBLE);
                            waitingAfterPhoto = false;
                        }

                    } else {
                        waitingBeforePhoto = false;
                        waitingAfterPhoto = false;
                    }
                }
        );

        beforePhotoButton.setOnClickListener(v -> {
            waitingBeforePhoto = true;
            waitingAfterPhoto = false;
            openCamera();
        });

        afterPhotoButton.setOnClickListener(v -> {
            waitingAfterPhoto = true;
            waitingBeforePhoto = false;
            openCamera();
        });

        finishPointButton.setOnClickListener(v -> finishPoint(pointId, pointIndex));
    }

    private void finishPoint(long pointId, int pointIndex) {
        if (!beforePhotoDone || !afterPhotoDone) {
            Toast.makeText(
                    this,
                    "Нужно сделать фото ДО и ПОСЛЕ",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        String tankText = actualTankCountInput.getText().toString();
        String volumeText = actualVolumeInput.getText().toString();

        if (tankText.isBlank() || volumeText.isBlank()) {
            Toast.makeText(
                    this,
                    "Введите фактические данные",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        int actualTankCount = Integer.parseInt(tankText);
        double actualVolume = Double.parseDouble(volumeText);

        new Thread(() -> {
            try {
                TripService tripService = new TripService();
                tripService.completePoint(pointId, actualTankCount, actualVolume);

                runOnUiThread(() -> finishPointLocally(pointIndex));

            } catch (Exception e) {
                runOnUiThread(() ->
                        Toast.makeText(
                                this,
                                "Ошибка отправки: " + e.getMessage(),
                                Toast.LENGTH_LONG
                        ).show()
                );
            }
        }).start();
    }

    private void finishPointLocally(int pointIndex) {
        SharedPreferences prefs = getSharedPreferences("route_state", MODE_PRIVATE);

        prefs.edit()
                .putBoolean("point_" + pointIndex + "_completed", true)
                .apply();

        Toast.makeText(this, "Точка завершена", Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(
                CompletePointActivity.this,
                MainActivity.class
        );

        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);

        startActivity(intent);
    }

    private void openCamera() {
        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        cameraLauncher.launch(intent);
    }
}
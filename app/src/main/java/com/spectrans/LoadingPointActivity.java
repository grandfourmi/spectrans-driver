package com.spectrans;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.widget.Button;

public class LoadingPointActivity extends AppCompatActivity {

    private TextView addressText;
    private TextView tankCountText;
    private TextView volumeText;
    private TextView noteText;

    private TextView phoneText;

    private Button callButton;
    private Button routeButton;
    private Button onPlaceButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_loading_point);

        addressText = findViewById(R.id.addressText);
        tankCountText = findViewById(R.id.tankCountText);
        volumeText = findViewById(R.id.volumeText);
        noteText = findViewById(R.id.noteText);

        phoneText = findViewById(R.id.phoneText);

        callButton = findViewById(R.id.callButton);
        routeButton = findViewById(R.id.routeButton);
        onPlaceButton = findViewById(R.id.onPlaceButton);

        String address = getIntent().getStringExtra("address");
        int tankCount = getIntent().getIntExtra("tankCount", 0);
        double volume = getIntent().getDoubleExtra("volume", 0.0);
        String note = getIntent().getStringExtra("note");
        String phone = getIntent().getStringExtra("phone");
        int pointIndex = getIntent().getIntExtra("pointIndex", -1);
        long pointId = getIntent().getLongExtra("pointId", -1);

        addressText.setText(address);
        tankCountText.setText("Количество: " + tankCount);
        volumeText.setText("Объем: " + volume + " м³");
        noteText.setText("Примечание: " + note);
        phoneText.setText("Телефон: " + phone);

        callButton.setOnClickListener(v -> {

            Intent intent = new Intent(
                    Intent.ACTION_DIAL,
                    Uri.parse("tel:" + phone)
            );

            startActivity(intent);

        });

        routeButton.setOnClickListener(v -> {

            Intent intent = getPackageManager()
                    .getLaunchIntentForPackage("ru.yandex.yandexmaps");

            if (intent != null) {
                startActivity(intent);
            } else {
                Intent browserIntent = new Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse("https://yandex.ru/maps")
                );

                startActivity(browserIntent);
            }
        });

        onPlaceButton.setOnClickListener(v -> {

            Intent intent = new Intent(
                    LoadingPointActivity.this,
                    CompletePointActivity.class
            );

            intent.putExtra("address", address);
            intent.putExtra("pointIndex", pointIndex);
            intent.putExtra("pointId", pointId);

            startActivity(intent);
        });

    }
}
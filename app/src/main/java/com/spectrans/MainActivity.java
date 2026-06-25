package com.spectrans;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.spectrans.model.LoadingPoint;
import com.spectrans.model.TripAssignment;
import com.spectrans.service.TripService;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private Button pointOneButton;
    private Button pointTwoButton;
    private Button pointThreeButton;
    private TextView routeCompletedText;

    private List<LoadingPoint> points;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        pointOneButton = findViewById(R.id.pointOneButton);
        pointTwoButton = findViewById(R.id.pointTwoButton);
        pointThreeButton = findViewById(R.id.pointThreeButton);
        routeCompletedText = findViewById(R.id.routeCompletedText);

        loadTripFromServer();
    }

    private void loadTripFromServer() {
        new Thread(() -> {
            try {
                TripService tripService = new TripService();
                TripAssignment trip = tripService.getTripAssignment();

                points = trip.getRoute().getLoadingPoints();

                runOnUiThread(() -> {
                    Toast.makeText(
                            MainActivity.this,
                            "Маршрут получен с сервера",
                            Toast.LENGTH_SHORT
                    ).show();

                    updateButtons();
                });

            } catch (Exception e) {
                runOnUiThread(() -> {
                    Toast.makeText(
                            MainActivity.this,
                            "Ошибка сервера: " + e.getMessage(),
                            Toast.LENGTH_LONG
                    ).show();
                });
            }
        }).start();
    }

    private void updateButtons() {
        SharedPreferences prefs = getSharedPreferences("route_state", MODE_PRIVATE);

        setupButton(pointOneButton, 0, prefs);
        setupButton(pointTwoButton, 1, prefs);
        setupButton(pointThreeButton, 2, prefs);

        boolean allCompleted = true;

        for (int i = 0; i < points.size(); i++) {
            if (!prefs.getBoolean("point_" + i + "_completed", false)) {
                allCompleted = false;
                break;
            }
        }

        if (points.isEmpty()) {
            routeCompletedText.setVisibility(TextView.VISIBLE);
        } else {
            routeCompletedText.setVisibility(TextView.GONE);
        }
    }

    private void setupButton(Button button, int index, SharedPreferences prefs) {
        if (index >= points.size()) {
            button.setVisibility(Button.GONE);
            return;
        }

        LoadingPoint point = points.get(index);

        button.setVisibility(Button.VISIBLE);

        button.setText(
                (index + 1) + ". " + point.getLocation().getAddress()
                        + "\n"
                        + point.getLocation().getNumberTanks()
                        + " бак • "
                        + point.getLocation().getVolumeLoading()
                        + " м³"
        );

        button.setOnClickListener(v ->
                openPoint(point, index, point.getLocation().getClient().getPhone())
        );
    }

    private void openPoint(LoadingPoint point, int pointIndex, String phone) {
        Intent intent = new Intent(MainActivity.this, LoadingPointActivity.class);


        intent.putExtra("address", point.getLocation().getAddress());
        intent.putExtra("tankCount", point.getLocation().getNumberTanks());
        intent.putExtra("volume", point.getLocation().getVolumeLoading());
        intent.putExtra("note", point.getLocation().getNote());
        intent.putExtra("phone", phone);
        intent.putExtra("pointIndex", pointIndex);
        intent.putExtra("pointId", point.getId());

        startActivity(intent);
    }


}
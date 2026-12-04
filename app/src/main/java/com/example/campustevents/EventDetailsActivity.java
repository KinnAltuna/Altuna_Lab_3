package com.example.campustevents;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class EventDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_event_details);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (view, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        TextView eventTitleView = findViewById(R.id.eventTitle);
        TextView seatCountView = findViewById(R.id.seatCount);
        TextView venueTextView = findViewById(R.id.venueText);
        Button openMapButton = findViewById(R.id.openMap);

        Intent intent = getIntent();
        String title = intent != null ? intent.getStringExtra(IntentKeys.TITLE) : null;
        if (title == null || title.trim().isEmpty()) {
            title = "Untitled Event";
        }

        int seats = intent != null ? intent.getIntExtra(IntentKeys.SEATS, 0) : 0;

        String venue = intent != null ? intent.getStringExtra(IntentKeys.VENUE) : null;
        if (venue == null || venue.trim().isEmpty()) {
            venue = "National University Manila";
        }

        eventTitleView.setText(title);
        seatCountView.setText("Available seats: " + seats);
        venueTextView.setText("Venue: " + venue);

        final String finalVenue = venue;
        openMapButton.setOnClickListener(view -> {
            Uri geoUri = Uri.parse("geo:0,0?q=" + Uri.encode(finalVenue));
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, geoUri);
            try {
                startActivity(mapIntent);
            } catch (ActivityNotFoundException e) {
                Toast.makeText(this, "No maps app installed", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
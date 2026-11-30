package com.example.mda2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class activity_film_details extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_film_details);

        // Open Cinema Info when its bottom button is tapped.
        findViewById(R.id.navCinemaInfo).setOnClickListener(view -> {
            Intent intent = new Intent(this, activity_cinema_info.class);
            // Go back to the existing screen if it is already open.
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });

        // Open Ticket Calculator when its bottom button is tapped.
        findViewById(R.id.navTicketCalculator).setOnClickListener(view -> {
            Intent intent = new Intent(this, activity_ticket_calculator.class);
            // Go back to the existing screen if it is already open.
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });

        // Open Film Listings when its bottom button is tapped.
        findViewById(R.id.navFilmListings).setOnClickListener(view -> {
            Intent intent = new Intent(this, activity_film_listings.class);
            // Go back to the existing screen if it is already open.
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });

        // Show Help in a pop-up on the current screen.
        findViewById(R.id.navHelp).setOnClickListener(view -> {
            new AlertDialog.Builder(this)
                    .setTitle(R.string.help)
                    .setMessage("Browse films in Film Listings, check prices in Ticket Calculator, "
                            + "or find opening hours in Cinema Info.")
                    .setPositiveButton(android.R.string.ok, null)
                    .show();
        });

        // Keep the layout clear of the status and navigation bars.
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (view, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Read the film information sent from Film Listings.
        Intent filmIntent = getIntent();
        String title = filmIntent.getStringExtra("filmTitle");
        String description = filmIntent.getStringExtra("filmDescription");

        // Find the labels in the layout and display the film information.
        TextView titleLabel = findViewById(R.id.tvDetailTitle);
        TextView descriptionLabel = findViewById(R.id.tvDetailDescription);
        titleLabel.setText(title);
        descriptionLabel.setText(description);

        // Open the ticket calculator when Calculate Price is pressed.
        findViewById(R.id.btnDetailCalculatePrice).setOnClickListener(view -> {
            Intent calculatorIntent = new Intent(this, activity_ticket_calculator.class);
            startActivity(calculatorIntent);
        });
    }
}
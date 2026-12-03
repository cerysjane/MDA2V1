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

public class activity_cinema_info extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cinema_info);

        // Add space so the phone's system bars don't cover the screen.
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (view, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        // Get the text from the hidden panels in the XML.
        TextView contactDetails = findViewById(R.id.panelContactLocation);
        TextView facilities = findViewById(R.id.panelFacilities);
        TextView policies = findViewById(R.id.panelPolicies);

        // Show the contact details when the user taps the first button.
        findViewById(R.id.btnContactLocation).setOnClickListener(view -> {
            showPopup("Contact Details & Location", contactDetails.getText());
        });

        // Show the facilities and accessibility information.
        findViewById(R.id.btnFacilities).setOnClickListener(view -> {
            showPopup("Facilities & Accessibility", facilities.getText());
        });

        // Show the cinema terms and policies.
        findViewById(R.id.btnPolicies).setOnClickListener(view -> {
            showPopup("Cinema Terms & Policies", policies.getText());
        });

        // Tell the user where to find information on this screen.
        findViewById(R.id.navHelp).setOnClickListener(view -> {
            showPopup("Need Help?", "Welcome to our Cinema App! Here's a quick guide to help you use the app.\n\nMovie Bookings\n\nBrowse the available movies.\nSelect a movie to view its details.\nChoose your preferred screening time.\nSelect the number of tickets you would like to book.\nConfirm your booking to view your booking summary.\n\nTicket Calculator\n\nEnter the number of adult and child tickets.\nThe calculator will work out the total ticket cost.\nCheck your total before proceeding.\n\nMock Bookings\n\nPlease note that all bookings are for demonstration purposes only.\nNo real tickets will be issued.\nNo actual payments will be taken.\n\nNeed More Help?\n\nIf you experience any issues using the app, please try restarting it.\n\nThank you for using our Cinema App!");
        });

        // The user is already on Cinema Info, so disable its navigation button.
        findViewById(R.id.navCinemaInfo).setEnabled(false);

        // Open Ticket Calculator from the bottom bar.
        findViewById(R.id.navTicketCalculator).setOnClickListener(view -> {
            Intent intent = new Intent(this, activity_ticket_calculator.class);
            // Return to the existing calculator if it is already open.
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });

        // Open Film Listings from the bottom bar.
        findViewById(R.id.navFilmListings).setOnClickListener(view -> {
            Intent intent = new Intent(this, activity_film_listings.class);
            // Return to the existing listings if they are already open.
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });
    }

    private void showPopup(String title, CharSequence message) {
        // Use the same pop-up code for all four buttons.
        new AlertDialog.Builder(this)
                .setTitle(title)
                .setMessage(message)
                .setPositiveButton(android.R.string.ok, null)
                .show();
    }
}
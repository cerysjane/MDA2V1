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

import java.util.Locale;

public class activity_ticket_calculator extends AppCompatActivity {

    private int adultCount;
    private int studentCount;
    private int seniorCount;
    private int childCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_ticket_calculator);

        // Open Cinema Info when its bottom button is tapped.
        findViewById(R.id.navCinemaInfo).setOnClickListener(view -> {
            Intent intent = new Intent(this, activity_cinema_info.class);
            // Go back to the existing screen if it is already open.
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });

        // Stay on this screen when its own tab is selected.
        findViewById(R.id.navTicketCalculator).setEnabled(false);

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
                    .setTitle("Need Help?")
                    .setMessage("Welcome to our Cinema App! Here's a quick guide to help you use the app.\n\nMovie Bookings\n\nBrowse the available movies.\nSelect a movie to view its details.\nChoose your preferred screening time.\nSelect the number of tickets you would like to book.\nConfirm your booking to view your booking summary.\n\nTicket Calculator\n\nEnter the number of adult and child tickets.\nThe calculator will work out the total ticket cost.\nCheck your total before proceeding.\n\nMock Bookings\n\nPlease note that all bookings are for demonstration purposes only.\nNo real tickets will be issued.\nNo actual payments will be taken.\n\nNeed More Help?\n\nIf you experience any issues using the app, please try restarting it.\n\nThank you for using our Cinema App!")
                    .setPositiveButton(android.R.string.ok, null)
                    .show();
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (view, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        findViewById(R.id.btnAdultPlus).setOnClickListener(view -> {
            adultCount++;
            updateCounts();
        });

        findViewById(R.id.btnAdultMinus).setOnClickListener(view -> {
            if (adultCount > 0) {
                adultCount--;
            }
            updateCounts();
        });

        findViewById(R.id.btnStudentPlus).setOnClickListener(view -> {
            studentCount++;
            updateCounts();
        });

        findViewById(R.id.btnStudentMinus).setOnClickListener(view -> {
            if (studentCount > 0) {
                studentCount--;
            }
            updateCounts();
        });

        findViewById(R.id.btnSeniorPlus).setOnClickListener(view -> {
            seniorCount++;
            updateCounts();
        });

        findViewById(R.id.btnSeniorMinus).setOnClickListener(view -> {
            if (seniorCount > 0) {
                seniorCount--;
            }
            updateCounts();
        });

        findViewById(R.id.btnChildPlus).setOnClickListener(view -> {
            childCount++;
            updateCounts();
        });

        findViewById(R.id.btnChildMinus).setOnClickListener(view -> {
            if (childCount > 0) {
                childCount--;
            }
            updateCounts();
        });

        findViewById(R.id.btnCalculateTotal)
                .setOnClickListener(view -> calculatePrice());
    } // End of onCreate()

    private void updateCounts() {
        TextView adultLabel = findViewById(R.id.tvAdultCount);
        TextView studentLabel = findViewById(R.id.tvStudentCount);
        TextView seniorLabel = findViewById(R.id.tvSeniorCount);
        TextView childLabel = findViewById(R.id.tvChildCount);

        adultLabel.setText(String.valueOf(adultCount));
        studentLabel.setText(String.valueOf(studentCount));
        seniorLabel.setText(String.valueOf(seniorCount));
        childLabel.setText(String.valueOf(childCount));
    }

    private void calculatePrice() {
        int subtotalPence = adultCount * 1000
                + studentCount * 800
                + seniorCount * 800
                + childCount * 600;

        String price = String.format(
                Locale.UK, "£%d.%02d", subtotalPence / 100, subtotalPence % 100);

        TextView subtotalLabel = findViewById(R.id.tvSubtotal);
        TextView finalTotalLabel = findViewById(R.id.tvFinalTotal);

        subtotalLabel.setText("Subtotal: " + price);
        finalTotalLabel.setText("Final Total: " + price);
    }
}
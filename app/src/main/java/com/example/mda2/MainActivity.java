
package com.example.mda2;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;
import android.content.Intent;
import android.widget.Button;

import com.google.android.material.carousel.CarouselLayoutManager;

import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    // UI components
    private RecyclerView carouselRecyclerView;
    private CarouselAdapter adapter;

    // Carousel settings
    private int currentIndex = 0;
    private static final int AUTO_SCROLL_INTERVAL = 3000;

    // Handler for automatic scrolling
    private final Handler autoScrollHandler =
            new Handler(Looper.getMainLooper());

    // Automatically scroll to the next image
    private final Runnable autoScrollRunnable = new Runnable() {
        @Override
        public void run() {

            if (adapter == null || adapter.getItemCount() == 0) {
                return;
            }

            currentIndex = (currentIndex + 1) % adapter.getItemCount();

            carouselRecyclerView.smoothScrollToPosition(currentIndex);

            autoScrollHandler.postDelayed(this, AUTO_SCROLL_INTERVAL);
        }
    };

    // Start automatic scrolling
    private void startAutoScroll() {
        stopAutoScroll();

        if (adapter != null && adapter.getItemCount() > 1) {
            autoScrollHandler.postDelayed(
                    autoScrollRunnable,
                    AUTO_SCROLL_INTERVAL
            );
        }
    }

    // Stop automatic scrolling
    private void stopAutoScroll() {
        autoScrollHandler.removeCallbacks(autoScrollRunnable);
    }

    @Override
    protected void onResume() {
        super.onResume();
        startAutoScroll();
    }

    @Override
    protected void onPause() {
        super.onPause();
        stopAutoScroll();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        stopAutoScroll();
    }

    @SuppressLint("ClickableViewAccessibility")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Enable edge-to-edge display
        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_home);

        // Initialize RecyclerView
        carouselRecyclerView = findViewById(R.id.RecyclerView);

        // Configure carousel layout manager
        CarouselLayoutManager carouselLayoutManager =
                new CarouselLayoutManager();

        carouselRecyclerView.setLayoutManager(carouselLayoutManager);

        // Load carousel images
        List<Integer> images = Arrays.asList(
                R.drawable.image1,
                R.drawable.image2,
                R.drawable.image3,
                R.drawable.image4,
                R.drawable.image5
        );

        // Initialize and attach adapter
        adapter = new CarouselAdapter(images);
        carouselRecyclerView.setAdapter(adapter);

        // Pause auto-scroll while the user interacts
        carouselRecyclerView.setOnTouchListener((view, event) -> {

            switch (event.getAction()) {

                case MotionEvent.ACTION_DOWN:
                    stopAutoScroll();
                    break;

                case MotionEvent.ACTION_UP:
                case MotionEvent.ACTION_CANCEL:
                    startAutoScroll();
                    break;
            }

            return false;
        });

        // Handle system window insets
        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main),
                (view, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars()
                    );

                    view.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );

                    return insets;
                }
        );
        // Main buttons
        findViewById(R.id.btnFL).setOnClickListener(v ->
                startActivity(new Intent(this, activity_film_listings.class)));

        findViewById(R.id.btnTPC).setOnClickListener(v ->
                startActivity(new Intent(this, activity_ticket_calculator.class)));

        findViewById(R.id.btnCI).setOnClickListener(v ->
                startActivity(new Intent(this, activity_cinema_info.class)));

        // Show Help in a pop-up on the current screen.
        findViewById(R.id.btnNavHelp).setOnClickListener(view -> {
            new AlertDialog.Builder(this)
                    .setTitle("Need Help?")
                    .setMessage("Welcome to our Cinema App! Here's a quick guide to help you use the app.\n\nMovie Bookings\n\nBrowse the available movies.\nSelect a movie to view its details.\nChoose your preferred screening time.\nSelect the number of tickets you would like to book.\nConfirm your booking to view your booking summary.\n\nTicket Calculator\n\nEnter the number of adult and child tickets.\nThe calculator will work out the total ticket cost.\nCheck your total before proceeding.\n\nMock Bookings\n\nPlease note that all bookings are for demonstration purposes only.\nNo real tickets will be issued.\nNo actual payments will be taken.\n\nNeed More Help?\n\nIf you experience any issues using the app, please try restarting it.\n\nThank you for using our Cinema App!")
                    .setPositiveButton(android.R.string.ok, null)
                    .show();
        });

        // Open Cinema Info when its bottom button is tapped.
        findViewById(R.id.button5).setOnClickListener(view -> {
            Intent intent = new Intent(this, activity_cinema_info.class);
            // Go back to the existing screen if it is already open.
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });

        // Open Ticket Calculator when its bottom button is tapped.
        findViewById(R.id.button8).setOnClickListener(view -> {
            Intent intent = new Intent(this, activity_ticket_calculator.class);
            // Go back to the existing screen if it is already open.
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });

        // Open Film Listings when its bottom button is tapped.
        findViewById(R.id.button9).setOnClickListener(view -> {
            Intent intent = new Intent(this, activity_film_listings.class);
            // Go back to the existing screen if it is already open.
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });


    }
}
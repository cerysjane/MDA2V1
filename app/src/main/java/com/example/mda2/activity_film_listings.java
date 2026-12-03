package com.example.mda2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

public class activity_film_listings extends AppCompatActivity {

    // Store the films together so the cards and matcher use the same data.
    private final Film[] films = {
            new Film(
                    "The Hunger Games", "Action", "12A", "142 min",
                    "When Katniss Everdeen takes her sister’s place in a televised fight "
                            + "to the death, she must outsmart 23 rivals and a regime "
                            + "that turns survival into entertainment.",
                    R.drawable.image1
            ),
            new Film(
                    "The Wrong Train", "Comedy", "PG", "90 min",
                    "Two friends board the wrong train and spend the day trying to get home.",
                    android.R.drawable.ic_menu_gallery
            )
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_film_listings);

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

        // Stay on this screen when its own tab is selected.
        findViewById(R.id.navFilmListings).setEnabled(false);

        // Show Help in a pop-up on the current screen.
        findViewById(R.id.navHelp).setOnClickListener(view -> {
            new AlertDialog.Builder(this)
                    .setTitle("Need Help?")
                    .setMessage("Welcome to our Cinema App! Here's a quick guide to help you use the app.\n\nMovie Bookings\n\nBrowse the available movies.\nSelect a movie to view its details.\nChoose your preferred screening time.\nSelect the number of tickets you would like to book.\nConfirm your booking to view your booking summary.\n\nTicket Calculator\n\nEnter the number of adult and child tickets.\nThe calculator will work out the total ticket cost.\nCheck your total before proceeding.\n\nMock Bookings\n\nPlease note that all bookings are for demonstration purposes only.\nNo real tickets will be issued.\nNo actual payments will be taken.\n\nNeed More Help?\n\nIf you experience any issues using the app, please try restarting it.\n\nThank you for using our Cinema App!")
                    .setPositiveButton(android.R.string.ok, null)
                    .show();
        });

        // Keep the screen content clear of the status and navigation bars.
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (view, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        // Make one card for every film in the array.
        LinearLayout filmCards = findViewById(R.id.filmCards);
        for (Film film : films) {
            addFilmCard(filmCards, film);
        }

        EditText searchBox = findViewById(R.id.etSearch);
        Spinner categoryBox = findViewById(R.id.spinnerCategory);

        // Read the current search and category when the button is tapped.
        findViewById(R.id.btnMovieMatcher).setOnClickListener(view -> {
            String search = searchBox.getText().toString().trim();
            String category = categoryBox.getSelectedItem().toString();
            findMovieMatch(search, category);
        });
    }

    private void addFilmCard(LinearLayout filmCards, Film film) {
        // Create a view from the card XML so we can fill in its fields.
        View card = getLayoutInflater().inflate(R.layout.item_film_card, filmCards, false);

        ImageView poster = card.findViewById(R.id.ivPoster);
        TextView title = card.findViewById(R.id.tvFilmTitle);
        TextView genre = card.findViewById(R.id.tvFilmGenre);
        TextView age = card.findViewById(R.id.tvFilmAge);
        TextView runtime = card.findViewById(R.id.tvFilmRuntime);

        poster.setImageResource(film.posterId);
        title.setText(film.title);
        genre.setText(film.genre);
        age.setText(film.age);
        runtime.setText(film.runtime);

        // Open the film shown on this card, then add the card to the screen.
        card.setOnClickListener(view -> openFilm(film));
        filmCards.addView(card);
    }

    private void findMovieMatch(String search, String category) {
        // Use lowercase so searches like "hunger" and "HUNGER" work the same way.
        String searchLower = search.toLowerCase(Locale.ROOT);

        for (Film film : films) {
            boolean titleMatches = film.title.toLowerCase(Locale.ROOT).contains(searchLower);
            boolean categoryMatches = category.equals("All") || category.equals(film.genre);

            // Open the first film that passes both checks and stop searching.
            if (titleMatches && categoryMatches) {
                openFilm(film);
                return;
            }
        }

        // Reaching this line means the loop found no matching film.
        Toast.makeText(this, "No films match your search and category.",
                Toast.LENGTH_SHORT).show();
    }

    private void openFilm(Film film) {
        // Send the selected film's text and poster ID to Film Details.
        Intent filmIntent = new Intent(this, activity_film_details.class);
        filmIntent.putExtra("filmTitle", film.title);
        filmIntent.putExtra("filmGenre", film.genre);
        filmIntent.putExtra("filmAge", film.age);
        filmIntent.putExtra("filmRuntime", film.runtime);
        filmIntent.putExtra("filmDescription", film.description);
        filmIntent.putExtra("filmPoster", film.posterId);
        startActivity(filmIntent);
    }

    // A Film object keeps all the information for one film together.
    private static class Film {
        final String title;
        final String genre;
        final String age;
        final String runtime;
        final String description;
        final int posterId;

        Film(String title, String genre, String age, String runtime,
             String description, int posterId) {
            // Copy the values passed in when the film is created.
            this.title = title;
            this.genre = genre;
            this.age = age;
            this.runtime = runtime;
            this.description = description;
            this.posterId = posterId;
        }
    }
}
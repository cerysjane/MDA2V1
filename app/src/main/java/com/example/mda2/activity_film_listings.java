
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

    // Store the film information in an array.
    // More films can be added to this array later.
    private final Film[] films = {

            new Film(
                    "The Hunger Games",
                    "Action",
                    "12A",
                    "142 min",
                    "Katniss Everdeen takes her sister's place "
                            + "in a televised competition where "
                            + "she must fight to survive.",
                    R.drawable.image1
            ),

            new Film(
                    "The Wrong Train",
                    "Comedy",
                    "PG",
                    "90 min",
                    "Two friends board the wrong train and "
                            + "spend the day trying to get home.",
                    android.R.drawable.ic_menu_gallery
            )
    };

    // Variables used for the movie matcher.
    private LinearLayout filmCards;
    private EditText searchBox;
    private Spinner categoryBox;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_film_listings);

        // Keep the layout clear of the phone's system bars.
        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (view, insets) -> {

                    Insets bars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    view.setPadding(bars.left, bars.top,
                            bars.right, bars.bottom);

                    return insets;
                });

        // Find the views used for the film listings.
        filmCards = findViewById(R.id.filmCards);
        searchBox = findViewById(R.id.etSearch);
        categoryBox = findViewById(R.id.spinnerCategory);

        // Display all films when the page first opens.
        displayAllFilms();

        // Search for films using the selected category and text.
        findViewById(R.id.btnMovieMatcher)
                .setOnClickListener(view -> {

                    String search = searchBox.getText()
                            .toString().trim();

                    String category = categoryBox
                            .getSelectedItem().toString();

                    findMovieMatch(search, category);
                });

        // Return to the full list of films.
        findViewById(R.id.btnClearSearch)
                .setOnClickListener(view -> {

                    searchBox.setText("");
                    categoryBox.setSelection(0);

                    displayAllFilms();
                });

        // Open the cinema information page.
        findViewById(R.id.navCinemaInfo)
                .setOnClickListener(view ->
                        openPage(activity_cinema_info.class));

        // Open the ticket calculator page.
        findViewById(R.id.navTicketCalculator)
                .setOnClickListener(view ->
                        openPage(activity_ticket_calculator.class));

        // Disable the current page's navigation button.
        findViewById(R.id.navFilmListings).setEnabled(false);

        // Display the help information.
        findViewById(R.id.navHelp)
                .setOnClickListener(view -> showHelp());
    }

    // Display every film stored in the array.
    private void displayAllFilms() {

        // Remove old cards so they are not displayed twice.
        filmCards.removeAllViews();

        for (Film film : films) {

            addFilmCard(filmCards, film);
        }
    }

    // Create a card using the film card XML layout.
    private void addFilmCard(LinearLayout container, Film film) {

        View card = getLayoutInflater().inflate(
                R.layout.item_film_card, container, false);

        // Find the views inside the film card.
        ImageView poster = card.findViewById(R.id.ivPoster);

        TextView title = card.findViewById(R.id.tvFilmTitle);

        TextView genre = card.findViewById(R.id.tvFilmGenre);

        TextView age = card.findViewById(R.id.tvFilmAge);

        TextView runtime = card.findViewById(R.id.tvFilmRuntime);

        // Display the information for the current film.
        poster.setImageResource(film.posterId);
        poster.setContentDescription(film.title + " poster");

        title.setText(film.title);
        genre.setText(film.genre);
        age.setText(film.age);
        runtime.setText(film.runtime);

        // Open the correct film when its card is selected.
        card.setOnClickListener(view -> openFilm(film));

        // Add the completed card to the layout.
        container.addView(card);
    }

    // Search the film array for matching films.
    private void findMovieMatch(String search, String category) {

        // Clear the previous film cards.
        filmCards.removeAllViews();

        int matchCount = 0;

        // Lowercase allows searches such as HUNGER and hunger.
        String searchLower = search.toLowerCase(Locale.ROOT);

        for (Film film : films) {

            boolean titleMatches = film.title
                    .toLowerCase(Locale.ROOT)
                    .contains(searchLower);

            boolean categoryMatches =
                    category.equalsIgnoreCase("All")
                            || category.equalsIgnoreCase(film.genre);

            // Add every film which matches both conditions.
            if (titleMatches && categoryMatches) {

                addFilmCard(filmCards, film);
                matchCount++;
            }
        }

        // Tell the user if no matching films were found.
        if (matchCount == 0) {

            TextView message = new TextView(this);

            message.setText("No films match your search.");
            message.setTextColor(
                    getColor(android.R.color.white));

            message.setTextSize(16);

            filmCards.addView(message);

            Toast.makeText(this,
                    "Try another film or category.",
                    Toast.LENGTH_SHORT).show();

        } else {

            Toast.makeText(this,
                    matchCount + " film(s) found.",
                    Toast.LENGTH_SHORT).show();
        }
    }

    // Send the selected film's information to the details page.
    private void openFilm(Film film) {

        Intent intent = new Intent(
                this, activity_film_details.class);

        intent.putExtra("filmTitle", film.title);
        intent.putExtra("filmGenre", film.genre);
        intent.putExtra("filmAge", film.age);
        intent.putExtra("filmRuntime", film.runtime);
        intent.putExtra("filmDescription", film.description);
        intent.putExtra("filmPoster", film.posterId);

        startActivity(intent);
    }

    // Open another page using the bottom navigation.
    private void openPage(Class<?> page) {

        Intent intent = new Intent(this, page);

        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP
                | Intent.FLAG_ACTIVITY_SINGLE_TOP);

        startActivity(intent);
    }

    // Show instructions for using the film listings.
    private void showHelp() {

        new AlertDialog.Builder(this)
                .setTitle("Need Help?")
                .setMessage(
                        "Browse the available films below.\n\n"
                                + "Use the search box to find a film by name.\n\n"
                                + "Select a category and press Movie Matcher "
                                + "to find matching films.\n\n"
                                + "Press Show All Films to clear your search.\n\n"
                                + "Select a film card to view its details.")
                .setPositiveButton("OK", null)
                .show();
    }

    // A class used to store the information for each film.
    private static class Film {

        final String title;
        final String genre;
        final String age;
        final String runtime;
        final String description;
        final int posterId;

        // Constructor used when adding a new film.
        Film(String title, String genre, String age,
             String runtime, String description, int posterId) {

            this.title = title;
            this.genre = genre;
            this.age = age;
            this.runtime = runtime;
            this.description = description;
            this.posterId = posterId;
        }
    }
}

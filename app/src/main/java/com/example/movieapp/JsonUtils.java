package com.example.movieapp;

import android.content.Context;
import android.util.Log;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

// This class reads and parses the movies.json file
public class JsonUtils {

    // Reads the JSON file and returns a list of valid movies
    public static List<Movie> loadMoviesFromJson(Context context) {
        List<Movie> movies = new ArrayList<>();

        try {
            // Open the JSON file from assets folder
            InputStream is = context.getAssets().open("movies.json");
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();

            String json = new String(buffer, "UTF-8");
            JSONArray jsonArray = new JSONArray(json);

            // Go through each movie in the JSON
            for (int i = 0; i < jsonArray.length(); i++) {
                try {
                    JSONObject obj = jsonArray.getJSONObject(i);

                    // Handle missing or null title
                    String title;
                    if (!obj.has("title") || obj.isNull("title")) {
                        title = "Unknown Title";
                    } else {
                        title = obj.getString("title");
                    }

                    // Handle missing, invalid or negative year
                    Integer year = null;
                    if (obj.has("year") && !obj.isNull("year")) {
                        try {
                            double rawYear = obj.getDouble("year");
                            int intYear = (int) rawYear;
                            if (intYear > 0) {
                                year = intYear;
                            } else {
                                Log.w("JsonUtils", "Negative year for: " + title);
                            }
                        } catch (Exception e) {
                            Log.w("JsonUtils", "Invalid year for: " + title);
                        }
                    }

                    // Handle missing genre
                    String genre;
                    if (!obj.has("genre") || obj.isNull("genre")) {
                        genre = "Unknown Genre";
                    } else {
                        genre = obj.getString("genre");
                    }

                    // Handle missing poster
                    String poster;
                    if (!obj.has("poster") || obj.isNull("poster")) {
                        poster = "no_poster";
                    } else {
                        poster = obj.getString("poster");
                    }

                    movies.add(new Movie(title, year, genre, poster));

                } catch (Exception e) {
                    // Skip this movie if something goes wrong
                    Log.e("JsonUtils", "Error parsing movie at index " + i + ": " + e.getMessage());
                }
            }

        } catch (Exception e) {
            Log.e("JsonUtils", "Error loading JSON file: " + e.getMessage());
        }

        return movies;
    }
}
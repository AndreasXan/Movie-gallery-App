package com.example.movieproject;


import android.content.Context;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class JsonUtils {

    public static List<Movie> loadMovies(Context context) {
        List<Movie> movies = new ArrayList<>();
        //Attempt to open the JSON file
        try {
            InputStream is = context.getAssets().open("movies.json");
            BufferedReader reader = new BufferedReader(new InputStreamReader(is));

            StringBuilder builder = new StringBuilder();
            String line;
            //converts Bufferedreader into builder which is easier to convert to string type via build in method.
            while ((line = reader.readLine()) != null) {
                builder.append(line);
            }

            reader.close();

            JSONArray array = new JSONArray(builder.toString());
            //loop to convert JSONArray into JSONObject types
            for (int i = 0; i < array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);

                //tries to assign title, genre, etc. and has fallback if failed
                String title = obj.optString("title", "Unknown Title");
                String genre = obj.optString("genre", "Unknown Genre");
                String poster = obj.optString("poster", "placeholder");
                int year = obj.optInt("year", 0);

                // cleans if a string says null
                if ("null".equals(title)) title = "Unknown Title";
                if ("null".equals(genre)) genre = "Unknown Genre";
                if ("null".equals(poster)) poster = "placeholder";

                movies.add(new Movie(title, year, genre, poster));
            }
        //Catch error if file fails to load and print appropriate error to logcat
        } catch (Exception e) {
            Log.e("JSON_ERROR", "Failed to load JSON", e);
        }
        //return the movies array
        return movies;
    }
}
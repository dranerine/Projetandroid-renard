package com.example.projetandroid_renard;

import android.content.SharedPreferences;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class ChargementDonnee extends AppCompatActivity {

    private List<Batiment> listBati;
    SharedPreferences shared_preferences;


    public ChargementDonnee(SharedPreferences sh) {
        shared_preferences = sh;
        loadData();
    }

    public void loadData() {
        // method to load arraylist from shared prefs
        // initializing our shared prefs with name as
        // shared preferences.
        SharedPreferences sharedPreferences = shared_preferences;

        // creating a variable for gson.
        Gson gson = new Gson();

        // below line is to get to string present from our
        // shared prefs if not present setting it as null.
        String json = sharedPreferences.getString("listB", null);

        // below line is to get the type of our array list.
        Type type = new TypeToken<ArrayList<Batiment>>(){}.getType();

        // in below line we are getting data from gson
        // and saving it to our array list

        Log.i("ChargementDonnee", "=============================" + json);


        listBati = gson.fromJson(json, type);


        // checking below if the array list is empty or not
        if (listBati == null) {
            // if the array list is empty
            // creating a new array list.
            listBati = new ArrayList<>();
        }
    }


    public void saveData() {
        // method for saving the data in array list.
        // creating a variable for storing data in
        // shared preferences.
        SharedPreferences sharedPreferences = shared_preferences;

        // creating a variable for editor to
        // store data in shared preferences.
        SharedPreferences.Editor editor = sharedPreferences.edit();

        // creating a new variable for gson.
        Gson gson = new Gson();

        // getting data from gson and storing it in a string.
        String json = gson.toJson(listBati);

        // below line is to save data in shared
        // prefs in the form of string.
        editor.putString("listB", json);

        // below line is to apply changes
        // and save data in shared prefs.
        editor.apply();
    }


    public List<Batiment> getListBati() {
        return listBati;
    }

    public Batiment getBatiment(int index) {
        return listBati.get(index);
    }

    public void setBatiment(int index, Batiment bati) {
        listBati.set(index, bati);
    }

}

package com.example.projetandroid_renard;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;
import java.util.List;

public class AjoutBatiment extends AppCompatActivity {


    private List<Batiment> listBati = new ArrayList<>();
    private ChargementDonnee chargD;

    /**
     * Ajout batiment permet d'ajouter un nouveaux batiment en remplissant un formulaire
     * Affiché dans le layout activity_ajout_batiment
     * @param savedInstanceState
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ajout_batiment);

        //chargement de la totalite de la liste batiment
        chargD = new ChargementDonnee(getSharedPreferences("shared preferences", MODE_PRIVATE));
        listBati = chargD.getListBati();


        //element de formulaire qui sont remplit par l'utilisateur
        EditText nom = findViewById(R.id.EditText1);
        EditText description = findViewById(R.id.editText2);


        //bouton valider
        Button fab = findViewById(R.id.buttonVajoutB);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (nom.getText().toString().isEmpty()) { //il faut que le batiment et aumoins un nom

                    Snackbar.make(view, R.string.Bati_toast, Snackbar.LENGTH_LONG)
                            .setAction("Action", null).show();
                } else {
                    listBati.add(new Batiment(nom.getText().toString(), description.getText().toString()));
                    //sauvegarde de la list
                    chargD.saveData();
                    int position = listBati.size() - 1;

                    //on vas à la page qui contient les différents espace du batiment
                    Intent i = new Intent(getApplicationContext(), Page_Espace.class).putExtra("batiment", listBati.get(position).getNom());
                    startActivity(i);
                }

            }
        });
    }

}
package com.example.projetandroid_renard;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class ListEspacePorte extends AppCompatActivity {


    private ChargementDonnee chargD;
    private AlertDialog alertDialog;
    private MyListAdapterEspace adapter;
    private Batiment bati;

    private List<Espace> listEspace;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_espace_porte);


        //recuperaion des donnees transmise par l'ancienne activite
        int numBat = getIntent().getIntExtra("batiment", 0);
        int numEspace = getIntent().getIntExtra("espace", 0);
        char orientation = getIntent().getCharExtra("MurConnexion", 'N');


        chargD = new ChargementDonnee(getSharedPreferences("shared preferences", MODE_PRIVATE));
        bati = chargD.getListBati().get(numBat);

        listEspace = bati.getListEspace();


        if (listEspace.size() == 1) {

            Intent i = new Intent(getApplicationContext(), Page_Espace.class).putExtra("batiment", numBat);
            startActivity(i);
        } else {


            Espace esp = listEspace.get(numEspace);
            listEspace.remove(esp);


            //Afficher la listView
            String[] titre;
            if (listEspace.size() == 0) {
                titre = new String[0];
            } else {

                titre = new String[listEspace.size()];

                for (int i = 0; i < listEspace.size(); i++) {
                    titre[i] = listEspace.get(i).getNom();
                }
            }


            adapter = new MyListAdapterEspace(this, listEspace, titre);
            ListView listView = (ListView) findViewById(R.id.list_viewEspacePorte);

            listView.setAdapter(adapter);


            // On clique sur un élément de la list

            listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                @Override
                public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

                    Intent i = new Intent(getApplicationContext(), ajoutPorteT.class).putExtra("batiment", numBat).putExtra("espace", position).putExtra("espaceAJout", numEspace).putExtra("MurConnexion", orientation);
                    startActivity(i);


                }
            });
        }
    }
}
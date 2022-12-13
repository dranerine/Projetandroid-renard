package com.example.projetandroid_renard;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class Page_Espace extends AppCompatActivity {

    private ChargementDonnee chargD;
    private Batiment bati;
    private AlertDialog alertDialog;
    private MyListAdapterEspace adapter;

    private List<Espace> listEspace;
    private int numBat;


    /**
     * Page_Espace permet d'affiche l'ensemble des espace present dans un batimetn grace a une listView
     *
     * @param savedInstanceState
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_page_espace);

        numBat = getIntent().getIntExtra("batiment", 0); //permet d'avoir le numero du batiment

        //chargement donnee
        chargD = new ChargementDonnee(getSharedPreferences("shared preferences", MODE_PRIVATE));
        bati = chargD.getListBati().get(numBat);

        listEspace = bati.getListEspace(); //donne la liste des espace du batiment donne en parametre


        //Afficher la listView
        String[] titre; //creation d'un tableau avec les titre de toute la liste pour la list adapter
        if (listEspace == null) {
            titre = new String[0];
        } else {

            titre = new String[listEspace.size()];

            for (int i = 0; i < listEspace.size(); i++) {
                titre[i] = listEspace.get(i).getNom();
            }
        }


        //Création d'un mylistAdapterEspace pour faire une listView a notre sauce
        adapter = new MyListAdapterEspace(this, listEspace, titre);
        ListView listView = (ListView) findViewById(R.id.list_viewEspace);

        listView.setAdapter(adapter);


        //Clique long sur un truc pur popup suppr et modif
        listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> arg0, View arg1, int pos, long id) {
                //TODO faire imageButton qui s'ajoute à la list


                //Creation d'un popup pour supprimer ou modifier un batiment
                AlertDialog.Builder builder = new AlertDialog.Builder(Page_Espace.this);
                builder.setTitle(R.string.espace_popTitre);

                builder.setMessage(listEspace.get(pos).getNom());

                //ajout bouton dans la popup avec son event listener direct
                builder.setNegativeButton(R.string.espace_popBoutonS, new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        //L'utilisateur a appuyer sur supprimer

                        //on doit supprimer toutes les portes liees a l'espace
                        Espace esp = listEspace.get(pos);
                        for (int i = 0; i < esp.getListMur().length; i++) {
                            // on regarde si le mur ne possèdent pas deja une porte si oui on enleve l'autre porte
                            Mur mur = esp.getListMurIndex(i);
                            if (mur.getX() != 0 && mur.getX2() != 0) {

                                Espace espaceEnleve = listEspace.get(mur.getEspaceIndex()); // un prend l'espace relie par cette porte pour lui enlever les valeurs

                                char orientationPorteEnv = mur.getOrientation();
                                int indexMur = 0;
                                switch (orientationPorteEnv) {
                                    case 'N':
                                        indexMur = 0;
                                        break;
                                    case 'E':
                                        indexMur = 1;
                                        break;
                                    case 'S':
                                        indexMur = 2;
                                        break;
                                    case 'O':
                                        indexMur = 3;
                                        break;
                                }


                                Mur murEnv = espaceEnleve.getListMurIndex(indexMur);
                                murEnv.ModifPorte(0, 'N', 0, 0, 0, 0);
                            }
                        }

                        listEspace.remove(pos); // on le supprime la liste

                        // on met à jout l'array adapter un initilisant un nouveau
                        String[] t;
                        if (listEspace.size() == 0) {
                            t = new String[0];
                        } else {

                            t = new String[listEspace.size()];

                            for (int i = 0; i < listEspace.size(); i++) {
                                titre[i] = listEspace.get(i).getNom();
                            }
                        }

                        adapter = new MyListAdapterEspace(Page_Espace.this, listEspace, t);

                        chargD.saveData(); //sauvegarde des donnees
                        adapter.notifyDataSetChanged(); // on notifie l'adapter que les donnees ont ete change
                        listView.setAdapter(adapter);

                    }
                });

                //ajout bouton dans la popup avec son event listener direct
                builder.setPositiveButton(R.string.espace_popBoutonM, new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        //Modification de l'espace appelle a une nouvelle activite
                        Intent i = new Intent(getApplicationContext(), ModifEspace.class).putExtra("espace", pos).putExtra("batiment", numBat);
                        ;
                        startActivity(i);
                    }
                });

                builder.setCancelable(true);
                alertDialog = builder.create(); //creation popup
                alertDialog.show(); //affichage popup

                return true;
            }
        });


        // On clique sur un élément de la list

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                //Lorsqu'on appuie sur un element de la liste on fait appelle a l'activite Carrousel
                Intent i = new Intent(getApplicationContext(), Carrousel.class).putExtra("espace", position).putExtra("batiment", numBat);
                startActivity(i);

            }

        });


        //On appuie sur la bouton flottant
        FloatingActionButton fab = findViewById(R.id.fab2);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //Ajouter un nouveaux espace
                Intent i = new Intent(getApplicationContext(), AjoutEspace.class).putExtra("espace", numBat);
                startActivity(i);
            }
        });

    }
}
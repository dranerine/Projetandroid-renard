package com.example.projetandroid_renard;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private List<Batiment> listBati;
    private AlertDialog alertDialog;
    private ChargementDonnee chargD;
    private MyListAdapterBatiment adapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        chargD = new ChargementDonnee(getSharedPreferences("shared preferences", MODE_PRIVATE));
        listBati = chargD.getListBati();


        //Afficher la listView
        String[] titre = new String[listBati.size()];

        for (int i = 0; i < listBati.size(); i++) {
            titre[i] = listBati.get(i).getNom();
        }

        adapter = new MyListAdapterBatiment(this, listBati, titre);
        ListView listView = (ListView) findViewById(R.id.list_view);


        listView.setAdapter(adapter);


        //Clique long sur un truc pur popup suppr et modif
        listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> arg0, View arg1, int pos, long id) {
                //TODO faire imageButton qui s'ajoute à la list


                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle(R.string.Bati_popTitre);
                builder.setMessage(listBati.get(pos).getNom());

                builder.setNegativeButton(R.string.Bati_popBoutonS, new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {


                        listBati.remove(pos);

                        // on met à jout l'array adapter un initilisant un nouveau
                        String[] t;
                        if (listBati.size() == 0) {
                            t = new String[0];
                        } else {

                            t = new String[listBati.size()];

                            for (int i = 0; i < listBati.size(); i++) {
                                titre[i] = listBati.get(i).getNom();
                            }
                        }

                        adapter = new MyListAdapterBatiment(MainActivity.this, listBati, t);

                        chargD.saveData();
                        //TODO mettre à jour la list
                        adapter.notifyDataSetChanged();
                        listView.setAdapter(adapter);

                    }
                });

                builder.setPositiveButton(R.string.Bati_popBoutonM, new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                        builder.setTitle(R.string.Bati_popTitre);


                        LinearLayout layout = new LinearLayout(getApplicationContext());
                        layout.setOrientation(LinearLayout.VERTICAL);


                        EditText input1 = new EditText(builder.getContext());
                        EditText input2 = new EditText(builder.getContext());


                        input1.setInputType(InputType.TYPE_CLASS_TEXT);
                        input2.setInputType(InputType.TYPE_CLASS_TEXT);
                        input1.setText(listBati.get(pos).getNom());
                        input2.setText(listBati.get(pos).getDescription());

                        layout.addView(input1);
                        layout.addView(input2);
                        builder.setView(layout);

                        builder.setPositiveButton(R.string.Bati_popMbouton, new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int id) {

                                Batiment bch = listBati.get(pos);
                                if (input1.getText().toString().isEmpty()) {
                                    Toast.makeText(getApplicationContext(), R.string.Bati_popMauvais, Toast.LENGTH_SHORT).show();

                                } else {
                                    bch.setNom(input1.getText().toString());
                                    bch.setDescription(input2.getText().toString());
                                }


                                listBati.set(pos, bch);
                                adapter.changerList(listBati);
                                chargD.saveData();
                                adapter.notifyDataSetChanged();

                            }
                        });

                        builder.setCancelable(true);
                        alertDialog = builder.create();

                        alertDialog.show();

                    }
                });
                builder.setCancelable(true);
                alertDialog = builder.create();

                alertDialog.show();

                return true;
            }
        });


        // On clique sur un élément de la list

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

                Intent i = new Intent(getApplicationContext(), Page_Espace.class).putExtra("batiment", position);
                startActivity(i);
            }
        });


        //Ajouter un nouveaux batiment

        FloatingActionButton fab = findViewById(R.id.fab);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(getApplicationContext(), AjoutBatiment.class);
                startActivity(i);
            }
        });

    }
}
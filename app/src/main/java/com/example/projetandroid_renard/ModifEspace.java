package com.example.projetandroid_renard;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class ModifEspace extends AppCompatActivity {
    char orientation;
    String nomFichier;
    ChargementDonnee chargD;
    Batiment batiment;
    Espace espace;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_modif_espace);

        int numBati = getIntent().getIntExtra("batiment", 0);
        int numEsp = getIntent().getIntExtra("espace", 0);


        //récupération du batiment

        chargD = new ChargementDonnee(getSharedPreferences("shared preferences", MODE_PRIVATE));
        batiment = chargD.getBatiment(numBati);
        espace = batiment.getListEspace().get(numEsp);

        //Log.i("AjoutEspace", "--------------------------------___________$$$$$$$$$$$ list espace  "+batiment.getListEspace().size());


        //on génére l'id de l'espace
        //token = espace.getNom();

        Mur nord = espace.getListMurIndex(0);
        Mur sud = espace.getListMurIndex(1);
        Mur est = espace.getListMurIndex(2);
        Mur ouest = espace.getListMurIndex(3);

        //On remplit les formulaires parce qu'il a été enregistrer

        ///
        EditText nom = findViewById(R.id.EditTextModifEspace);
        EditText description = findViewById(R.id.EditTextModifEspace2);

        Log.i("ModifEspace", "--------------------------------___________$$$$$$$$$$$" + nom);

        nom.setText(espace.getNom());
        description.setText(espace.getDescription());

        //on remplit les imageButton avec les images déjà prise

        Bitmap[] tabBm = new Bitmap[4];

        for (int i = 0; i <= 3; i++) {
            FileInputStream fis = null;
            try {
                fis = openFileInput(espace.getListMurIndex(i).getNom() + ".data");
            } catch (FileNotFoundException e) {
                e.printStackTrace();
                Toast.makeText(getApplicationContext(), R.string.espace_toastmarchFonctionP + espace.getListMur()[i].getNom() + ")", Toast.LENGTH_SHORT).show();

            }
            tabBm[i] = BitmapFactory.decodeStream(fis);
        }
        ImageButton imN = this.findViewById(R.id.imageButtonModifN);
        imN.setImageBitmap(tabBm[0]);
        ImageButton imE = this.findViewById(R.id.imageButtonModifE);
        imE.setImageBitmap(tabBm[1]);
        ImageButton imS = this.findViewById(R.id.imageButtonModifS);
        imS.setImageBitmap(tabBm[2]);
        ImageButton imO = this.findViewById(R.id.imageButtonModifO);
        imO.setImageBitmap(tabBm[3]);


        //Ajout des photos dans le stockage

        //photo Nord
        ImageButton bn = findViewById(R.id.imageButtonModifN);

        bn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                // TODO Auto-generated method stub
                orientation = 'N';
                nomFichier = nord.getNom();

                prendrePhoto();

                //Log.i("AjoutEspace", "--------------------------------___________$$$$$$$$$$$"+est.getNom()+sud.getNom()+ nord.getNom());

                //Toast.makeText(AjoutEspace.this, "-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_--_-_"+ nord, Toast.LENGTH_LONG).show();

            }
        });

        //photo Sud
        ImageButton bs = findViewById(R.id.imageButtonModifS);

        bs.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                // TODO Auto-generated method stub
                orientation = 'S';
                nomFichier = sud.getNom();
                prendrePhoto();


            }
        });

        //photo Est
        ImageButton be = findViewById(R.id.imageButtonModifE);

        be.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                // TODO Auto-generated method stub
                orientation = 'E';
                nomFichier = est.getNom();
                prendrePhoto();

            }
        });

        //photo Ouest
        ImageButton bo = findViewById(R.id.imageButtonModifO);

        bo.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                // TODO Auto-generated method stub
                orientation = 'O';
                nomFichier = ouest.getNom();
                prendrePhoto();

            }
        });


        //Validation du button ajouté
        Button bF = findViewById(R.id.buttonVModifEspace);

        bF.setOnClickListener(new View.OnClickListener() {

            public void onClick(View v) {
                EditText nom = findViewById(R.id.EditTextModifEspace);
                EditText description = findViewById(R.id.EditTextModifEspace2);

                if (nom.getText().toString().isEmpty()) {
                    Toast.makeText(ModifEspace.this, R.string.espace_toastrensNom, Toast.LENGTH_LONG).show();

                } else {

                    //on enregistre les modifcations

                    espace.setNom(nom.getText().toString());
                    espace.setDescription(description.getText().toString());

                    //on remplace les photos
                    Mur[] lis = {nord, est, sud, ouest};
                    espace.setListMur(lis);
                    //ajout de l'espace dans le bati

                    //Log.i("AjoutEspace", "--------------------------------___________$$$$$$$$$$$"+espace.getNom());

                    //batiment.setEspace(espace);
                    //mise à jour du batiment dans la liste des batiments
                    //chargD.setBatiment(numBati, batiment);
                    chargD.saveData();

                    Intent i = new Intent(getApplicationContext(), Page_Espace.class).putExtra("batiment", numBati);
                    startActivity(i);


                }

            }

        });


        //Validation du button ajouté
        Button bF2 = findViewById(R.id.buttonVModifEspace2);

        bF2.setOnClickListener(new View.OnClickListener() {

            public void onClick(View v) {

                //redirection vers l'activite qui permet de modifier les portes aux photos
                Intent i = new Intent(getApplicationContext(), ajoutPorteT.class).putExtra("batiment", numBati).putExtra("espace", numEsp);
                startActivity(i);

            }

        });


    }


    @Override
    protected void onActivityResult(int resquestCode, int resultCode, Intent data) {
        super.onActivityResult(resquestCode, resultCode, data);
        if (resquestCode == 0 && resultCode == RESULT_OK) {
            Bundle extras = data.getExtras();
            Bitmap imageBitmap = (Bitmap) extras.get("data");
            Toast.makeText(ModifEspace.this, "La photo de l'orientation " + orientation + " a été prise", Toast.LENGTH_LONG).show();

            //changement photo dans imageView

            String photoPrise = "R.id.imageButtonAjout" + orientation;


            ImageButton imV;

            switch (orientation) {
                case 'N':
                    imV = (ImageButton) this.findViewById(R.id.imageButtonModifN);
                    break;
                case 'O':
                    imV = (ImageButton) this.findViewById(R.id.imageButtonModifO);
                    break;
                case 'E':
                    imV = (ImageButton) this.findViewById(R.id.imageButtonModifE);
                    break;
                default:
                    imV = (ImageButton) this.findViewById(R.id.imageButtonModifS);

            }


            imV.setImageBitmap(imageBitmap);


            FileOutputStream fos = null;
            try {
                Log.i("AjoutEspace", "-------------------------------____________________-" + nomFichier);

                fos = openFileOutput(nomFichier + ".data", MODE_PRIVATE);
                imageBitmap.compress(Bitmap.CompressFormat.PNG, 100, fos);

                fos.flush();
                fos.close();
            } catch (FileNotFoundException e) {
                e.printStackTrace();
                Toast.makeText(ModifEspace.this, R.string.espace_toastmarchPas + " FileNotFoundException", Toast.LENGTH_LONG).show();

            } catch (IOException e) {
                e.printStackTrace();
                Toast.makeText(ModifEspace.this, R.string.espace_toastmarchPas + "IOException", Toast.LENGTH_LONG).show();

            }

        }
    }


    public void prendrePhoto() {

        Intent i = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (i.resolveActivity(getPackageManager()) != null)
            startActivityForResult(i, 0);
    }


}
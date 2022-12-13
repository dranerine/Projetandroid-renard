package com.example.projetandroid_renard;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.Base64;

public class AjoutEspace extends AppCompatActivity {

    private String token; //id de l'espace
    private char orientation;
    private String nomFichier;
    private ChargementDonnee chargD;
    private Batiment batiment;


    /**
     * Ajout espace permet d'ajouter un nouveau espace dans un batiment
     * L'ajout se fait a partir d'un formulaire dans le layout activity_ajout_espace
     * Un espace contient un nom, une description, 4 photos, ainsi si l'utilisateur souhaite un porte pour les photos (geree dans une autre activite)
     *
     * @param savedInstanceState
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ajout_espace);

        //récupération du batiment

        int numBati = getIntent().getIntExtra("espace", 0);

        chargD = new ChargementDonnee(getSharedPreferences("shared preferences", MODE_PRIVATE));
        batiment = chargD.getBatiment(numBati);



        //on génére l'id de l'espace pour le retrouver
        token = getToken();

        //on crée les 4 murs avec un nom, il contiennent chacun les informations des photo et des portes
        Mur nord = new Mur("phaprendre");
        Mur sud = new Mur("phaprendre");
        Mur est = new Mur("phaprendre");
        Mur ouest = new Mur("phaprendre");


        //Ajout des photos dans le stockage

        //photo Nord
        ImageButton bn = findViewById(R.id.imageButtonAjoutN);

        bn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                // TODO Auto-generated method stub
                orientation = 'N';
                nomFichier = token + "_orientation_" + orientation;
                nord.setNom(nomFichier); //on définit bien le nom

                prendrePhoto(); //Methode qui permet d'ouvrir l'appareil photo de l'utilisateur


            }
        });

        //photo Sud
        ImageButton bs = findViewById(R.id.imageButtonAjoutS);

        bs.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                // TODO Auto-generated method stub
                orientation = 'S';
                nomFichier = token + "_orientation_" + orientation;
                sud.setNom(nomFichier);
                prendrePhoto(); //Methode qui permet d'ouvrir l'appareil photo de l'utilisateur

            }
        });

        //photo Est
        ImageButton be = findViewById(R.id.imageButtonAjoutE);

        be.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                // TODO Auto-generated method stub
                orientation = 'E';
                nomFichier = token + "_orientation_" + orientation;
                est.setNom(nomFichier);
                prendrePhoto(); //Methode qui permet d'ouvrir l'appareil photo de l'utilisateur

            }
        });

        //photo Ouest
        ImageButton bo = findViewById(R.id.imageButtonAjoutO);

        bo.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                // TODO Auto-generated method stub
                orientation = 'O';
                nomFichier = token + "_orientation_" + orientation;
                ouest.setNom(nomFichier);
                prendrePhoto(); //Methode qui permet d'ouvrir l'appareil photo de l'utilisateur

            }
        });


        //Validation du button ajouté
        Button bF = findViewById(R.id.buttonVAjoutEspace);

        bF.setOnClickListener(new View.OnClickListener() {

            public void onClick(View v) {
                //Formulaire
                EditText nom = findViewById(R.id.EditTextAjoutEspace);
                EditText description = findViewById(R.id.EditTextAjoutEspace2);

                if (nom.getText().toString().isEmpty()) { //regarde si l'espace aura bien un nom
                    Toast.makeText(AjoutEspace.this, R.string.espace_toastrensNom, Toast.LENGTH_LONG).show();

                } else {
                    //on regarde si il pas manque une photo
                    if (nord.getNom() == "phaprendre" || sud.getNom() == "phaprendre" || est.getNom() == "phaprendre" || ouest.getNom() == "phaprendre") {

                        Toast.makeText(AjoutEspace.this, R.string.espace_toastmqPh, Toast.LENGTH_LONG).show();

                    } else {
                        //on enregistre l'espace

                        Espace espace = new Espace(nom.getText().toString(), description.getText().toString());
                        //placement important car utile pour le carrousel
                        Mur[] lis = {nord, est, sud, ouest};
                        espace.setListMur(lis);

                        //ajout de l'espace dans le bati
                        batiment.setEspace(espace);

                        //mise à jour du batiment dans la liste des batiments
                        chargD.setBatiment(numBati, batiment);
                        chargD.saveData();


                        //redirection vers l'activite qui ajoute les portes aux photos
                        Intent i = new Intent(getApplicationContext(), ajoutPorteT.class).putExtra("batiment", numBati).putExtra("espace", batiment.getListEspace().size() - 1);
                        startActivity(i);


                    }

                }

            }

        });


    }


    @Override
    protected void onActivityResult(int resquestCode, int resultCode, Intent data) {
        super.onActivityResult(resquestCode, resultCode, data);
        if (resquestCode == 0 && resultCode == RESULT_OK) {
            Bundle extras = data.getExtras();
            Bitmap imageBitmap = (Bitmap) extras.get("data");
            //Toast.makeText(AjoutEspace.this, "La photo de l'orientation " + orientation + " a été prise", Toast.LENGTH_LONG).show();

            //changement photo dans imageView

            String photoPrise = "R.id.imageButtonAjout" + orientation;


            ImageButton imV;

            switch (orientation) {
                case 'N':
                    imV = (ImageButton) this.findViewById(R.id.imageButtonAjoutN);
                    break;
                case 'O':
                    imV = (ImageButton) this.findViewById(R.id.imageButtonAjoutO);
                    break;
                case 'E':
                    imV = (ImageButton) this.findViewById(R.id.imageButtonAjoutE);
                    break;
                default:
                    imV = (ImageButton) this.findViewById(R.id.imageButtonAjoutS);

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
                Toast.makeText(AjoutEspace.this, R.string.espace_toastmarchPas + "FileNotFoundException", Toast.LENGTH_LONG).show();

            } catch (IOException e) {
                e.printStackTrace();
                Toast.makeText(AjoutEspace.this, R.string.espace_toastmarchPas + "IOException", Toast.LENGTH_LONG).show();

            }

        }
    }


    public void prendrePhoto() {

        Intent i = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (i.resolveActivity(getPackageManager()) != null) startActivityForResult(i, 0);
    }

    public static String getToken() {
        SecureRandom secureRandom = new SecureRandom();
        Base64.Encoder base64Encoder = null;
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            base64Encoder = Base64.getUrlEncoder();
            byte[] randomBytes = new byte[32];
            secureRandom.nextBytes(randomBytes);
            return base64Encoder.encodeToString(randomBytes);

        } else {
            return null;
        }

    }


}
package com.example.projetandroid_renard;

import android.content.Intent;
import android.graphics.*;
import android.os.Bundle;
import android.util.Log;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class Carrousel extends AppCompatActivity implements SurfaceHolder.Callback {

    ChargementDonnee chargD;
    Batiment batiment;
    Espace espace;
    private SurfaceView sv;
    SurfaceHolder holder;
    Canvas canvas;
    Mur murCourant;
    private Paint paint;
    private int numBati;
    private boolean accesUneFois = false;


    /**
     * Carrousel est lie au layout activity_carrousel
     * Cette activite permet d'affiche en grand les photos d'un espace
     * et de changer de photos grace aux boutons placer de gauche a droite de l'image
     *
     * @param savedInstanceState
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_carrousel);

        //Chargement donnees
        numBati = getIntent().getIntExtra("batiment", 0);
        int numEspace = getIntent().getIntExtra("espace", 0);
        char orientMur = getIntent().getCharExtra("orientation", 'N');
        String redirect = getIntent().getStringExtra("redirection");

        chargD = new ChargementDonnee(getSharedPreferences("shared preferences", MODE_PRIVATE));
        batiment = chargD.getBatiment(numBati);
        espace = batiment.getListEspace().get(numEspace); //recuperation de l'espace dont on va affiches c'est image


        Bitmap[] tabBm = new Bitmap[4];// definition d'un tableau de bitmap qui aura les 4 photos

        //Création de la porte
        sv = findViewById(R.id.surfaceViewCar);
        sv.setZOrderOnTop(true);
        holder = sv.getHolder();
        holder.setFormat(PixelFormat.TRANSPARENT);
        sv.getHolder().addCallback(this);

        paint = new Paint();
        paint.setColor(0x60000000);
        paint.setStrokeWidth(10);


        //ouverture des images en bitmap et insertion dans le tableau
        for (int i = 0; i <= 3; i++) {
            FileInputStream fis = null;
            try {
                fis = openFileInput(espace.getListMur()[i].getNom() + ".data"); //on ouvre l'image est on le met dans un FileInputStream
            } catch (FileNotFoundException e) {
                e.printStackTrace();
                Toast.makeText(getApplicationContext(), "Chargement de la photo " + espace.getListMur()[i].getNom() + " pas réussie", Toast.LENGTH_SHORT).show();

            }
            tabBm[i] = BitmapFactory.decodeStream(fis); // dechiffre la fileinput

            //ajout de la porte
        }

        ImageView user_image = (ImageView) this.findViewById(R.id.image_viewCarrousel);
        //Bitmap bMapScaled = Bitmap.createScaledBitmap(bm, 100, 100, true);


        murCourant = espace.getListMurIndex(0);

        // on met dans le bon sens lorsque on arrive d'une porte
        final int[] photoCour = {0};
        int indexMur=0;

        if( redirect == null){
            murCourant = espace.getListMurIndex(0);


        } else {
            // il faut qu'on decale tout de 2 pour que la porte soit derriere
            switch (orientMur) {
                case 'N':
                    indexMur = 2;
                    murCourant = espace.getListMurIndex(2);

                    break;
                case 'E':
                    indexMur = 3;
                    murCourant = espace.getListMurIndex(3);
                    break;
                case 'S':
                    indexMur = 0;
                    murCourant = espace.getListMurIndex(0);

                    break;
                case 'O':
                    indexMur = 1;
                    murCourant = espace.getListMurIndex(1);
                    break;
                default: // mur defaut le nord
                    indexMur = 2;
                    murCourant = espace.getListMurIndex(2);


            }


            //on set la premiere image quand l'utilisateur arrive
        }
        photoCour[0] = indexMur;
        user_image.setImageBitmap(tabBm[photoCour[0]]);


        // On appuie sur le bouton de droite
        Button boutD = (Button) this.findViewById(R.id.buttonCarrousel1);
        boutD.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                photoCour[0]++;
                if (photoCour[0] == 4) {// on revient a 0 si on est trop haut
                    photoCour[0] = 0;
                }
                user_image.setImageBitmap(tabBm[photoCour[0]]); // on change la photo

                //on met une porte si le mur en posse une
                murCourant = espace.getListMurIndex(photoCour[0]);


                if (murCourant.getX() != 0 && murCourant.getX2() != 0) {

                    canvas = holder.lockCanvas();
                    canvas.drawColor(Color.TRANSPARENT, PorterDuff.Mode.CLEAR);
                    canvas.drawRect(murCourant.getX(), murCourant.getY(), murCourant.getX2(), murCourant.getY2(), paint);
                    holder.unlockCanvasAndPost(canvas);
                } else {
                    Canvas canvas = sv.getHolder().lockCanvas();
                    canvas.drawColor(Color.TRANSPARENT, PorterDuff.Mode.CLEAR);

                    sv.getHolder().unlockCanvasAndPost(canvas);
                }

            }
        });


        // On appuie sur le bouton de gauche
        Button boutG = (Button) this.findViewById(R.id.buttonCarrousel2);
        boutG.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                photoCour[0]--;
                if (photoCour[0] == -1) { // on revient a 3 si on est trop bas
                    photoCour[0] = 3;
                }
                user_image.setImageBitmap(tabBm[photoCour[0]]); // on change la photo


                //on met une porte si le mur en posse une
                murCourant = espace.getListMurIndex(photoCour[0]);

                if (murCourant.getX() != 0 && murCourant.getX2() != 0) {

                    canvas = holder.lockCanvas();
                    canvas.drawColor(Color.TRANSPARENT, PorterDuff.Mode.CLEAR);
                    canvas.drawRect(murCourant.getX(), murCourant.getY(), murCourant.getX2(), murCourant.getY2(), paint);
                    holder.unlockCanvasAndPost(canvas);
                } else {
                    Canvas canvas = sv.getHolder().lockCanvas();
                    canvas.drawColor(Color.TRANSPARENT, PorterDuff.Mode.CLEAR);


                    sv.getHolder().unlockCanvasAndPost(canvas);
                }

            }
        });
    }


    @Override
    public boolean onTouchEvent(MotionEvent event) {
        //on met les coordonnees a jour
        int x = (int) event.getX(0);
        int y = (int) event.getY(0) - 350;
        char ch = murCourant.getOrientation();


        if (x < murCourant.getX() && x > murCourant.getX2() && y > murCourant.getY() && y < murCourant.getY2() ) {

            Log.i("Carrousel ", "==================================================dflkjgsdmlkqdj====================="+ch);

            Intent i = new Intent(getApplicationContext(), Carrousel.class).putExtra("espace", murCourant.getEspaceIndex()).putExtra("batiment", numBati).putExtra("orientation", murCourant.getOrientation()).putExtra("redirection", "redirection");
            startActivity(i);
        } else {
            if (x > murCourant.getX() && x < murCourant.getX2() && y < murCourant.getY() && y > murCourant.getY2() ) {
                Log.i("Carrousel ", "==================================================dflkjgsdmlkqdj====================="+ch);

                Intent i = new Intent(getApplicationContext(), Carrousel.class).putExtra("espace", murCourant.getEspaceIndex()).putExtra("batiment", numBati).putExtra("orientation", murCourant.getOrientation()).putExtra("redirection", "redirection");
                startActivity(i);
            }
        }



        return super.onTouchEvent(event);
    }

    @Override
    public void surfaceCreated(@NonNull SurfaceHolder holder) {


        SurfaceHolder holder2 = sv.getHolder();

        canvas = holder2.lockCanvas();
        canvas.drawColor(Color.TRANSPARENT, PorterDuff.Mode.CLEAR);
        canvas.drawRect(murCourant.getX(), murCourant.getY(), murCourant.getX2(), murCourant.getY2(), paint);
        holder2.unlockCanvasAndPost(canvas);

    }

    @Override
    public void surfaceChanged(@NonNull SurfaceHolder holder, int format, int width, int height) {


    }

    @Override
    public void surfaceDestroyed(@NonNull SurfaceHolder holder) {

    }
}
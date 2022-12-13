package com.example.projetandroid_renard;

import android.content.DialogInterface;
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
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class ajoutPorteT extends AppCompatActivity implements SurfaceHolder.Callback {


    private ChargementDonnee chargD;
    private Batiment batiment;
    private Espace espace;

    private SurfaceView sv;
    private Paint paint;
    private SurfaceHolder holder;
    private int numBati;
    private int numEspace;
    private int espaceAJout;
    private static int orientation;
    private static char orientationChar;
    private Canvas canvas;
    private Mur murCourant;

    int x = 0;
    int y = 0;
    int x2 = 0;
    int y2 = 0;


    /**
     * @param savedInstanceState
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ajout_porte_t);


        //récupération des donnes
        numBati = getIntent().getIntExtra("batiment", 0);
        numEspace = getIntent().getIntExtra("espace", 0);
        espaceAJout = getIntent().getIntExtra("espaceAJout", 0);


        chargD = new ChargementDonnee(getSharedPreferences("shared preferences", MODE_PRIVATE));
        batiment = chargD.getBatiment(numBati);
        espace = batiment.getListEspace().get(numEspace);


        //on regarde si on a un espace ajout si oui on desactive le boutton

        if (espaceAJout != 0) {
            Button buF = findViewById(R.id.buttonPasserPorte);
            buF.setVisibility(View.INVISIBLE);


        }
        sv = findViewById(R.id.surfaceView);
        sv.setZOrderOnTop(true);
        holder = sv.getHolder();
        holder.setFormat(PixelFormat.TRANSPARENT);
        sv.getHolder().addCallback(this);


        paint = new Paint();
        paint.setColor(0x60000000);
        paint.setStrokeWidth(10);

        String[] choixPhoto = new String[4];


        Bitmap[] tabBm = new Bitmap[4];

        int j = 0;
        for (int i = 0; i <= 3; i++) {
            FileInputStream fis = null;
            try {
                fis = openFileInput(espace.getListMur()[i].getNom() + ".data");

            } catch (FileNotFoundException e) {
                e.printStackTrace();
                Toast.makeText(getApplicationContext(), "Chargement de la photo " + espace.getListMur()[i].getNom() + " pas réussie", Toast.LENGTH_SHORT).show();

            }
            tabBm[i] = BitmapFactory.decodeStream(fis);
        }
        //Log.i("Carrousel", "--------------------------------___________$$$$$$$$$$$   "+tabBm.length);


        ImageView user_image = (ImageView) this.findViewById(R.id.imageViewT);
        //Bitmap bMapScaled = Bitmap.createScaledBitmap(bm, 100, 100, true);


        // on le place au nord

        user_image.setImageBitmap(tabBm[0]);
        murCourant = espace.getListMurIndex(0);
        orientation = 0;

        Button bu = findViewById(R.id.buttonchangerPhoto);
        bu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                AlertDialog alertDialog;
                AlertDialog.Builder builder = new AlertDialog.Builder(ajoutPorteT.this);
                builder.setTitle(R.string.espace_porteChgTitre);
                builder.setItems(new CharSequence[]{"Nord", "Est", "Sud", "Ouest"},
                        new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                // The 'which' argument contains the index position
                                // of the selected item
                                switch (which) {
                                    case 0:
                                        user_image.setImageBitmap(tabBm[0]);
                                        orientation = 0;
                                        murCourant = espace.getListMurIndex(0);
                                        orientationChar = 'N';
                                        mettreAJourCanvas();
                                        break;
                                    case 1:
                                        user_image.setImageBitmap(tabBm[1]);
                                        orientation = 1;
                                        murCourant = espace.getListMurIndex(1);
                                        orientationChar = 'E';
                                        mettreAJourCanvas();
                                        break;
                                    case 2:
                                        user_image.setImageBitmap(tabBm[2]);
                                        orientation = 2;
                                        murCourant = espace.getListMurIndex(2);
                                        orientationChar = 'S';
                                        mettreAJourCanvas();
                                        break;
                                    case 3:
                                        user_image.setImageBitmap(tabBm[3]);
                                        orientation = 3;
                                        murCourant = espace.getListMurIndex(3);
                                        orientationChar = 'O';

                                        mettreAJourCanvas();
                                        break;
                                }
                            }
                        });

                builder.setCancelable(true);
                alertDialog = builder.create();

                alertDialog.show();

            }
        });


        Button buF = findViewById(R.id.buttonPasserPorte);
        buF.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                Intent i = new Intent(getApplicationContext(), Page_Espace.class).putExtra("batiment", numBati);
                startActivity(i);
            }
        });


    }

    private void mettreAJourCanvas() {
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

    @Override
    public boolean onTouchEvent(MotionEvent event) {

        if (event.getAction() == MotionEvent.ACTION_UP && x != 0 && y != 0 && x2 != 0 && y2 != 0) {
            //enregistrement coord


            // on regarde si le mur ne possèdent pas deja une porte si oui on enleve l'autre porte
            Mur mur = espace.getListMurIndex(orientation);
            if (mur.getX() != 0 && mur.getX2() != 0) {

                Espace espaceEnleve = batiment.getListEspace().get(mur.getEspaceIndex()); // un prend l'espace relie par cette porte pour lui enlever les valeurs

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


                //mur ou on enleve la porte
                Mur murEnv = espaceEnleve.getListMurIndex(indexMur);
                murEnv.ModifPorte(0, 'N', 0, 0, 0, 0);

                mur.ModifPorte(0, 'N', 0, 0, 0, 0);

            }
            //on definit les coordonnes de la porte
            espace.getListMurIndex(orientation).setCoord(x, y, x2, y2);


            // si espaceAjout !=0 on est dans la partie ou il faut relier les portes
            if (espaceAJout != 0) {
                char orientationMur = getIntent().getCharExtra("MurConnexion", 'N');
                Espace espaceConnect = batiment.getListEspace().get(espaceAJout); // on prend l'espace qui va etre relie

                int indexMur = 0;
                switch (orientationMur) {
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

                Mur murC = espaceConnect.getListMurIndex(indexMur); //mur qui a la porte relie a espace


                //Ajout de l'espace qui est dans la porte
                mur.setOrientationPorte(orientationMur);
                mur.setEspace(espaceAJout);


                //Ajout de l'espace qui est dans la porte
                murC.setOrientationPorte(orientationChar);
                murC.setEspace(numEspace);

                chargD.saveData();

                Intent i = new Intent(getApplicationContext(), Page_Espace.class).putExtra("batiment", numBati);
                startActivity(i);

                return super.onTouchEvent(event);
            } else {
                chargD.saveData();

                Intent i = new Intent(getApplicationContext(), ListEspacePorte.class).putExtra("batiment", numBati).putExtra("espace", numEspace).putExtra("MurConnexion", orientationChar);
                startActivity(i);

            }
        }

        if (event.getPointerCount() == 2) {

            //on met les coordonnees a jour
            x = (int) event.getX(0);
            y = (int) event.getY(0) - 350;
            x2 = (int) event.getX(1);
            y2 = (int) event.getY(1) - 350;


            new Thread(new Runnable() {
                @Override
                public void run() {
                    if (x != 0) {

                        SurfaceHolder holder = sv.getHolder();
                        Canvas canvas = holder.lockCanvas();
                        canvas.drawColor(Color.TRANSPARENT, PorterDuff.Mode.CLEAR);
                        canvas.drawRect(x, y, x2, y2, paint);
                        holder.unlockCanvasAndPost(canvas);
                    }
                }
            }).start();

        }

        return super.onTouchEvent(event);
    }

    @Override
    public void surfaceCreated(@NonNull SurfaceHolder holder) {

        SurfaceHolder holder2 = sv.getHolder();

        canvas = holder2.lockCanvas();
        Log.i("Carrousel", "=======================+======+=+=++" + canvas);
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
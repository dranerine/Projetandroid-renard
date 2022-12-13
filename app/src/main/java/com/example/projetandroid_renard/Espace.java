package com.example.projetandroid_renard;

public class Espace {

    private String nom;
    private String description;
    private Mur[] listMur;


    /**
     * Constructeur espace
     *
     * @param nom
     * @param description
     */
    public Espace(String nom, String description) {
        this.nom = nom;
        this.description = description;
        listMur = new Mur[4]; //on definit sur 4 car il y aura au max 4 photos
    }

    /**
     * Guetteur Nom
     *
     * @return
     */
    public String getNom() {
        return this.nom;
    }

    /**
     * Setteur du Nom
     *
     * @param n
     */
    public void setNom(String n) {
        this.nom = n;
    }

    /**
     * Guetteur Description
     *
     * @return
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * Setteur de la description
     *
     * @param d
     */
    public void setDescription(String d) {
        this.description = d;
    }

    /**
     * Guetteur ListMur
     *
     * @return
     */
    public Mur[] getListMur() {
        return listMur;
    }

    /**
     * Guetteur d'un element de ListMur
     *
     * @return
     */
    public Mur getListMurIndex(int index) {
        return listMur[index];
    }

    /**
     * Setteur d'un element de ListMur
     *
     * @param index
     * @param mur
     * @return
     */
    public void setListMurIndex(int index, Mur mur) {
        listMur[index] = mur;
    }

    /**
     * Setteur du tableau listMur
     *
     * @param m
     */
    public void setListMur(Mur[] m) {
        listMur = m;
    }
}

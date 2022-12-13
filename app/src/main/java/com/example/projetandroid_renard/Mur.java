package com.example.projetandroid_renard;

public class Mur {

    private String nom;
    private int x1, y1, x2, y2;
    private int espaceIndex;
    private char orientationPorte;


    /**
     * Mur contient les informations de la photo comme :
     * le nom de la photo pour la retrouver
     * les informations des coordonnées pour place une porte, ainsi que l'espace auxquels est relié la porte et la direction de l'autre porte
     *
     * @param nom
     */
    public Mur(String nom) {
        this.nom = nom;
        this.espaceIndex = 0;
        //this.orientationPorte = 'N';
        this.x1 = 0;
        this.x2 = 0;
        this.y1 = 0;
        this.y2 = 0;
    }

    /**
     * Guetteur de Nom
     *
     * @return
     */
    public String getNom() {
        return this.nom;
    }

    /**
     * Guetteur de EspaceIndex
     *
     * @return
     */
    public int getEspaceIndex() {
        return this.espaceIndex;
    }

    /**
     * Guetteur de Orientation
     *
     * @return
     */
    public char getOrientation() {
        return this.orientationPorte;
    }

    /**
     * Guetteur de X
     *
     * @return
     */
    public int getX() {
        return this.x1;
    }

    /**
     * Guetteur de X2
     *
     * @return
     */
    public int getX2() {
        return this.x2;
    }

    /**
     * Guetteur de X
     *
     * @return
     */
    public int getY() {
        return this.y1;
    }

    /**
     * Guetteur de X2
     *
     * @return
     */
    public int getY2() {
        return this.y2;
    }

    /**
     * Setteur de Nom
     *
     * @param n
     */
    public void setNom(String n) {
        nom = n;
    }


    /**
     * Méhtode qui ajoute toutes les informations necessaires pour ajouter une portes en fonction des parametre
     *
     * @param esp
     * @param or
     * @param x1
     * @param y1
     * @param x2
     * @param y2
     */
    public void ajouterPorte(int esp, char or, int x1, int y1, int x2, int y2) {
        this.espaceIndex = esp;
        this.orientationPorte = or;
        this.x1 = x1;
        this.x2 = x2;
        this.y1 = y1;
        this.y2 = y2;

    }

    /**
     * Méhtode qui modifie toutes les informations necessaires pour ajouter une portes en fonction des parametre
     *
     * @param esp
     * @param or
     * @param x1
     * @param y1
     * @param x2
     * @param y2
     */
    public void ModifPorte(int esp, char or, int x1, int y1, int x2, int y2) {
        espaceIndex = esp;
        orientationPorte = or;
        this.x1 = x1;
        this.x2 = x2;
        this.y1 = y1;
        this.y2 = y2;

    }

    /**
     * Méthode qui set juste les coordonnées
     *
     * @param x1
     * @param y1
     * @param x2
     * @param y2
     */
    public void setCoord(int x1, int y1, int x2, int y2) {
        this.x1 = x1;
        this.x2 = x2;
        this.y1 = y1;
        this.y2 = y2;
    }

    /**
     * Setteur de OrientationPorte
     *
     * @param orientationPorte
     */
    public void setOrientationPorte(char orientationPorte) {

        this.orientationPorte = orientationPorte;
    }

    /**
     * Setteur de Espace
     *
     * @param espac
     */
    public void setEspace(int espac) {
        this.espaceIndex = espac;
    }
}

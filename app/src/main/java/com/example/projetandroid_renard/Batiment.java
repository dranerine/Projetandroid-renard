package com.example.projetandroid_renard;

import java.util.ArrayList;
import java.util.List;

public class Batiment {

    private String nom;
    private String description;
    private List<Espace> listEspace;


    /**
     * Contructeur de Batiment qui contient un nom, une description et qui initialise la liste de ces espaces
     *
     * @param nom
     * @param description
     */
    public Batiment(String nom, String description) {
        this.nom = nom;
        this.description = description;
        listEspace = new ArrayList<>();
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
     * Guetteur de Description
     *
     * @return
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * Guetteur de ListEspace
     *
     * @return
     */
    public List<Espace> getListEspace() {
        return listEspace;
    }

    /**
     * Setteur qui permet d'ajouter un nouveaux espace dans la liste
     *
     * @param espace
     */
    public void setEspace(Espace espace) {
        listEspace.add(espace);

    }

    /**
     * Setteur de Nom
     *
     * @param n
     */
    public void setNom(String n) {
        this.nom = n;
    }

    /**
     * Setteur de Description
     *
     * @param d
     */
    public void setDescription(String d) {
        this.description = d;
    }


}
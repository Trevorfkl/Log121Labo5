package com.example.commande;

import com.example.modele.Perspective;

public class CommandeZoom implements Commande {
    private Perspective perspective;
    private double zoomAncien;
    private double zoomNouveau;

    public CommandeZoom(Perspective perspective, double zoomAncien, double zoomNouveau){
        this.perspective = perspective;
        this.zoomAncien = zoomAncien;
        this.zoomNouveau = zoomNouveau;
    }

    @Override
    public void execute(){
        perspective.setZoom(zoomNouveau);
    }

    @Override 
    public void defaire(){
        perspective.setZoom(zoomAncien);
    }

    @Override 
    public void refaire(){
        perspective.setZoom(zoomAncien);
    }

    @Override 
    public Perspective getPerspective(){
        return perspective;
    } 
}

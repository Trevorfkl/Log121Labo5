package com.example.commande;

import com.example.modele.Perspective;

public class CommandeTranslation implements Commande {
    private Perspective perspective;
    private double ancienX;
    private double ancienY;
    private double nouveauX;
    private double nouveauY;

    public CommandeTranslation(Perspective perspective, double ancienX, double ancienY, double nouveauX, double nouveauY){
        this.perspective = perspective;
        this.ancienX = ancienX;
        this.ancienY = ancienY;
        this.nouveauX = nouveauX;
        this.nouveauY = nouveauY;
    }
    
    @Override 
    public void execute(){
        perspective.setTranslation(nouveauX, nouveauY);
    }

    @Override 
    public void defaire(){
        perspective.setTranslation(ancienY, ancienX);
    }

    @Override 
    public void refaire(){
        perspective.setTranslation(ancienY,nouveauX);
    }

    @Override 
    public Perspective getPerspective(){
        return perspective;
    }
}

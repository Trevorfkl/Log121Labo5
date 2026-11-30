package com.example.controleur;
import com.example.commande.GestionnaireCommande;
import com.example.commande.CommandeTranslation;
import com.example.modele.Perspective;
import javafx.scene.input.MouseEvent;

public class ControleurTranslation implements Controleur{
    private Perspective perspective;
    private double xDepart;
    private double yDepart;
    private double ancienX;
    private double ancienY;
    private boolean estEnGlissement;

    public ControleurTranslation(Perspective perspective){
        this.perspective = perspective;
        this.estEnGlissement = false;
    }

    @Override 
    public void mousePressed(MouseEvent e){
        ancienX = perspective.getTranslationX();
        ancienY = perspective.getTranslationY();
        xDepart = e.getX();
        yDepart = e.getY();
        estEnGlissement = true;
    }

    @Override 
    public void mouseDragged(MouseEvent e){
        if(estEnGlissement){
            double nouveauX = ancienX + (e.getX() - xDepart);
            double nouveauY = ancienY + (e.getY() - yDepart);
            perspective.setTranslation(nouveauX, nouveauY);
        }
    }

    @Override 
    public void mouseReleased(MouseEvent e){
        if(estEnGlissement){
            estEnGlissement = false;
            double nouveauX = ancienX + (e.getX() - xDepart);
            double nouveauY = ancienY + (e.getY() - yDepart);
            perspective.setTranslation(nouveauX, nouveauY);
        
        if(nouveauX != ancienX || nouveauY != ancienY){
            CommandeTranslation comTrans = new CommandeTranslation(perspective, ancienX, ancienY, nouveauX, nouveauY);
            
            GestionnaireCommande.getInstance().executeCommande(comTrans);
        }

        }
    }
}



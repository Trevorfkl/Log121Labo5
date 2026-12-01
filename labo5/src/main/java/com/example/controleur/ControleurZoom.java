package com.example.controleur;
import com.example.commande.CommandeTranslation;
import com.example.commande.CommandeZoom;
import com.example.commande.GestionnaireCommande;
import com.example.modele.Perspective;
import javafx.scene.input.MouseEvent;

public class ControleurZoom implements Controleur {
    private Perspective perspective;
    private double zoom;
    private double zoomAncien;
    private double yDepart;

    public ControleurZoom(Perspective perspective){
        this.perspective = perspective;
    }

    @Override 
    public void mousePressed(MouseEvent e){
        zoomAncien = perspective.getZoom();
        zoom = zoomAncien;
        yDepart = e.getY();
    }

    @Override 
    public void mouseDragged(MouseEvent e){
        double deltaY = yDepart - e.getY();
        zoom = Math.max(0.1,zoomAncien + deltaY * 0.01);
        perspective.setZoom(zoom);
    }

    @Override 
    public void mouseReleased(MouseEvent e){
        if(zoomAncien != zoom){
            CommandeZoom comZoom = new CommandeZoom(perspective, zoomAncien, zoom);
            
            GestionnaireCommande.getInstance().executeCommande(comZoom);
        }
    }
    
}

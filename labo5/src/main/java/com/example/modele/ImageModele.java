package com.example.modele;

import com.example.observer.Observable;
import javafx.scene.image.Image;


public class ImageModele extends Observable{ 
    private Image image;
    private String chemin;
    public Image getImage() {
        return image;
    }

    public String getChemin() {
        return chemin;
    }

    public void setImage(String chemin) {
        this.chemin = chemin;
        this.image = new Image(chemin);
        notifyObservers();
    }

}

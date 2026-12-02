package com.example.modele;

import com.example.observer.Observable;
import javafx.scene.image.Image;


public class ImageModele extends Observable{ 
    private Image image;

    public Image getImage() {
        return image;
    }

    public void setImage(String chemin) {
        this.image = new Image(chemin);
        notifyObservers();
    }

}

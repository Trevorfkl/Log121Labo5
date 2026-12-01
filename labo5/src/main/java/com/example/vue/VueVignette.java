package com.example.vue;

import javafx.scene.layout.BorderPane;
import javafx.scene.image.ImageView;
import com.example.modele.ImageModele;
import com.example.observer.Observable;
import com.example.observer.Observer;
import javafx.geometry.Pos;

public class VueVignette extends BorderPane implements Observer {
    private ImageModele imageModele;
    private ImageView imageView;

    public VueVignette(ImageModele imageModele) {
        this.imageModele = imageModele;
        this.imageModele.addObserver(this);
        this.imageView = new ImageView();
        this.imageView.setPreserveRatio(true);
        this.imageView.setSmooth(true);
        this.imageView.fitWidthProperty().bind(this.widthProperty());
        this.imageView.fitHeightProperty().bind(this.heightProperty());

        this.setCenter(imageView);
        BorderPane.setAlignment(imageView, Pos.CENTER);

        //this.getChildren().add(imageView);
    }

    @Override
    public void update(Observable o) {
        paint();
    }

    public void paint() {
        if (imageModele.getImage() != null) {
            imageView.setImage(imageModele.getImage());
        }
    }
}

package com.example.app;

import java.io.File;

import com.example.commande.CommandeTranslation;
import com.example.commande.CommandeZoom;
import com.example.commande.GestionnaireCommande;
import com.example.controleur.ControleurTranslation;
import com.example.controleur.ControleurZoom;
import javafx.fxml.FXML;
import javafx.scene.layout.BorderPane;
import javafx.scene.shape.Rectangle;
import javafx.stage.FileChooser;

import com.example.modele.ImageModele;
import com.example.modele.Perspective;
import com.example.vue.VuePerspective;
import com.example.vue.VueVignette;

import javafx.scene.layout.Region;
import javafx.scene.shape.Rectangle;


public class MainController {

    @FXML private BorderPane panneauVignette;
    @FXML private BorderPane panneauPerspective1;
    @FXML private BorderPane panneauPerspective2;

    private ImageModele imageModele;
    private Perspective perspective1;
    private Perspective perspective2;
    private Perspective perspectiveActive;
    private FileChooser ChoisirFichier;
    private VuePerspective vuePersp1;
    private VuePerspective vuePersp2;
    private VuePerspective vueActive;
    public double zoomSauvegarder;
    public double xSauvegarder;
    public double ySauvegarder;

    @FXML
    public void initialize() {
        imageModele = new ImageModele();
        perspective1 = new Perspective();
        perspective2 = new Perspective();
        ChoisirFichier = new FileChooser();

        VueVignette vueVignette = new VueVignette(imageModele);
        vuePersp1 = new VuePerspective(imageModele, perspective1);
        vuePersp2 = new VuePerspective(imageModele, perspective2);
        
        panneauVignette.setCenter(vueVignette);
        panneauPerspective1.setCenter(vuePersp1);
        panneauPerspective2.setCenter(vuePersp2);
        panneauPerspective1.setMinSize(0, 0);
        panneauPerspective2.setMinSize(0, 0);

        panneauVignette.setOnMouseClicked(e -> selectionnerPanneau(panneauVignette,null,null));
        panneauPerspective1.setOnMouseClicked(e -> selectionnerPanneau(panneauPerspective1,vuePersp1,perspective1));
        panneauPerspective2.setOnMouseClicked(e -> selectionnerPanneau(panneauPerspective2, vuePersp2,perspective2));

        appliquerClip(vuePersp1);
        appliquerClip(vuePersp2);

        perspectiveActive = perspective1; 
    }

    @FXML
    public void ouvrirImage(){
        ChoisirFichier.setTitle("Ouvrir une Image");
        ChoisirFichier.getExtensionFilters().addAll( new FileChooser.ExtensionFilter("Images", "*.png", "*.jpg", "*.jpeg", "*.gif", "*.bmp"));
        File fichier = ChoisirFichier.showOpenDialog(panneauVignette.getScene().getWindow());
        if(fichier != null){
            imageModele.setImage(fichier.toURI().toString());
        }
    } 

    @FXML
    public void defaireAction() {
        GestionnaireCommande.getInstance().commandeDefaire(perspectiveActive);
    }

    @FXML
    public void refaireAction(){
        GestionnaireCommande.getInstance().commandeRefaire(perspectiveActive);
    }

    @FXML
    public void sauvegarder() {
        zoomSauvegarder = perspectiveActive.getZoom();
        xSauvegarder = perspectiveActive.getTranslationX();
        ySauvegarder = perspectiveActive.getTranslationY();
    }

    public void charger() {
        GestionnaireCommande g = GestionnaireCommande.getInstance();
        g.executeCommande(new CommandeZoom(perspectiveActive, perspectiveActive.getZoom(), zoomSauvegarder));
        g.executeCommande(new CommandeTranslation(perspectiveActive,perspectiveActive.getTranslationX(), perspectiveActive.getTranslationY(), xSauvegarder, ySauvegarder));
    }

    

    private void selectionnerPanneau(BorderPane panneau, VuePerspective vuePerspective, Perspective perspective) {
        panneauVignette.setStyle("");
        panneauPerspective2.setStyle("");
        panneauPerspective1.setStyle("");
        panneau.setStyle("-fx-border-color: blue; -fx-border-width: 3;");
        
        vueActive = vuePerspective;
        perspectiveActive = perspective;
        
        }
    
    

    @FXML 
    public void modeTranslation(){
        vuePersp1.setControleur(new ControleurTranslation(perspective1));
        vuePersp2.setControleur(new ControleurTranslation(perspective2));
    }

    @FXML
    public void modeZoom(){
        vuePersp1.setControleur(new ControleurZoom(perspective1));
        vuePersp2.setControleur(new ControleurZoom(perspective2));
    }

    private void appliquerClip(Region panneau){
        Rectangle clip = new Rectangle();
        clip.widthProperty().bind(panneau.widthProperty());
        clip.heightProperty().bind(panneau.heightProperty());
        panneau.setClip(clip);
    }
    
    
}

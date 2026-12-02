package com.example.app;

import com.example.commande.CommandeTranslation;
import com.example.commande.CommandeZoom;
import com.example.commande.GestionnaireCommande;
import com.example.controleur.ControleurTranslation;
import com.example.controleur.ControleurZoom;
import javafx.fxml.FXML;
import javafx.scene.layout.BorderPane;
import javafx.stage.FileChooser;
import com.example.modele.ImageModele;
import com.example.modele.Perspective;
import com.example.vue.VuePerspective;
import com.example.vue.VueImage;
import com.example.modele.EtatApplication;
import java.io.*;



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
    private double zoomSauvegarder;
    private double xSauvegarder;
    private double ySauvegarder;

    @FXML
    public void initialize() {
        imageModele = new ImageModele();
        perspective1 = new Perspective();
        perspective2 = new Perspective();
        ChoisirFichier = new FileChooser();

        VueImage VueImage = new VueImage(imageModele);
        vuePersp1 = new VuePerspective(imageModele, perspective1);
        vuePersp2 = new VuePerspective(imageModele, perspective2);
        
        panneauVignette.setCenter(VueImage);
        panneauPerspective1.setCenter(vuePersp1);
        panneauPerspective2.setCenter(vuePersp2);
        panneauPerspective1.setMinSize(0, 0);
        panneauPerspective2.setMinSize(0, 0);

        panneauVignette.setOnMouseClicked(e -> selectionnerPanneau(panneauVignette,null,null));
        panneauPerspective1.setOnMouseClicked(e -> selectionnerPanneau(panneauPerspective1,vuePersp1,perspective1));
        panneauPerspective2.setOnMouseClicked(e -> selectionnerPanneau(panneauPerspective2, vuePersp2,perspective2));

        perspectiveActive = perspective1; 
    }

    @FXML
    public void ouvrirImage(){
        ChoisirFichier.setTitle("Ouvrir une Image");
        ChoisirFichier.getExtensionFilters().addAll( new FileChooser.ExtensionFilter("Images", "*.png", "*.jpg", "*.jpeg"));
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

    /*@FXML
    public void sauvegarder() {
        zoomSauvegarder = perspectiveActive.getZoom();
        xSauvegarder = perspectiveActive.getTranslationX();
        ySauvegarder = perspectiveActive.getTranslationY();
    }

    public void charger() {
        GestionnaireCommande g = GestionnaireCommande.getInstance();
        g.executeCommande(new CommandeZoom(perspectiveActive, perspectiveActive.getZoom(), zoomSauvegarder));
        g.executeCommande(new CommandeTranslation(perspectiveActive,perspectiveActive.getTranslationX(), perspectiveActive.getTranslationY(), xSauvegarder, ySauvegarder));
    }*/


    @FXML
public void sauvegarder() {
    ChoisirFichier.setTitle("Sauvegarder l'état");
    ChoisirFichier.getExtensionFilters().clear();
    ChoisirFichier.getExtensionFilters().add(
        new FileChooser.ExtensionFilter("Fichier de sauvegarde (*.ser)", "*.ser")
    );
    File fichier = ChoisirFichier.showSaveDialog(panneauVignette.getScene().getWindow());

    if (fichier != null) {
        EtatApplication etat = new EtatApplication(
            imageModele.getChemin(), perspective1, perspective2
        );
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fichier))) {
            oos.writeObject(etat);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

@FXML
public void charger() {
    ChoisirFichier.setTitle("Charger une sauvegarde");
    ChoisirFichier.getExtensionFilters().clear();
    ChoisirFichier.getExtensionFilters().add(
        new FileChooser.ExtensionFilter("Fichier de sauvegarde (*.ser)", "*.ser")
    );
    File fichier = ChoisirFichier.showOpenDialog(panneauVignette.getScene().getWindow());

    if (fichier != null) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fichier))) {
            EtatApplication etat = (EtatApplication) ois.readObject();

            if (etat.getCheminImage() != null) {
                imageModele.setImage(etat.getCheminImage());
            }

            perspective1.setZoom(etat.getPerspective1().getZoom());
            perspective1.setTranslation(
                etat.getPerspective1().getTranslationX(),
                etat.getPerspective1().getTranslationY()
            );

            perspective2.setZoom(etat.getPerspective2().getZoom());
            perspective2.setTranslation(
                etat.getPerspective2().getTranslationX(),
                etat.getPerspective2().getTranslationY()
            );
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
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

    
    
}

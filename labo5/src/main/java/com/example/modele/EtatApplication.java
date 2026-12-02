package com.example.modele;
import java.io.Serializable;
public class EtatApplication implements Serializable {
    private static final long serialVersionUID = 1L;
    private String cheminImage;
    private Perspective perspective1;
    private Perspective perspective2;

    public EtatApplication(String cheminImage, Perspective perspective1, Perspective perspective2) {
        this.cheminImage = cheminImage;
        this.perspective1 = perspective1;
        this.perspective2 = perspective2;
    }

    public String getCheminImage() {
        return cheminImage;
    }

    public Perspective getPerspective1() {
        return perspective1;
    }

    public Perspective getPerspective2() {
        return perspective2;
    }
}

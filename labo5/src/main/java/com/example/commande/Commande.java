package com.example.commande;

import com.example.modele.Perspective;

public interface Commande {
    void execute();
    void defaire();
    void refaire();
    Perspective getPerspective();
}

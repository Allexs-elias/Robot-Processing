package com.miempresa.proyectoprocessing;

import processing.core.PApplet;

public class Accesorio {

    private final float offsetX;
    private final float offsetY;
    private final float tamano;

    public Accesorio(float offsetX, float offsetY, float tamano) {
        this.offsetX = offsetX;
        this.offsetY = offsetY;
        this.tamano = tamano;
    }

    public void dibujar(PApplet app, float xBase, float yBase) {
        app.fill(255, 215, 0);
        app.ellipse(xBase + offsetX, yBase + offsetY, tamano, tamano);
    }
}
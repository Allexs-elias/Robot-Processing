package com.miempresa.proyectoprocessing;

import processing.core.PApplet;

public class ParteRobot {

    private float offsetX;
    private float offsetY;
    private float ancho;
    private float alto;

    public ParteRobot(float offsetX, float offsetY, float ancho, float alto) {
        this.offsetX = offsetX;
        this.offsetY = offsetY;
        this.ancho = ancho;
        this.alto = alto;
    }

    public void dibujar(PApplet app, float xBase, float yBase, int r, int g, int b) {
        app.fill(r, g, b);
        app.rect(xBase + offsetX, yBase + offsetY, ancho, alto, 10);
    }
}
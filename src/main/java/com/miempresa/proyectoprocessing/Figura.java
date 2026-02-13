package com.miempresa.proyectoprocessing;

import processing.core.PApplet;

public abstract class Figura {

    protected float x;
    protected float y;

    public Figura(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public abstract void dibujar(PApplet app);

    public void moverHorizontal(float velocidad) {
        x += velocidad;
    }

    public void moverVertical(float velocidad) {
        y += velocidad;
    }

    public void setPosicion(float x, float y) {
        this.x = x;
        this.y = y;
    }
}
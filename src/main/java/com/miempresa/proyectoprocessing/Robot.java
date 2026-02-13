package com.miempresa.proyectoprocessing;

import processing.core.PApplet;
import java.util.ArrayList;

public class Robot extends Figura {

    private int r, g, b;

    // Composicion
    private final ParteRobot cabeza;
    private final ParteRobot cuerpo;
    private final ParteRobot piernaIzq;
    private final ParteRobot piernaDer;
    private final ParteRobot brazoIzq;
    private final ParteRobot brazoDer;

    // Agregacion
    private final ArrayList<Accesorio> accesorios;

    // Limites reales del robot
    private final float anchoTotal = 180;
    private final float altoTotal = 260;

    public Robot(float x, float y, int r, int g, int b) {
        super(x, y);

        this.r = r;
        this.g = g;
        this.b = b;

        // Partes 
        cabeza = new ParteRobot(-40, -130, 80, 80);
        cuerpo = new ParteRobot(-50, -40, 100, 120);
        piernaIzq = new ParteRobot(-30, 80, 25, 70);
        piernaDer = new ParteRobot(5, 80, 25, 70);
        brazoIzq = new ParteRobot(-100, -20, 50, 20);
        brazoDer = new ParteRobot(50, -20, 50, 20);

        // Accesorios 
        accesorios = new ArrayList<>();
        accesorios.add(new Accesorio(0, -170, 15));   // luz antena
        accesorios.add(new Accesorio(-20, 10, 10));   // boton izquierdo
        accesorios.add(new Accesorio(20, 10, 10));    // boton derecho
    }

    @Override
    public void dibujar(PApplet app) {

        // Antena
        app.stroke(0);
        app.strokeWeight(3);
        app.line(x, y - 160, x, y - 130);
        app.fill(255, 0, 0);
        app.ellipse(x, y - 170, 15, 15);

        app.noStroke();

        // Cabeza
        cabeza.dibujar(app, x, y, r, g, b);

        // Ojos
        app.fill(0);
        app.ellipse(x - 20, y - 95, 18, 18);
        app.ellipse(x + 20, y - 95, 18, 18);

        app.fill(0, 255, 255);
        app.ellipse(x - 20, y - 95, 8, 8);
        app.ellipse(x + 20, y - 95, 8, 8);

        // Boca
        app.fill(50);
        app.rect(x - 20, y - 60, 40, 10, 5);

        // Brazos
        brazoIzq.dibujar(app, x, y, r - 40, g - 40, b - 40);
        brazoDer.dibujar(app, x, y, r - 40, g - 40, b - 40);

        // Manos
        app.fill(80);
        app.ellipse(x - 100, y - 10, 20, 20);
        app.ellipse(x + 100, y - 10, 20, 20);

        // Cuerpo
        cuerpo.dibujar(app, x, y, r - 20, g - 20, b - 20);

        // Panel central
        app.fill(0, 150, 255);
        app.rect(x - 15, y - 5, 30, 40, 8);

        // Piernas
        piernaIzq.dibujar(app, x, y, r - 60, g - 60, b - 60);
        piernaDer.dibujar(app, x, y, r - 60, g - 60, b - 60);

        // Pies
        app.fill(60);
        app.rect(x - 35, y + 145, 35, 15, 5);
        app.rect(x + 5, y + 145, 35, 15, 5);

        // Dibujar accesorios 
        for (Accesorio a : accesorios) {
            a.dibujar(app, x, y);
        }
    }

    // Movimiento con limites
    @Override
    public void moverHorizontal(float velocidad) {
        x += velocidad;

        if (x - anchoTotal / 2 < 0) {
            x = anchoTotal / 2;
        }
        if (x + anchoTotal / 2 > 800) {
            x = 800 - anchoTotal / 2;
        }
    }

    @Override
    public void moverVertical(float velocidad) {
        y += velocidad;

        if (y - altoTotal / 2 < 0) {
            y = altoTotal / 2;
        }
        if (y + altoTotal / 2 > 600) {
            y = 600 - altoTotal / 2;
        }
    }

    public void setColor(int r, int g, int b) {
        this.r = r;
        this.g = g;
        this.b = b;
    }
}
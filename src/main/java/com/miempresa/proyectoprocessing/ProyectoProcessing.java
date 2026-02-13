package com.miempresa.proyectoprocessing;

import processing.core.PApplet;

/*
Nombre del alumno: Omar Alejandro Elias Banderas
Fecha: 11/02/2026
Grupo: 08IDPRMA
*/

public class ProyectoProcessing extends PApplet {

    Robot miRobot;

    public static void main(String[] args) {
        PApplet.main("com.miempresa.proyectoprocessing.ProyectoProcessing");
    }

    @Override
    public void settings() {
        size(800, 600);
    }

    @Override
    public void setup() {
        miRobot = new Robot(400, 300, 150, 150, 200);
    }

    @Override
    public void draw() {
        background(180);
        miRobot.dibujar(this);
    }

    @Override
    public void keyPressed() {

        // Movimiento
        if (keyCode == LEFT) {
            miRobot.moverHorizontal(-10);
        }

        if (keyCode == RIGHT) {
            miRobot.moverHorizontal(10);
        }

        if (keyCode == UP) {
            miRobot.moverVertical(-10);
        }

        if (keyCode == DOWN) {
            miRobot.moverVertical(10);
        }

        // Cambio de color con tecla C
        if (key == 'c' || key == 'C') {
            miRobot.setColor(
                (int) random(255),
                (int) random(255),
                (int) random(255)
            );
        }
    }
}
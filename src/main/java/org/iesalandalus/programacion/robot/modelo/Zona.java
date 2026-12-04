package org.iesalandalus.programacion.robot.modelo;

import java.util.Objects;

public record Zona(int ancho, int alto) {

    private static final int ANCHO_MINIMO = 10;
    private static final int ANCHO_MAXIMO = 100;
    private static final int ALTO_MINIMO = 10;
    private static final int ALTO_MAXIMO = 100;

    // =========== CONSTRCUTORES ==============

    public Zona {
        validarAncho(ancho);
        validarAlto(alto);

    } //CONSTRUCTOR CANONICO

    public Zona() {
        this(ANCHO_MINIMO, ALTO_MINIMO);
        //this(1, 1)


    } //CONSTRUCTOR POR DEFECTO


    // =========== METODOS DE VALIDACION ====================

    private void validarAlto( int alto) {
        Objects.requireNonNull(alto,  "ERROR: NO PUEDES TENER UNA ZONA CON ALTURA NULA!");

        if (alto < ALTO_MINIMO || alto > ALTO_MAXIMO) {
            throw new IllegalArgumentException("Alto no válido.");

        }
    }

    private void validarAncho( int ancho) {

        Objects.requireNonNull(ancho,  "ERROR: NO PUEDES TENER UNA ZONA CON ANCHURA NULA!");

        if (ancho < ANCHO_MINIMO || ancho > ANCHO_MAXIMO) {
            throw new IllegalArgumentException("Ancho no válido.");
        }
    }


    // =========== METODOS VARIADOS ====================


    public Coordenada getCentro() {
//        Coordenada centro = new Coordenada(this.ancho / 2, this.alto/ 2);

        return new Coordenada(this.ancho / 2, this.alto/ 2);
    }

    public boolean pertenece(Coordenada coordenada) {

        Objects.requireNonNull(coordenada, "La coordenada no puede ser nula.");

        boolean siPertenece;

        if (perteneceX(coordenada.x()) && perteneceY(coordenada.y())) {
            siPertenece = true;
        } else {
            siPertenece = false;
        }


        return siPertenece;

    }


    private boolean perteneceX(int x) {
        boolean siPerteneceX;

        if (x >= 0 && x < ancho) {
            siPerteneceX = true;
            } else {
            siPerteneceX = false;
        }

        return siPerteneceX;
    }


    private boolean perteneceY(int y) {
        boolean siPerteneceY;

        if (y >= 0 && y < alto) {
            siPerteneceY = true;
        } else {
            siPerteneceY = false;
        }

        return siPerteneceY;
    }

}

package org.iesalandalus.programacion.robot.modelo;

import java.util.Objects;

public record Zona(int ancho, int alto) {

    private static final int ANCHO_MINIMO = 10;
    private static final int ANCHO_MAXIMO = 100;
    private static final int ALTO_MINIMO = 10;
    private static final int ALTO_MAXIMO = 100;

    // =========== CONSTRCUTORES ==============

    public Zona {

        validarAlto(alto);
        validarAncho(ancho);
    } //CONSTRUCTOR CANONICO

    public Zona() {
        this(ALTO_MINIMO, ANCHO_MINIMO);

    } //CONSTRUCTOR POR DEFECTO


    // =========== METODOS DE VALIDACION ====================

    private void validarAlto( int alto) {
        Objects.requireNonNull(alto,  "ERROR: NO PUEDES TENER UNA ZONA CON ALTURA NULA!");

        if (alto < ALTO_MINIMO || alto > ALTO_MAXIMO) {
            throw new IllegalArgumentException("ERROR: LA ALTURA DE LA ZONA ASIGNADA NO ESTA DENTRO DE LOS PARAMETROS PERMITIDOS!");
        }
    }

    private void validarAncho( int ancho) {

        Objects.requireNonNull(ancho,  "ERROR: NO PUEDES TENER UNA ZONA CON ANCHURA NULA!");

        if (ancho < ANCHO_MINIMO || ancho > ANCHO_MAXIMO) {
            throw new IllegalArgumentException("ERROR: LA ANCHURA DE LA ZONA ASIGNADA NO ESTA DENTRO DE LOS PARAMETROS PERMITIDOS!");
        }
    }


    // =========== METODOS VARIADOS ====================


//     <-- TE QUEDATSES AQUI

}

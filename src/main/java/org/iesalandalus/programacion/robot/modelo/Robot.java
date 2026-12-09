package org.iesalandalus.programacion.robot.modelo;

import java.util.Objects;

public class Robot {

    private Orientacion orientacion;
    private Coordenada coordenada;
    private Zona zona;



    //    ============== CONSTRUCTORES ==============

    public Robot() {
            setOrientacion(Orientacion.NORTE);
            setCoordenada(zona.getCentro());
            setZona(zona);
    }

    public Robot(Zona zona) {
        this();
        setZona(zona);
    }

    public Robot(Zona zona, Orientacion orientacion) {
        this(zona);
        setOrientacion(orientacion);
    }

    public Robot(Zona zona, Orientacion orientacion, Coordenada coordenada) {
        this(zona, orientacion);
        setCoordenada(coordenada);
    }

    public Robot(Robot robot) {
        zona = robot.zona;
        orientacion = robot.orientacion;
        coordenada = robot.coordenada;
    }

//    ============== METODOS SET/GET ===========

    public Orientacion getOrientacion() {
        return orientacion;
    }

    private void setOrientacion(Orientacion orientacion) {
        Objects.requireNonNull(orientacion, "ERROR: NO PUEDES TENER UNA ORIENTACION NULA!");
        this.orientacion = orientacion;

    }

    public Coordenada getCoordenada() {
        return coordenada;
    }

    private void setCoordenada(Coordenada coordenada) {
        Objects.requireNonNull(coordenada, "ERROR: NO PUEDES TENER UNA COORDENADA NULA!");
        this.coordenada = coordenada;
    }

    public Zona getZona() {
        return zona;
    }

    private void setZona(Zona zona) {
       Objects.requireNonNull(zona, "ERROR: NO PUEDES TENER UNA ZONA NULA!");
        this.zona = zona;
    }


//    ============== METODOS VARIOS ============

    public void avanzar() {

        int avanzarX = getCoordenada().x();
        int avanzarY = getCoordenada().y();

        if (orientacion == Orientacion.NORTE) {
            setCoordenada(new Coordenada(avanzarX, avanzarY++));
        } else if (orientacion == Orientacion.NORESTE) {
            setCoordenada(new Coordenada(avanzarX++, avanzarY++));
        } else if (orientacion == Orientacion.ESTE) {
            setCoordenada(new Coordenada(avanzarX++, avanzarY));
        } else if (orientacion == Orientacion.SURESTE) {
            setCoordenada(new Coordenada(avanzarX++, avanzarY--));
        } else if (orientacion == Orientacion.SUR) {
            setCoordenada(new Coordenada(avanzarX, avanzarY--));
        } else if (orientacion == Orientacion.SUROESTE) {
            setCoordenada(new Coordenada(avanzarX--, avanzarY--));
        } else if (orientacion == Orientacion.OESTE){
            setCoordenada(new Coordenada(avanzarX--, avanzarY));
        } else {
            setCoordenada(new Coordenada(avanzarX--, avanzarY++));
        }

        if (!zona.pertenece(getCoordenada())) {
            throw new IllegalArgumentException("EL ROBOT SE CHOCÓ CON LOS LIMITES DE LA ZONA!");
        }
    }


    public void girarALaDerecha() {
        Objects.requireNonNull(orientacion, "ERROR: NO PUEDES TENER UNA ORIENTACION NULA!");

        switch (orientacion) {
            case NORTE -> orientacion = Orientacion.NORESTE;
            case NORESTE -> orientacion = Orientacion.ESTE;
            case ESTE -> orientacion = Orientacion.SURESTE;
            case SURESTE -> orientacion = Orientacion.SUR;
            case SUR -> orientacion = Orientacion.SUROESTE;
            case SUROESTE -> orientacion = Orientacion.OESTE;
            case OESTE -> orientacion = Orientacion.NOROESTE;
            default -> orientacion = Orientacion.NORTE;
        }
    }

    public void girarALaIzquierda() {
        Objects.requireNonNull(orientacion, "ERROR: NO PUEDES TENER UNA ORIENTACION NULA!");

        switch (orientacion) {
            case NORTE -> orientacion = Orientacion.NOROESTE;
            case NOROESTE -> orientacion = Orientacion.OESTE;
            case OESTE -> orientacion = Orientacion.SUROESTE;
            case SUROESTE -> orientacion = Orientacion.SUR;
            case SUR -> orientacion = Orientacion.SURESTE;
            case SURESTE -> orientacion = Orientacion.ESTE;
            case ESTE -> orientacion = Orientacion.NORESTE;
            default -> orientacion = Orientacion.NORTE;
        }
    }

    // ========================= METODOS DE SALIDA ==========================


    @Override
    public String toString() {
        return "Direccion actual a la que el robot se dirige: " +  orientacion + ", Coordenadas actuales del robot: (X: " + coordenada.x() + ", Y: " + coordenada.y() + "), Parametos actuales de la zona en la que se encuentra: " + zona;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Robot robot = (Robot) o;
        return orientacion == robot.orientacion && Objects.equals(coordenada, robot.coordenada) && Objects.equals(zona, robot.zona);
    }

    @Override
    public int hashCode() {
        return Objects.hash(orientacion, coordenada, zona);
    }
}

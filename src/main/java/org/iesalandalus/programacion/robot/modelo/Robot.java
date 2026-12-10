package org.iesalandalus.programacion.robot.modelo;

import java.util.Objects;

public class Robot {

    private Orientacion orientacion = Orientacion.NORTE;
    private Coordenada coordenada;
    private Zona zona;// = new Zona();



    //    ============== CONSTRUCTORES ==============




    public Robot() {
            setOrientacion(Orientacion.NORTE);
            setZona(new Zona());
            setCoordenada(this.zona.getCentro());
    }

    public Robot(Zona zona) {
        this();
        setZona(zona);
        setCoordenada(zona.getCentro()); // <--En este constructor volvemos a setear las coordenadas ya que, como se cambio la zona, si lo dejamos como estaba
                                        // seguiria marcando el centro de la zona como el centro de la zona por defecto, cosa que ya no es el caso asi que lo
                                        // re-asignamos como se ve aqui en el constructor ahora mismo!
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
        Objects.requireNonNull(robot, "El robot no puede ser nulo.");

        zona = robot.zona;
        orientacion = robot.orientacion;
        coordenada = robot.coordenada;
    }

//    ============== METODOS SET/GET ===========

    public Orientacion getOrientacion() {
        return orientacion;
    }

    private void setOrientacion(Orientacion orientacion) {
        Objects.requireNonNull(orientacion, "La orientación no puede ser nula.");
        this.orientacion = orientacion;

    }

    public Coordenada getCoordenada() {
        return coordenada;
    }

    private void setCoordenada(Coordenada coordenada) {
        Objects.requireNonNull(coordenada, "La coordenada no puede ser nula.");

        if (!zona.pertenece(coordenada)) {
            throw new IllegalArgumentException("La coordenada no pertenece a la zona.");
        }

        this.coordenada = coordenada;
    }

    public Zona getZona() {
        return zona;
    }

    private void setZona(Zona zona) {
       Objects.requireNonNull(zona, "La zona no puede ser nula.");
        this.zona = zona;
    }


//    ============== METODOS VARIOS ============



    public void avanzar() throws RobotExcepcion {

        int avanzarX = getCoordenada().x();
        int avanzarY = getCoordenada().y();

        if (orientacion == Orientacion.NORTE && zona.pertenece(coordenada)) {

            avanzarY++;
            coordenada = new Coordenada(avanzarX, avanzarY);

            //setCoordenada(new Coordenada(avanzarX, avanzarY++));
        } else if (orientacion == Orientacion.NORESTE && zona.pertenece(coordenada)) {

            avanzarX++;
            avanzarY++;
            coordenada = new Coordenada(avanzarX, avanzarY);

            //setCoordenada(new Coordenada(avanzarX++, avanzarY++));
        } else if (orientacion == Orientacion.ESTE && zona.pertenece(coordenada)) {

            avanzarX++;
            coordenada = new Coordenada(avanzarX, avanzarY);

            //setCoordenada(new Coordenada(avanzarX++, avanzarY));
        } else if (orientacion == Orientacion.SURESTE && zona.pertenece(coordenada)) {

            avanzarX++;
            avanzarY--;
            coordenada = new Coordenada(avanzarX, avanzarY);

            //setCoordenada(new Coordenada(avanzarX++, avanzarY--));
        } else if (orientacion == Orientacion.SUR && zona.pertenece(coordenada)) {

            avanzarY--;
            coordenada = new Coordenada(avanzarX, avanzarY);

            //setCoordenada(new Coordenada(avanzarX, avanzarY--));
        } else if (orientacion == Orientacion.SUROESTE && zona.pertenece(coordenada)) {

            avanzarX--;
            avanzarY--;
            coordenada = new Coordenada(avanzarX, avanzarY);

            //setCoordenada(new Coordenada(avanzarX--, avanzarY--));
        } else if (orientacion == Orientacion.OESTE && zona.pertenece(coordenada)){

            avanzarX--;
            coordenada = new Coordenada(avanzarX, avanzarY);

            //setCoordenada(new Coordenada(avanzarX--, avanzarY));
        } else {

            avanzarX--;
            avanzarY++;
            coordenada = new Coordenada(avanzarX, avanzarY);

            //setCoordenada(new Coordenada(avanzarX--, avanzarY++));
        }

        if (!zona.pertenece(getCoordenada())) {
            throw new RobotExcepcion("No se puede avanzar, ya que se sale de la zona.");
        }
    }


    public void girarALaDerecha() {
        Objects.requireNonNull(orientacion, "La orientación no puede ser nula.");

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
        Objects.requireNonNull(orientacion, "La orientación no puede ser nula.");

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

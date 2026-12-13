package org.iesalandalus.programacion.robot;

import org.iesalandalus.programacion.robot.modelo.*;
import org.iesalandalus.programacion.robot.vista.Consola;

public class Main {

    private static ControladorRobot controladorRobot;
    private static Consola consola;



    public static void main(String[] args) {

        int opcion;


        do {
            consola.mostrarMenuPrincipal();
            opcion = consola.elegirOpcion();

            if (opcion != 0) {
                ejecutarOpcion(opcion);
                consola.mostrarRobot(controladorRobot);
            }
        } while (opcion != 0);

        consola.despedirse();
    }

    private static void ejecutarOpcion(int opcion) {
        switch (opcion) {
            case 1 -> controlarRobotDefecto();
            case 2 -> controlarRobotZona();
            case 3 -> controlarRobotZonaOrientacion();
            case 4 -> controlarRobotZonaOrientacionCoordenada();
            case 5 -> ejecutarComando();

            default -> { /*Este literalmente no hace nada*/ }
        }
    }

    private static void controlarRobotDefecto() {
        controladorRobot = new ControladorRobot(new Robot());
    }

    private static void controlarRobotZona() {
        controladorRobot = new ControladorRobot(new Robot(consola.elegirZona()));
    }

    private static void controlarRobotZonaOrientacion() {
        Zona zona = consola.elegirZona();
        consola.mostrarMenuOrientacion();
        Orientacion orientacion = consola.elegirOrientacion();

        controladorRobot = new ControladorRobot(new Robot(zona, orientacion));
    }

    private static void controlarRobotZonaOrientacionCoordenada() {
        Zona zona = consola.elegirZona();
        consola.mostrarMenuOrientacion();
        Orientacion orientacion = consola.elegirOrientacion();
        Coordenada coordenada = consola.elegirCoordenada();

        try {
            controladorRobot = new ControladorRobot(new Robot(zona, orientacion, coordenada));
        } catch (IllegalArgumentException iae) {
            System.out.println("ERROR: " + iae.getMessage());
        }
    }


    private static void ejecutarComando() {
        if (controladorRobot != null) {
            try {
                controladorRobot.ejecutar(consola.elegirComando());
            } catch (RobotExcepcion re) {
                System.out.println("ERROR: " + re.getMessage());
            }
        }
    }
}

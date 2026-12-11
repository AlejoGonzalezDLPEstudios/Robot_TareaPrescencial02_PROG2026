package org.iesalandalus.programacion.robot.modelo;

public class RobotExcepcion extends Exception { //Al no tener "Runtime" antes de excepcion, esto lo hace una excepcion COMPROBADA
    public RobotExcepcion(String message) {
        super(message);
    }
}

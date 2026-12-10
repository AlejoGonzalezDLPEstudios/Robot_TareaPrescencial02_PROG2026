package org.iesalandalus.programacion.robot.modelo;

import java.util.Objects;

public class ControladorRobot {

    private Robot robot;

    public ControladorRobot(Robot robot) {
        Objects.requireNonNull(robot, "El robot no puede ser nulo.");

        this.robot = new Robot(robot);
    }

    public Robot getRobot() {
        return new Robot(robot); //De esta forma, junto a lo puesto en el controlador (this.robot = new Robot(robot);) es como logramos evitar la Alliasis
    }

    public void ejecutar(char comando) throws RobotExcepcion {

        switch (Character.toUpperCase(comando)) {
            case 'A' -> robot.avanzar();
            case 'D' -> robot.girarALaDerecha();
            case 'I' -> robot.girarALaIzquierda();

            default -> throw new RobotExcepcion("Comando desconocido.");
        }
    }
}

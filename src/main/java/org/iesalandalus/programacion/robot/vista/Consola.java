package org.iesalandalus.programacion.robot.vista;

import org.iesalandalus.programacion.robot.modelo.ControladorRobot;
import org.iesalandalus.programacion.robot.modelo.Coordenada;
import org.iesalandalus.programacion.robot.modelo.Orientacion;
import org.iesalandalus.programacion.robot.modelo.Zona;
import org.iesalandalus.programacion.utilidades.Entrada;

public class Consola {

    private Consola() {}


    //==================== METODOS ===================

    public void mostrarMenuPrincipal() {

        System.out.println(" ======================= ROBOTS AL-ANDALUS -- MENU PRINCIPAL =======================");
        System.out.println();
        System.out.println("-- OPCIONES A CONTROLAR --");
        System.out.println();
        System.out.println();
        System.out.println("1) ROBOT POR DEFECTO");
        System.out.println("2) ROBOT JUNTO A SU ZONA");
        System.out.println("3) ROBOT JUNTO A SU ZONA Y SU ORIENTACIÓN");
        System.out.println("4) ROBOT JUNTO A SU ZONA, SU ORIENTACIÓN Y SUS COORDENADAS INICIALES");
        System.out.println();
        System.out.println("0) EJECUTAR COMANDO");
        System.out.println("9) SALIR...");
    }



    public int elegirOpcion() {

        int opcionElegida = 9182391;

        boolean esValido = false;
        mostrarMenuPrincipal();

        do {

            System.out.println();
            System.out.println("Por favor, a continuación eliga una opción válida:");
            System.out.print("-> ");
            opcionElegida = Entrada.entero();

            switch (opcionElegida) {
                case 1 -> esValido = true;
                case 2 -> esValido = true;
                case 3 -> esValido = true;
                case 4 -> esValido = true;
                case 0 -> esValido = true;
                case 9 -> esValido = true;

                default -> System.out.println("ERROR: LA OPCIÓN SOLICITADA NO ESTA EN LA LISTA, POR FAVOR ESCRIBA UN VALOR VALIDO");
            }

        } while (!esValido);

        return opcionElegida;
    }


    public Zona elegirZona(){

       int altoLocal;
       int anchoLocal;

       Zona zonaLocal = null;

        System.out.println();
        System.out.println("Usted ahora debera seleccionar el alto y el ancho de la zona que desee crear");

        do {
            System.out.println("Por favor, empiece asignando el ALTO: ");
            altoLocal = Entrada.entero();

            System.out.println();
            System.out.println("Gracias! ahora por favor asigne el ANCHO: ");
            anchoLocal = Entrada.entero();

            System.out.println();
            System.out.println("Ahora pasaremos a evaluar si sus valores entran dentro de los valores aceptados...");
            System.out.println();
            System.out.println();

            try {

                zonaLocal = new Zona(anchoLocal, altoLocal);

            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("No se ha podido crear la zona indicada, reintentelo nuevamente");
            }


        } while (zonaLocal == null);

        return zonaLocal;
    }

    public void mostrarMenuOrientacion() {

        System.out.println();
        System.out.println("--- OPCIONES A ELEGIR PARA LA ORIENTACION DEL ROBOT ---");
        System.out.println();
        System.out.println("1) NORTE");
        System.out.println("2) NORESTE");
        System.out.println("3) ESTE");
        System.out.println("4) SURESTE");
        System.out.println("5) SUR");
        System.out.println("6) SUROESTE");
        System.out.println("7) OESTE");
        System.out.println("8) NOROESTE");
        System.out.println();
    }

    public Orientacion elegirOrientacion() {
        int orientacion;

        do {
            System.out.println("Por favor, elija alguna de las opciones diponibles (1-8)");
            System.out.print("-> ");
            orientacion = Entrada.entero();

            if (orientacion <= 0 || orientacion >= 9) {
                throw new IllegalArgumentException("ERROR: LA OPCIÓN ELEGIDA NO ES VALIDA, REINTÉNTELO NUEVAMENTE");

            }

        } while (orientacion <= 0 || orientacion >= 9);

        return switch (orientacion) {
            case 1 -> Orientacion.NORTE;
            case 2 -> Orientacion.NORESTE;
            case 3 -> Orientacion.ESTE;
            case 4 -> Orientacion.SURESTE;
            case 5 -> Orientacion.SUR;
            case 6 -> Orientacion.SUROESTE;
            case 7 -> Orientacion.OESTE;
            case 8 -> Orientacion.NOROESTE;
            default -> null;
        };

    }

    public Coordenada elegirCoordenada() {
        System.out.println();
        System.out.println("A continuación, deberá pasar a elegir las coordenadas que desee (tenga en cuenta que deben de estar dentro de los limites permitidos");
        System.out.println();
        System.out.println("Empezemos eligiendo la coordenada X...");
        System.out.print("-> ");
        int xLocal = Entrada.entero();
        System.out.println();
        System.out.println("Gracias! ahora pasemos con la coordenada Y...");
        int yLocal = Entrada.entero();

        Coordenada coordenadaLocal = new Coordenada(xLocal, yLocal);

        System.out.println();
        System.out.println("Usted a elegido como coordenadas los siguientes valores:");
        System.out.println("[X, Y] --> " + xLocal + " , " + yLocal );


        return coordenadaLocal;
    }

    public char elegirComando() {
        System.out.println();
        System.out.println("Escriba a continuacion el comando a ejecutar:");
        System.out.print("-> ");

        return Entrada.caracter();
    }

    public void mostrarRobot(ControladorRobot controladorRobot) {
        System.out.println();
        System.out.println("A continación, se mostrará el robot seleccionado:");
        System.out.println();

        if (controladorRobot == null) {
            System.out.println("Aun no se ha creado ningun robot valido...");
        } else {
            System.out.println(controladorRobot.getRobot());
            System.out.println();
        }

    }

    public void despedirse() {
        System.out.println();
        System.out.println("¡¡Nos vemos pronto Usuario!!");
    }


}

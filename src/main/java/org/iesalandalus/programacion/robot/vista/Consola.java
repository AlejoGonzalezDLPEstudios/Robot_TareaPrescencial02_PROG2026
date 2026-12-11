package org.iesalandalus.programacion.robot.vista;

import org.iesalandalus.programacion.robot.modelo.ControladorRobot;
import org.iesalandalus.programacion.robot.modelo.Coordenada;
import org.iesalandalus.programacion.robot.modelo.Orientacion;
import org.iesalandalus.programacion.robot.modelo.Zona;
import org.iesalandalus.programacion.utilidades.Entrada;

public class Consola {

    private Consola() {

    }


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

    }

    public Coordenada elegirCoordenada() {

    }

    public char elegirComando() {

    }

    public void mostrarRobot(ControladorRobot controladorRobot) {

    }

    public void despedirse() {

    }


}

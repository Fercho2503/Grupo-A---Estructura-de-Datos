/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.gestioneventosdeportivos;

import javax.swing.JOptionPane;

/**
 *
 * @author fcfca
 */
public class GestionEventosDeportivos {

    public static void main(String[] args) {
        // System.out.println("Hello World!");

        JOptionPane.showMessageDialog(null,
                "SISTEMA DE GESTIÓN DE EVENTOS",
                "SISTEMA DE EVENTOS",
                JOptionPane.INFORMATION_MESSAGE);

        while (true) {
            String[] opciones = {"Administrador", "Espectador", "Salir"};
            int rol = JOptionPane.showOptionDialog(
                    null,
                    "Seleccione su rol",
                    "INICIO DE SESIÓN",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
            );

            if (rol == 2 || rol == JOptionPane.CLOSED_OPTION) {
                System.exit(0);
            }
            String usuario = JOptionPane.showInputDialog(null, "Usuario:");
            String contraseña = JOptionPane.showInputDialog(null, "Contraseña:");

            if (usuario == null || contraseña == null) {
                continue;
            }
            if (rol == 0) {
                menuPrincipalAdministrador();
            } else if (rol == 1) {
                menuPrincipalEspectador();
            }
        }
    }

    static void menuPrincipalAdministrador() {
        while (true) {
            String opcion;
            opcion = JOptionPane.showInputDialog(null, """
                                                       - Menú Principal -
                                                       1. Eventos
                                                       2. Programar eventos
                                                       3. Resultados
                                                       4. Clasificacion
                                                       5. Consultas
                                                       6. Volver
                                                       7. Salir del sistema""");

            if (opcion == null) {
                break;
            }

            switch (opcion) {
                case "1" ->
                    menuEventosAdministrador();
                case "2" ->
                    menuProgramacionEventos();
                case "3" ->
                    menuResultados();
                case "4" ->
                    menuClasificacion();
                case "5" ->
                    menuConsultas();
                case "6" -> {
                    return;
                }
                case "7" ->
                    System.exit(0);
                default ->
                    JOptionPane.showMessageDialog(null,
                            "Opción invalida");
            }
        }
    }

    static void menuEventosAdministrador() {
        while (true) {
            String opcion;
            opcion = JOptionPane.showInputDialog(null, """
                                                       EVENTOS
                                                       1. Registrar evento
                                                       2. Consultar y ver listado completo
                                                       3. Modificar evento
                                                       4. Eliminar evento
                                                       5. Volver al menu principal""");

            if (opcion == null || opcion.equals("5")) {
                break;
            }

            switch (opcion) {
                case "1", "2", "3", "4" ->
                    JOptionPane.showMessageDialog(null,
                            "...");
                default ->
                    JOptionPane.showMessageDialog(null,
                            "Opción invalida");
            }
        }
    }

    static void menuProgramacionEventos() {
        while (true) {
            String opcion;
            opcion = JOptionPane.showInputDialog(null, """
                                                       PROGRAMACION DE EVENTOS
                                                       1. Agendar evento
                                                       2. Mostrar calendario
                                                       3. Marcar evento como terminado
                                                       4. Volver al menu principal""");

            if (opcion == null || opcion.equals("4")) {
                break;
            }

            switch (opcion) {
                case "1", "2", "3" ->
                    JOptionPane.showMessageDialog(null,
                            "...");
                default ->
                    JOptionPane.showMessageDialog(null,
                            "Opción invalida");
            }
        }
    }

    static void menuResultados() {
        while (true) {
            String opcion;
            opcion = JOptionPane.showInputDialog(null, """
                                                       RESULTADOS
                                                       1. Registrar resultado de evento
                                                       2. Ver resultados recientes
                                                       3. Volver al menu principal""");

            if (opcion == null || opcion.equals("3")) {
                break;
            }

            switch (opcion) {
                case "1", "2" ->
                    JOptionPane.showMessageDialog(null,
                            "...");
                default ->
                    JOptionPane.showMessageDialog(null,
                            "Opción invalida");
            }
        }
    }

    static void menuClasificacion() {
        while (true) {
            String opcion;
            opcion = JOptionPane.showInputDialog(null, """
                                                       CLASIFICACION
                                                       1. Ver clasificacion
                                                       2. Modificar clasificacion
                                                       3. Volver al menu principal""");

            if (opcion == null || opcion.equals("3")) {
                break;
            }

            switch (opcion) {
                case "1", "2" ->
                    JOptionPane.showMessageDialog(null,
                            "...");
                default ->
                    JOptionPane.showMessageDialog(null,
                            "Opción invalida");
            }
        }
    }

    static void menuConsultas() {
        while (true) {
            String opcion;
            opcion = JOptionPane.showInputDialog(null, """
                                                       CONSULTAS
                                                       1. Ver detalle de eventos
                                                       2. Buscar eventos por equipo o por fecha
                                                       3. Volver al menu principal""");

            if (opcion == null || opcion.equals("3")) {
                break;
            }

            switch (opcion) {
                case "1", "2" ->
                    JOptionPane.showMessageDialog(null,
                            "...");
                default ->
                    JOptionPane.showMessageDialog(null,
                            "Invalida");
            }
        }
    }

    static void menuPrincipalEspectador() {
        while (true) {
            String opcion;
            opcion = JOptionPane.showInputDialog(null, """
                                                       MENU PRINCIPAL - ESPECTADOR
                                                       1. Consultar Eventos
                                                       2. Calendario de Eventos
                                                       3. Resultados
                                                       4. Tabla de Clasificacion
                                                       5. Consultas
                                                       6. Salir del sistema""");

            if (opcion == null) {
                break;
            }

            switch (opcion) {
                case "1", "2", "3", "4", "5" ->
                    JOptionPane.showMessageDialog(null,
                            "....");
                case "6" ->
                    System.exit(0);
                default ->
                    JOptionPane.showMessageDialog(null,
                            "Opción invalida");
            }
        }
    }

}

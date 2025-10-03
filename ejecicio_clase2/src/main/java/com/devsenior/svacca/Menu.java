package com.devsenior.svacca;

import java.util.InputMismatchException;
import java.util.Scanner;

import com.devsenior.svacca.exceptions.AsientoInvalidoException;
import com.devsenior.svacca.exceptions.AsientoLibreException;
import com.devsenior.svacca.exceptions.AsientoOcupadoException;
import com.devsenior.svacca.model.EstadoAsiento;
import com.devsenior.svacca.service.TeatroService;

public class Menu {
    private TeatroService teatro;
    private Scanner entrada;

    public Menu(){
        this.teatro = new TeatroService();
        this.entrada = new Scanner(System.in);
    }

    public void ejecutar(){
        int opcion = 0;

        while (opcion != 5) {
            mostrarMenu();



            try {
                opcion = entrada.nextInt();

                entrada.nextLine();

                switch (opcion) {
                    case 1:
                        mostrarMapaAsientos();
                        break;
                    case 2:
                        gestionarReservas();
                        break;
                    case 3:
                        gestionarCancelacion();
                        break;
                    case 4:
                        mostrarEstadisticas();
                        break;
                    case 5:
                        System.out.println("Saliendo del sistema");
                        break;
                
                    default:
                    System.out.println("Opción inválida, selecciona una opción válida");
                        break;
                }
                
            } catch (InputMismatchException e) {
                System.out.println("ERROR: debe ingresar una opción del menú");
                entrada.nextLine();
                opcion = 0;
            }
            
        }
        
        
    }

    private void mostrarMenu(){
        System.out.println("Sistema de reservacion de teatro");
        System.out.println("1. Ver mapa de asientos");
        System.out.println("2. Gestionar reservas");
        System.out.println("3. Gestionar cancelaciones");
        System.out.println("4. Mostrar estadísticas");
        System.out.println("5. Salir del sistema");
    }

    private void mostrarMapaAsientos(){
        System.out.println("\n---- Mapa de asientos (L=libre, X=ocupado)");   

        EstadoAsiento[][] estado = teatro.ocupacionAsientos();

        System.out.println("  ");

        for (int j = 0; j < estado[0].length; j++) {
            System.out.print(j + " ");
        }

        System.out.println();
        System.out.println(" --- ".repeat(estado[0].length + 1));

        for (int i = 0; i < estado.length; i++) {
            System.out.printf("%2d| ", i);

            for (int j = 0; j < estado[i].length; j++) {
                char simbolo = (estado[i][j] == EstadoAsiento.LIBRE) ? 'L' : 'X';
                System.out.print(simbolo + " ");
            }
            System.out.println();
        }        
    }

    private void gestionarReservas()  {
        try {
            System.out.println("Ingrese el número e fila para reservar");
            int fila = entrada.nextInt();

            System.out.println("Ingrese el número de la columna para reservar");
            int columna = entrada.nextInt();

            teatro.reservarAsiento(fila, columna);
            
            System.out.println("Reserva realizado con éxito");

        } catch (InputMismatchException e) {
            System.out.println("ERROR: fila y columan deben ser números");
            entrada.nextLine();
        }
        catch(AsientoInvalidoException | AsientoOcupadoException e){
            System.out.println("Error al reservar" + e.getMessage());
        }
    }

    private void gestionarCancelacion(){
        try {
            System.out.println("Ingrese el número e fila para cancelar");
            int fila = entrada.nextInt();

            System.out.println("Ingrese el número de la columna para cancelar");
            int columna = entrada.nextInt();

            teatro.cancelacionReserva(fila, columna);
            System.out.println("Cancelación realizado con éxito");

        } catch (InputMismatchException e) {
            System.out.println("ERROR: fila y columan deben ser números");
            entrada.nextLine();
        }
        catch(AsientoInvalidoException | AsientoLibreException e){
            System.out.println("Error al cancela" + e.getMessage());
        }
    }

    private void mostrarEstadisticas(){
        String estadistica = teatro.calcularEstadisticas();
        System.out.println(estadistica);
    }
}

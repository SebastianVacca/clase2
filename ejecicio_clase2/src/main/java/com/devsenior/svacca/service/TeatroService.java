package com.devsenior.svacca.service;

import com.devsenior.svacca.exceptions.AsientoInvalidoException;
import com.devsenior.svacca.exceptions.AsientoLibreException;
import com.devsenior.svacca.exceptions.AsientoOcupadoException;
import com.devsenior.svacca.model.Asiento;
import com.devsenior.svacca.model.EstadoAsiento;

public class TeatroService {
    private final int FILAS = 10;
    private final int COLUMNAS = 6;
    private Asiento[][] asientos;
    
    

    public TeatroService(){
        asientos = new Asiento[FILAS][COLUMNAS];//Inicializacion del arreglo "Asientos" con las constantes definidas en los atributos        
        inicializarAsiento();
    }

    private void inicializarAsiento(){
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                asientos[i][j] = new Asiento();
            }
        }
    }
 
    public EstadoAsiento[][] ocupacionAsientos(){
        EstadoAsiento[][] estadoAsientos = new EstadoAsiento[FILAS][COLUMNAS];
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                
                    estadoAsientos[i][j] = asientos[i][j].getEstado();
            }
        }
        return estadoAsientos;
    }

    public void reservarAsiento(int fila, int columna) throws AsientoInvalidoException, AsientoOcupadoException{
        if (fila < 0 || fila >= FILAS || columna < 0 || columna >= COLUMNAS) {
            throw new AsientoInvalidoException("Fila o columna fuera del rango");
        }
        if (!asientos[fila][columna].isLibre()) {
            throw new AsientoOcupadoException("El asiento está reservado");
        } 
        asientos[fila][columna].setEstado(EstadoAsiento.OCUPADO);
         
    }

    public void cancelacionReserva(int fila, int columna) throws AsientoInvalidoException, AsientoLibreException{
        if (fila < 0 || fila >= FILAS || columna < 0 || columna >= COLUMNAS) {
            throw new AsientoInvalidoException("Fila o columna fuera del rango");
        }
        if (asientos[fila][columna].isLibre()){
            throw new AsientoLibreException("No se puede cancelar una reserva hecha sobre un asiento libre"); 
        } 
        asientos[fila][columna].setEstado(EstadoAsiento.LIBRE);
    }

    public String calcularEstadisticas(){
        int ocupados = 0;
        int libres = 0;
        int totalAsiento = FILAS * COLUMNAS;

        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                if (asientos[i][j].isLibre()) {
                    libres++;
                } else {
                    ocupados++;
                }                
            }
        }

        Double porcentajeOcupacion = (double) ocupados / totalAsiento * 100;

        return String.format("---- Estadística de ocupación ----%n" +
        "Asientos ocupados: %d%n" + 
        "Asientos libres: %d%n" +
        "Porcentaje de ocupación: %.2f%n", ocupados,libres, porcentajeOcupacion);
    }
}

package modelos;

import interfaces.IConectable;
import interfaces.IRecargable;

public class DronTransporte extends Vehiculo implements IConectable, IRecargable {

    private int nivelBateria;

    public DronTransporte(String id, int nivelBateria) {
        super(id);
        this.nivelBateria = nivelBateria;
    }

    @Override
    public void patronMovimiento() {
        System.out.println("[Dron " + getId()
                + "] Movimiento: vuelo autonomo a baja altitud. Bateria: "
                + nivelBateria + "%");
    }

    @Override
    public void sincronizarGPS() {
        System.out.println("[Dron " + getId()
                + "] GPS sincronizado via satelite.");
    }

    @Override
    public void recargarEnergia() {
        nivelBateria = 100;

        System.out.println("[Dron " + getId()
                + "] Bateria recargada al 100%.");
    }

    public int getNivelBateria() {
        return nivelBateria;
    }
}
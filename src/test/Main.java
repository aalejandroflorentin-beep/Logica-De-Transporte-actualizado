package test;

import controlador.CentroControl;
import modelos.BicicletaDeCarga;
import modelos.CamionAutonomo;
import modelos.DronTransporte;
import reportes.ReporteFlota;


public class Main {

    public static void main(String[] args) {


        CentroControl centro = new CentroControl();

        DronTransporte dron1 = new DronTransporte("DRON-001", 80);
        DronTransporte dron2 = new DronTransporte("DRON-002", 45);
        CamionAutonomo camion1 = new CamionAutonomo("CAM-001", "Ruta 1");
        CamionAutonomo camion2 = new CamionAutonomo("CAM-002", "Ruta 2");
        BicicletaDeCarga bici1 = new BicicletaDeCarga("BIC-001", 15.5);

        titulo("CRUD: CREATE (registrar vehiculos)");
        centro.crearVehiculo(dron1);
        centro.crearVehiculo(dron2);
        centro.crearVehiculo(camion1);
        centro.crearVehiculo(camion2);
        centro.crearVehiculo(bici1);

        centro.crearVehiculo(dron1);

        titulo("CRUD: READ (listar y buscar)");
        centro.listarVehiculos();

        System.out.println("-> Buscar DRON-001:");
        centro.buscarVehiculo("DRON-001");

        System.out.println("-> Buscar ID que no existe:");
        centro.buscarVehiculo("ZZZ-999");

        titulo("CRUD: UPDATE (modificar estado)");
        centro.modificarVehiculo("CAM-001");
        centro.modificarVehiculo("DRON-002");

        titulo("CRUD: DELETE (eliminar vehiculo)");
        centro.eliminarVehiculo("CAM-002");
        centro.eliminarVehiculo("ZZZ-000");

        titulo("Lambda: monitorear flota");
        centro.monitorearFlota();

        titulo("Streams: filtrar, mapear y contar");

        System.out.println("-> Filtrar vehiculos conectables:");
        centro.filtrarConectables();

        System.out.println("\n-> Obtener lista de IDs:");
        centro.obtenerIds();

        System.out.println("\n-> Contar total de vehiculos:");
        centro.contarVehiculos();

        System.out.println("\n-> Buscar por tipo DronTransporte:");
        centro.buscarPorTipo("DronTransporte");

        titulo("Ordenamiento");
        centro.ordenarPorId();
        centro.ordenarPorTipo();

        titulo("Comportamientos de las interfaces");
        dron1.sincronizarGPS();
        dron1.recargarEnergia();
        camion1.sincronizarGPS();

        titulo("Reporte completo");

        ReporteFlota reporte = new ReporteFlota(centro.getFlota());
        reporte.imprimirReporteCompleto();

        System.out.println("-> Buscar por prefijo DRON:");
        reporte.buscarPorPrefijo("DRON");

        System.out.println("\n-> Existe alguna BicicletaDeCarga?");
        reporte.existeTipo("BicicletaDeCarga");

        System.out.println("\n-> Existe algun tipo que no esta en la flota?");
        reporte.existeTipo("Helicoptero");

        System.out.println("\n[Sistema] Ejecucion finalizada correctamente.");
    }

    private static void titulo(String texto) {
        System.out.println("\n==========================================");
        System.out.println("  " + texto);
        System.out.println("==========================================");
    }
}
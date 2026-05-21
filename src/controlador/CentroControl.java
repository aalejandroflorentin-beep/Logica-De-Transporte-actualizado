package controlador;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import interfaces.IConectable;
import modelos.Vehiculo;

public class CentroControl {

    private final ArrayList<Vehiculo> flota;

    public CentroControl() {
        this.flota = new ArrayList<>();
    }

    public void crearVehiculo(Vehiculo v) {
        if (v == null) {
            System.out.println("[ERROR] No se puede registrar un vehiculo nulo.");
            return;
        }

        boolean duplicado = flota.stream()
                .anyMatch(u -> u.getId().equalsIgnoreCase(v.getId()));

        if (duplicado) {
            System.out.println("[AVISO] Ya existe un vehiculo con ID: " + v.getId());
        } else {
            flota.add(v);
            System.out.println("[OK] Vehiculo registrado: " + v.getId()
                    + " (" + v.getClass().getSimpleName() + ")");
        }
    }

    public void listarVehiculos() {
        System.out.println("\n+----------------------------------+");
        System.out.println("|      LISTADO DE LA FLOTA         |");
        System.out.println("+----------------------------------+");

        if (flota.isEmpty()) {
            System.out.println("  (La flota esta vacia)");
            return;
        }

        flota.forEach(v ->
                System.out.printf("  - %-12s | Tipo: %s%n",
                        v.getId(),
                        v.getClass().getSimpleName())
        );

        System.out.println("  Total: " + flota.size() + " unidad(es)\n");
    }

    public Vehiculo buscarVehiculo(String id) {
        Optional<Vehiculo> resultado = flota.stream()
                .filter(v -> v.getId().equalsIgnoreCase(id))
                .findFirst();

        if (resultado.isPresent()) {
            System.out.println("[OK] Vehiculo encontrado: " + resultado.get().getId()
                    + " (" + resultado.get().getClass().getSimpleName() + ")");
            return resultado.get();
        } else {
            System.out.println("[AVISO] No se encontro ningun vehiculo con ID: " + id);
            return null;
        }
    }

    public void modificarVehiculo(String id) {
        Vehiculo v = buscarVehiculo(id);

        if (v != null) {
            System.out.println("[UPDATE] Actualizando estado de: " + v.getId());
            v.patronMovimiento();
        }
    }

    public void eliminarVehiculo(String id) {
        boolean eliminado = flota.removeIf(v -> v.getId().equalsIgnoreCase(id));

        if (eliminado) {
            System.out.println("[OK] Vehiculo eliminado: " + id);
        } else {
            System.out.println("[AVISO] No se encontro vehiculo con ID: " + id + " para eliminar.");
        }
    }

    public void monitorearFlota() {
        System.out.println("\n--- Monitoreando flota (lambda) ---");

        flota.forEach(v -> v.patronMovimiento());

        System.out.println("--- Fin del monitoreo ---\n");
    }

    public List<Vehiculo> filtrarConectables() {
        List<Vehiculo> conectables = flota.stream()
                .filter(v -> v instanceof IConectable)
                .collect(Collectors.toList());

        System.out.println("\n[Streams] Vehiculos conectables: " + conectables.size());

        conectables.forEach(v ->
                System.out.println("  - " + v.getId() + " (" + v.getClass().getSimpleName() + ")"));

        return conectables;
    }

    public List<String> obtenerIds() {
        List<String> ids = flota.stream()
                .map(Vehiculo::getId)
                .collect(Collectors.toList());

        System.out.println("\n[Streams] IDs registrados: " + ids);

        return ids;
    }

    public long contarVehiculos() {
        long total = flota.stream().count();

        System.out.println("[Streams] Total de vehiculos: " + total);

        return total;
    }

    public List<Vehiculo> buscarPorTipo(String tipo) {
        List<Vehiculo> resultado = flota.stream()
                .filter(v -> v.getClass().getSimpleName().equalsIgnoreCase(tipo))
                .collect(Collectors.toList());

        System.out.println("\n[Streams] Vehiculos de tipo \"" + tipo + "\": " + resultado.size());

        resultado.forEach(v -> System.out.println("  - " + v.getId()));

        return resultado;
    }

    public List<Vehiculo> ordenarPorId() {
        List<Vehiculo> ordenada = flota.stream()
                .sorted(Comparator.comparing(Vehiculo::getId))
                .collect(Collectors.toList());

        System.out.println("\n[Ordenamiento] Flota ordenada por ID:");

        ordenada.forEach(v ->
                System.out.printf("  %-12s -> %s%n",
                        v.getId(),
                        v.getClass().getSimpleName()));

        return ordenada;
    }

    public List<Vehiculo> ordenarPorTipo() {
        List<Vehiculo> ordenada = flota.stream()
                .sorted(Comparator.comparing(v -> v.getClass().getSimpleName()))
                .collect(Collectors.toList());

        System.out.println("\n[Ordenamiento] Flota ordenada por tipo:");

        ordenada.forEach(v ->
                System.out.printf("  %-20s -> %s%n",
                        v.getClass().getSimpleName(),
                        v.getId()));

        return ordenada;
    }

    public List<Vehiculo> getFlota() {
        return new ArrayList<>(flota);
    }
}
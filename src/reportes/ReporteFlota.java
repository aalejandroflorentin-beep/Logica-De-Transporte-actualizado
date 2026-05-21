package reportes;
import java.util.List;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.stream.Collectors;
import interfaces.IConectable;
import interfaces.IRecargable;
import modelos.DronTransporte;
import modelos.Vehiculo;

public class ReporteFlota {

    private final List<Vehiculo> flota;

    public ReporteFlota(List<Vehiculo> flota) {
        this.flota = flota;
    }

    public void generarResumen() {
        long total = flota.stream().count();
        long conectables = flota.stream()
                .filter(v -> v instanceof IConectable)
                .count();

        long recargables = flota.stream()
                .filter(v -> v instanceof IRecargable)
                .count();

        System.out.println("\n+---------------------------------------+");
        System.out.println("|        RESUMEN GENERAL DE FLOTA       |");
        System.out.println("+---------------------------------------+");
        System.out.printf("|  Total de vehiculos   : %-14d |%n", total);
        System.out.printf("|  Con GPS (IConectable): %-14d |%n", conectables);
        System.out.printf("|  Recargables          : %-14d |%n", recargables);
        System.out.println("+---------------------------------------+");
    }

    public Map<String, Long> contarPorTipo() {
        Map<String, Long> mapa = flota.stream()
                .collect(Collectors.groupingBy(
                        v -> v.getClass().getSimpleName(),
                        Collectors.counting()
                ));

        System.out.println("\n[Estadisticas] Vehiculos por tipo:");

        mapa.forEach((tipo, cantidad) ->
                System.out.printf("  %-20s : %d%n", tipo, cantidad));

        return mapa;
    }

    public double estadisticasBateria() {
        OptionalDouble promedio = flota.stream()
                .filter(v -> v instanceof DronTransporte)
                .mapToInt(v -> ((DronTransporte) v).getNivelBateria())
                .average();

        if (promedio.isPresent()) {
            System.out.printf("%n[Estadisticas] Bateria promedio de drones: %.1f%%%n",
                    promedio.getAsDouble());

            return promedio.getAsDouble();
        } else {
            System.out.println("[Estadisticas] No hay drones registrados en la flota.");

            return -1;
        }
    }

    public void clasificarPorConectividad() {
        Map<Boolean, List<Vehiculo>> particion = flota.stream()
                .collect(Collectors.partitioningBy(v -> v instanceof IConectable));

        System.out.println("\n[Clasificacion] Vehiculos con GPS:");

        particion.get(true).forEach(v ->
                System.out.println("  SI - " + v.getId() + " (" + v.getClass().getSimpleName() + ")"));

        System.out.println("[Clasificacion] Vehiculos sin GPS:");

        particion.get(false).forEach(v ->
                System.out.println("  NO - " + v.getId() + " (" + v.getClass().getSimpleName() + ")"));
    }

    public List<String> listarIds() {
        List<String> ids = flota.stream()
                .map(Vehiculo::getId)
                .sorted()
                .collect(Collectors.toList());

        System.out.println("\n[IDs registrados] " + ids);

        return ids;
    }

    public List<Vehiculo> buscarPorPrefijo(String prefijo) {
        List<Vehiculo> resultado = flota.stream()
                .filter(v -> v.getId().toUpperCase().startsWith(prefijo.toUpperCase()))
                .collect(Collectors.toList());

        System.out.println("\n[Busqueda] Prefijo \"" + prefijo + "\": "
                + resultado.size() + " resultado(s)");

        resultado.forEach(v ->
                System.out.println("  -> " + v.getId()
                        + " (" + v.getClass().getSimpleName() + ")"));

        return resultado;
    }

    public boolean existeTipo(String tipo) {
        boolean existe = flota.stream()
                .anyMatch(v -> v.getClass().getSimpleName().equalsIgnoreCase(tipo));

        System.out.println("[Busqueda] Existe \"" + tipo + "\"? -> " + existe);

        return existe;
    }

    public void imprimirReporteCompleto() {
        System.out.println("\n==========================================");
        System.out.println("       REPORTE COMPLETO DE LA FLOTA");
        System.out.println("==========================================");

        generarResumen();
        contarPorTipo();
        estadisticasBateria();
        clasificarPorConectividad();
        listarIds();

        System.out.println("==========================================\n");
    }
}
import java.time.LocalDate; // Clase para manejar fechas
import java.time.temporal.ChronoUnit; // Permite calcular diferencias de tiempo
import java.util.ArrayList; // Almacena y maneja listas de elementos
import java.util.List; // Interfaz generica para listas

public class GestorReportes {
    private ArrayList<MascotaReporte> reportes;

    public GestorReportes() {
        reportes = new ArrayList<>();
    }

    public boolean existeIdReporte(String idReporte) { // Verifica si un ID de reporte ya esta en la lista
        for (MascotaReporte r : reportes) {
            if (r.getIdReporte().equalsIgnoreCase(idReporte)) {
                return true;
            }
        }
        return false;
    }

    public void agregarReporte(MascotaReporte reporte) {
        reportes.add(reporte);
    }

    public MascotaReporte buscarPorIdReporte(String idReporte) {
        for (MascotaReporte r : reportes) {
            if (r.getIdReporte().equalsIgnoreCase(idReporte)) {
                return r;
            }
        }
        return null;
    }

    public List<MascotaReporte> buscarPorIdReportante(String idReportante) {
        // Busca todos los reportes hechos por una misma persona
        List<MascotaReporte> resultados = new ArrayList<>();
        for (MascotaReporte r : reportes) {
            if (r.getIdReportante().equalsIgnoreCase(idReportante)) {
                resultados.add(r);
            }
        }
        return resultados;
    }

    public List<MascotaReporte> buscarPorEspecie(String especie) { 
          // Busca todos los reportes según especie (DOG o CAT)
        List<MascotaReporte> resultados = new ArrayList<>();
        for (MascotaReporte r : reportes) {
            if (r.getEspecie().equalsIgnoreCase(especie)) {
                resultados.add(r);
            }
        }
        return resultados;
    }

    public List<MascotaReporte> buscarPorZona(String zona) {
        // Busca reportes por la zona.
        List<MascotaReporte> resultados = new ArrayList<>();
        for (MascotaReporte r : reportes) {
            if (r.getZona().equalsIgnoreCase(zona)) {
                resultados.add(r);
            }
        }
        return resultados;
    }

    public List<MascotaReporte> getTodosReportes() {
        return new ArrayList<>(reportes);
    }

    public int contarPorTipo(String tipo) {
        int count = 0;
        for (MascotaReporte r : reportes) {
            if (r.getTipoReporte().equalsIgnoreCase(tipo)) {
                count++;
            }
        }
        return count;
    }

    public int contarPorEspecie(String especie) {
        // Cuenta cuántos reportes corresponden a una especie (DOG o CAT)
        int count = 0;
        for (MascotaReporte r : reportes) {
            if (r.getEspecie().equalsIgnoreCase(especie)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Busca coincidencias entre reportes PDR y ENC según reglas:
     * - misma especie
     * - mismo color exacto
     * - misma zona exacta
     * - diferencia de fecha <= 7 días
     * - microchip coincide (prioritario)
     * Retorna lista de pares (PDR, ENC) que cumplen al menos 2 criterios.
     */
    public List<String> buscarCoincidencias() {
        List<String> coincidencias = new ArrayList<>();

        List<MascotaReporte> perdidos = new ArrayList<>();
        List<MascotaReporte> encontrados = new ArrayList<>();
        
        // Clasifica los reportes en perdidos y encontrados
        for (MascotaReporte r : reportes) {
            if (r.getTipoReporte().equalsIgnoreCase("PDR")) {
                perdidos.add(r);
            } else if (r.getTipoReporte().equalsIgnoreCase("ENC")) {
                encontrados.add(r);
            }
        }

        // Primero coincidencias con microchip (prioritarias)
        for (MascotaReporte p : perdidos) {
            for (MascotaReporte e : encontrados) {
                if (!p.getMicrochip().isEmpty() && p.getMicrochip().equalsIgnoreCase(e.getMicrochip())) {
                    coincidencias.add(formatearCoincidencia(p, e, true));
                }
            }
        }

        // Luego coincidencias con al menos 2 criterios (especie, color, zona, fecha ventana)
        for (MascotaReporte p : perdidos) {
            for (MascotaReporte e : encontrados) {
                if (!p.getMicrochip().isEmpty() && p.getMicrochip().equalsIgnoreCase(e.getMicrochip())) {
                    // Ya agregado arriba, evitar duplicados
                    continue;
                }
                int coincidenciasCount = 0;
                if (p.getEspecie().equalsIgnoreCase(e.getEspecie())) coincidenciasCount++;
                if (p.getColor().equalsIgnoreCase(e.getColor())) coincidenciasCount++;
                if (p.getZona().equalsIgnoreCase(e.getZona())) coincidenciasCount++;
                // Calcula la diferencia de dias entre fechas
                long dias = Math.abs(ChronoUnit.DAYS.between(p.getFechaReporte(), e.getFechaReporte()));
                if (dias <= 7) coincidenciasCount++;

                if (coincidenciasCount >= 2) {
                    coincidencias.add(formatearCoincidencia(p, e, false));
                }
            }
        }

        return coincidencias;
    }

    private String formatearCoincidencia(MascotaReporte p, MascotaReporte e, boolean microchipPrioritario) {
        
        StringBuilder sb = new StringBuilder();
        sb.append("----------------------------------------------\n");
        sb.append("PDR - Pérdida:\n");
        sb.append("ID Reportante: ").append(p.getIdReportante()).append("\n");
        sb.append("Nombre: ").append(p.getNombreCompleto()).append("\n");
        sb.append("Especie: ").append(p.getEspecie()).append("\n");
        sb.append("Color: ").append(p.getColor()).append("\n");
        sb.append("Zona: ").append(p.getZona()).append("\n");
        sb.append("Fecha: ").append(p.getFechaReporteFormateada()).append("\n");
        sb.append("ENC - Encontrada:\n");
        sb.append("ID Reportante: ").append(e.getIdReportante()).append("\n");
        sb.append("Nombre: ").append(e.getNombreCompleto()).append("\n");
        sb.append("Especie: ").append(e.getEspecie()).append("\n");
        sb.append("Color: ").append(e.getColor()).append("\n");
        sb.append("Zona: ").append(e.getZona()).append("\n");
        sb.append("Fecha: ").append(e.getFechaReporteFormateada()).append("\n");
        if (microchipPrioritario) {
            sb.append("** Coincidencia prioritaria por Microchip **\n");
        }
        return sb.toString(); // retorna el texto con los detalles de conincidencia
    }
}


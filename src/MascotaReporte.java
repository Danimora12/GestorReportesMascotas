import java.time.LocalDate; // Manejar Fechas
import java.time.format.DateTimeFormatter;// Dar formato a alas fechas

public class MascotaReporte {
    private String idReporte;       // REP-0001
    private String idReportante;   // 1-1111-1111
    private String nombreCompleto; // min 7 chars
    private String tipoReporte;    // PDR o ENC
    private LocalDate fechaReporte;
    private String zona;           // max 30 chars
    private String especie;        // DOG o CAT
    private String color;
    private String senasParticulares; // min 10 chars
    private String telefonoContacto;  // ####-####
    private String microchip;      // opcional

    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    //Constante para formatear las fechas en el formato (dd/MM/yyyy)

    public MascotaReporte(String idReporte, String idReportante, String nombreCompleto, String tipoReporte,
                          LocalDate fechaReporte, String zona, String especie, String color,
                          String senasParticulares, String telefonoContacto, String microchip) {
        // Inicializar todos los atributos
        this.idReporte = idReporte;
        this.idReportante = idReportante;
        this.nombreCompleto = nombreCompleto;
        this.tipoReporte = tipoReporte;
        this.fechaReporte = fechaReporte;
        this.zona = zona;
        this.especie = especie;
        this.color = color;
        this.senasParticulares = senasParticulares;
        this.telefonoContacto = telefonoContacto;
        this.microchip = microchip;
    }

    // Getters y setters (excepto idReporte, idReportante y fechaReporte que no se modifican)

    public String getIdReporte() {
        return idReporte;
    }

    public String getIdReportante() {
        return idReportante;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getTipoReporte() {
        return tipoReporte;
    }

    public void setTipoReporte(String tipoReporte) {
        this.tipoReporte = tipoReporte;
    }

    public LocalDate getFechaReporte() {
        return fechaReporte;
    }

    public String getZona() {
        return zona;
    }

    public void setZona(String zona) {
        this.zona = zona;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getSenasParticulares() {
        return senasParticulares;
    }

    public void setSenasParticulares(String senasParticulares) {
        this.senasParticulares = senasParticulares;
    }

    public String getTelefonoContacto() {
        return telefonoContacto;
    }

    public void setTelefonoContacto(String telefonoContacto) {
        this.telefonoContacto = telefonoContacto;
    }

    public String getMicrochip() {
        return microchip;
    }

    public void setMicrochip(String microchip) {
        this.microchip = microchip;
    }

    public String getFechaReporteFormateada() {
        return fechaReporte.format(FORMATO_FECHA);
    }

    @Override
    public String toString() {
        // Sobrescribe toString() para mostrar un resumen legible del objeto
        return String.format("ID Reporte: %s | ID Reportante: %s | Nombre: %s | Tipo: %s | Fecha: %s | Zona: %s | Especie: %s | Color: %s | Señas: %s | Teléfono: %s | Microchip: %s",
                idReporte, idReportante, nombreCompleto, tipoReporte, getFechaReporteFormateada(), zona, especie, color, senasParticulares, telefonoContacto, microchip.isEmpty() ? "N/A" : microchip);
    }
}

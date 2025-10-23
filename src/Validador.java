import java.time.LocalDate;
import java.time.format.DateTimeFormatter; //Dar formato a fechas
import java.time.format.DateTimeParseException; // Excepcion que ocurre si la fecha no es valida
import java.util.regex.Pattern; // Clase para trabajar con exprexsiones regulares
public class Validador {
    
    private static final Pattern PATRON_CEDULA = Pattern.compile("\\d-\\d{4}-\\d{4}");
    private static final Pattern PATRON_TELEFONO = Pattern.compile("\\d{4}-\\d{4}");
    private static final Pattern PATRON_ID_REPORTE = Pattern.compile("REP-\\d{4}");
    private static final Pattern PATRON_CODIGO_3LETRAS = Pattern.compile("[A-Z]{3}");
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    public static boolean validarCedula(String cedula) {
        return PATRON_CEDULA.matcher(cedula).matches();
    }
    public static boolean validarTelefono(String telefono) {
        return PATRON_TELEFONO.matcher(telefono).matches();
    }
    public static boolean validarIdReporte(String id) {
        return PATRON_ID_REPORTE.matcher(id).matches();
    }
    public static boolean validarCodigo3Letras(String codigo, String[] validos) {
        if (!PATRON_CODIGO_3LETRAS.matcher(codigo).matches()) return false;
        for (String v : validos) {
            if (v.equals(codigo)) return true;
        }
        return false;
    }
    public static LocalDate validarFecha(String fechaStr) throws DateTimeParseException {
        return LocalDate.parse(fechaStr, FORMATO_FECHA);
    }
}
/*
Universidad Estatal a Distancia
Escuela de ciencia exactas y naturales
Carrera de Ingenieria Informatica
Catedra de Desarrollo de sistemas

Proyecto 1

00824 - Programacion Intermedia

Grupo numero 6
Tutor:
Castilla Salas Wilfrido

Estudiante:
Luis Daniel Mora Viquez

Centro universitario Cede Cartago

III Cuatrimestre 2025
*/


import java.time.LocalDate; // Para manejar fechas
import java.time.format.DateTimeParseException; // Errores en las fechas
import java.util.List; //Para manejar colecciones de datos
import java.util.Scanner; // Para leer entradas de la consola

public class Proyecto1 {
    private static GestorReportes gestor = new GestorReportes();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion = 0;
        do {
            mostrarMenu();
            String entrada = sc.nextLine(); // Leer línea completa para evitar problemas con buffer
            try {
                opcion = Integer.parseInt(entrada);
                switch (opcion) {
                    case 1:
                        registrarReporte();
                        break;
                    case 2:
                        consultarReportes();
                        break;
                    case 3:
                        reporteGeneral();
                        break;
                    case 4:
                        reporteAgrupado();
                        break;
                    case 5:
                        reporteCoincidencias();
                        break;
                    case 6:
                        actualizarReporte();
                        break;
                    case 7:
                        System.out.println("Gracias por usar el sistema. ¡Hasta luego!");
                        break;
                    default:
                        System.out.println("Opción inválida. Intente nuevamente.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Opción inválida. Intente nuevamente.");
            }
        } while (opcion != 7);
    }

    private static void mostrarMenu() {
        System.out.println("==========================dsdsds=================");
        System.out.println("SISTEMA - REFUGIO \"HUELLAS FELICES\"");
        System.out.println("GESTOR DE REPORTES DE MASCOTAS");
        System.out.println("==============================================");
        System.out.println("1. Registrar mascota desaparecida");
        System.out.println("2. Consultar por ID / Especie / Zona");
        System.out.println("3. Reporte general");
        System.out.println("4. Reporte agrupado");
        System.out.println("5. Ver coincidencias");
        System.out.println("6. Actualizar reporte");
        System.out.println("7. Salir");
        System.out.print("----------------------------------------------\nIngrese una opción: ");
    }

    private static void registrarReporte() {
        System.out.println("----------------------------------------------");
        System.out.println("REGISTRAR NUEVO REPORTE");
        String idReporte;
        do {
            System.out.print("Ingrese ID del reporte (ejemplo: REP-0001): ");
            idReporte = sc.nextLine().trim();
            if (!Validador.validarIdReporte(idReporte)) {
                System.out.println("Formato de ID inválido. Intente nuevamente.");
                continue;
            }
            if (gestor.existeIdReporte(idReporte)) {
                System.out.println("ID ya existe. Ingrese uno nuevo.");
                continue;
            }
            break;
        } while (true);

        String idReportante;
        do {
            System.out.print("Ingrese ID del reportante (1-1111-1111): ");
            idReportante = sc.nextLine().trim();
            if (!Validador.validarCedula(idReportante)) {
                System.out.println("Formato de cédula inválido. Intente nuevamente.");
                continue;
            }
            break;
        } while (true);

        String nombreCompleto;
        do {
            System.out.print("Ingrese nombre completo: ");
            nombreCompleto = sc.nextLine().trim();
            if (nombreCompleto.length() < 7) {
                System.out.println("Nombre debe tener mínimo 7 caracteres.");
                continue;
            }
            break;
        } while (true);

        String tipoReporte = "PDR"; // Por defecto
        System.out.print("Tipo de reporte (PDR/ENC) [PDR por defecto]: ");
        String tipoInput = sc.nextLine().trim();
        if (!tipoInput.isEmpty()) {
            if (!Validador.validarCodigo3Letras(tipoInput, new String[]{"PDR", "ENC"})) {
                System.out.println("Tipo de reporte inválido. Se asigna PDR por defecto.");
            } else {
                tipoReporte = tipoInput;
            }
        }

        LocalDate fechaReporte = LocalDate.now();
        System.out.print("Ingrese fecha del reporte (dd/MM/yyyy) o deje en blanco para hoy: ");
        String fechaInput = sc.nextLine().trim();
        if (!fechaInput.isEmpty()) {
            try {
                fechaReporte = Validador.validarFecha(fechaInput);
            } catch (DateTimeParseException e) {
                System.out.println("Fecha inválida. Se asigna fecha actual.");
                fechaReporte = LocalDate.now();
            }
        }

        String zona;
        do {
            System.out.print("Ingrese zona: ");
            zona = sc.nextLine().trim();
            if (zona.isEmpty() || zona.length() > 30) {
                System.out.println("Zona es obligatoria y máximo 30 caracteres.");
                continue;
            }
            break;
        } while (true);

        String especie;
        do {
            System.out.print("Ingrese especie (DOG/CAT): ");
            especie = sc.nextLine().trim();
            if (!Validador.validarCodigo3Letras(especie, new String[]{"DOG", "CAT"})) {
                System.out.println("Especie inválida. Intente nuevamente.");
                continue;
            }
            break;
        } while (true);

        String color;
        do {
            System.out.print("Ingrese color principal: ");
            color = sc.nextLine().trim();
            if (color.isEmpty()) {
                System.out.println("Color es obligatorio.");
                continue;
            }
            break;
        } while (true);

        String senas;
        do {
            System.out.print("Ingrese señas particulares (mínimo 10 caracteres): ");
            senas = sc.nextLine().trim();
            if (senas.length() < 10) {
                System.out.println("Señas particulares deben tener mínimo 10 caracteres.");
                continue;
            }
            break;
        } while (true);

        String telefono;
        do {
            System.out.print("Ingrese teléfono de contacto (####-####): ");
            telefono = sc.nextLine().trim();
            if (!Validador.validarTelefono(telefono)) {
                System.out.println("Formato de teléfono inválido.");
                continue;
            }
            break;
        } while (true);

        System.out.print("Ingrese microchip (opcional, deje en blanco si no tiene): ");
        String microchip = sc.nextLine().trim();

        MascotaReporte nuevoReporte = new MascotaReporte(idReporte, idReportante, nombreCompleto, tipoReporte,
                fechaReporte, zona, especie, color, senas, telefono, microchip);

        gestor.agregarReporte(nuevoReporte);
        System.out.println("Reporte registrado con éxito.");
    }

    private static void consultarReportes() {
        System.out.println("----------------------------------------------");
        System.out.println("CONSULTA DE REPORTES POR CRITERIO");
        System.out.println("Seleccione criterio de búsqueda:");
        System.out.println("1. ID del reportante");
        System.out.println("2. Especie");
        System.out.println("3. Zona");
        System.out.print("Ingrese opción: ");
        String opcionStr = sc.nextLine();
        int opcion;
        try {
            opcion = Integer.parseInt(opcionStr);
        } catch (NumberFormatException e) {
            System.out.println("Opción inválida.");
            return;
        }

        List<MascotaReporte> resultados = null;

        switch (opcion) {
            case 1:
                System.out.print("Ingrese ID del reportante (1-1111-1111): ");
                String idReportante = sc.nextLine().trim();
                if (!Validador.validarCedula(idReportante)) {
                    System.out.println("Formato de cédula inválido.");
                    return;
                }
                resultados = gestor.buscarPorIdReportante(idReportante);
                break;
            case 2:
                System.out.print("Ingrese especie (DOG/CAT): ");
                String especie = sc.nextLine().trim();
                if (!Validador.validarCodigo3Letras(especie, new String[]{"DOG", "CAT"})) {
                    System.out.println("Especie inválida.");
                    return;
                }
                resultados = gestor.buscarPorEspecie(especie);
                break;
            case 3:
                System.out.print("Ingrese zona: ");
                String zona = sc.nextLine().trim();
                if (zona.isEmpty()) {
                    System.out.println("Zona no puede estar vacía.");
                    return;
                }
                resultados = gestor.buscarPorZona(zona);
                break;
            default:
                System.out.println("Opción inválida.");
                return;
        }

        if (resultados == null || resultados.isEmpty()) {
            System.out.println("No se encontraron resultados.");
            return;
        }

        System.out.println("Resultados encontrados:");
        System.out.println("ID Reportante | Nombre | Fecha | Zona | Tipo");
        System.out.println("--------------+-------------------+------------+-----------+------");
        for (MascotaReporte r : resultados) {
            System.out.printf("%-13s | %-17s | %-10s | %-9s | %-4s\n",
                    r.getIdReportante(), r.getNombreCompleto(), r.getFechaReporteFormateada(), r.getZona(), r.getTipoReporte());
        }
    }

    private static void reporteGeneral() {
        System.out.println("----------------------------------------------");
        System.out.println("REPORTE GENERAL DE MASCOTAS");
        System.out.println("ID Reportante | Nombre Completo    | Fecha      | Zona      | Tipo");
        System.out.println("--------------+-------------------+------------+-----------+------");
        List<MascotaReporte> todos = gestor.getTodosReportes();
        for (MascotaReporte r : todos) {
            System.out.printf("%-13s | %-17s | %-10s | %-9s | %-4s\n",
                    r.getIdReportante(), r.getNombreCompleto(), r.getFechaReporteFormateada(), r.getZona(), r.getTipoReporte());
        }
        System.out.println("Total de reportes: " + todos.size());
    }

    private static void reporteAgrupado() {
        System.out.println("----------------------------------------------");
        System.out.println("REPORTE AGRUPADO DE MASCOTAS");
        int pdrCount = gestor.contarPorTipo("PDR");
        int encCount = gestor.contarPorTipo("ENC");
        int dogCount = gestor.contarPorEspecie("DOG");
        int catCount = gestor.contarPorEspecie("CAT");

        System.out.println("Conteo por tipo:");
        System.out.println("PDR: " + pdrCount + " ENC: " + encCount);
        System.out.println("Conteo por especie:");
        System.out.println("DOG: " + dogCount + " CAT: " + catCount);
    }

    private static void reporteCoincidencias() {
        System.out.println("----------------------------------------------");
        System.out.println("REPORTE DE COINCIDENCIAS ENCONTRADAS");
        List<String> coincidencias = gestor.buscarCoincidencias();
        if (coincidencias.isEmpty()) {
            System.out.println("No se encontraron coincidencias.");
        } else {
            for (String c : coincidencias) {
                System.out.println(c);
            }
            System.out.println("----------------------------------------------");
            System.out.println("Coincidencias encontradas: " + coincidencias.size());
        }
    }

    private static void actualizarReporte() {
        System.out.println("----------------------------------------------");
        System.out.println("ACTUALIZAR ESTADO DE UN REPORTE");
        System.out.print("Ingrese ID del reporte (No editable): ");
        String idReporte = sc.nextLine().trim();
        MascotaReporte reporte = gestor.buscarPorIdReporte(idReporte);
        if (reporte == null) {
            System.out.println("Reporte no encontrado.");
            return;
        }

        System.out.println("Reporte encontrado:");
        System.out.println(reporte.toString());

        System.out.println("Seleccione nueva acción:");
        System.out.println("1. Editar un solo dato");
        System.out.println("2. Reingresar todos los datos");
        System.out.print("Ingrese opción: ");
        String opcionStr = sc.nextLine();
        int opcion;
        try {
            opcion = Integer.parseInt(opcionStr);
        } catch (NumberFormatException e) {
            System.out.println("Opción inválida.");
            return;
        }

        if (opcion == 1) {
            editarUnDato(reporte);
        } else if (opcion == 2) {
            reingresarDatos(reporte);
        } else {
            System.out.println("Opción inválida.");
        }
    }

    private static void editarUnDato(MascotaReporte reporte) {
        System.out.println("¿Qué dato desea editar?");
        System.out.println("1. Nombre completo");
        System.out.println("2. Tipo de Reporte (PDR/ENC)");
        System.out.println("3. Zona");
        System.out.println("4. Especie (DOG/CAT)");
        System.out.println("5. Color principal");
        System.out.println("6. Señas particulares");
        System.out.println("7. Teléfono de contacto");
        System.out.println("8. Microchip");
        System.out.print("Ingrese opción: ");
        String opcionStr = sc.nextLine();
        int opcion;
        try {
            opcion = Integer.parseInt(opcionStr);
        } catch (NumberFormatException e) {
            System.out.println("Opción inválida.");
            return;
        }

        switch (opcion) {
            case 1:
                String nombre;
                do {
                    System.out.print("Nuevo nombre completo: ");
                    nombre = sc.nextLine().trim();
                    if (nombre.length() < 7) {
                        System.out.println("Nombre debe tener mínimo 7 caracteres.");
                        continue;
                    }
                    break;
                } while (true);
                reporte.setNombreCompleto(nombre);
                System.out.println("Edición exitosa: Nombre actualizado a " + nombre);
                break;
            case 2:
                String tipo;
                do {
                    System.out.print("Nuevo tipo de reporte (PDR/ENC): ");
                    tipo = sc.nextLine().trim();
                    if (!Validador.validarCodigo3Letras(tipo, new String[]{"PDR", "ENC"})) {
                        System.out.println("Tipo inválido.");
                        continue;
                    }
                    break;
                } while (true);
                reporte.setTipoReporte(tipo);
                System.out.println("Edición exitosa: Tipo de reporte actualizado a " + tipo);
                break;
            case 3:
                String zona;
                do {
                    System.out.print("Nueva zona: ");
                    zona = sc.nextLine().trim();
                    if (zona.isEmpty() || zona.length() > 30) {
                        System.out.println("Zona es obligatoria y máximo 30 caracteres.");
                        continue;
                    }
                    break;
                } while (true);
                reporte.setZona(zona);
                System.out.println("Edición exitosa: Zona actualizada a " + zona);
                break;
            case 4:
                String especie;
                do {
                    System.out.print("Nueva especie (DOG/CAT): ");
                    especie = sc.nextLine().trim();
                    if (!Validador.validarCodigo3Letras(especie, new String[]{"DOG", "CAT"})) {
                        System.out.println("Especie inválida.");
                        continue;
                    }
                    break;
                } while (true);
                reporte.setEspecie(especie);
                System.out.println("Edición exitosa: Especie actualizada a " + especie);
                break;
            case 5:
                String color;
                do {
                    System.out.print("Nuevo color principal: ");
                    color = sc.nextLine().trim();
                    if (color.isEmpty()) {
                        System.out.println("Color es obligatorio.");
                        continue;
                    }
                    break;
                } while (true);
                reporte.setColor(color);
                System.out.println("Edición exitosa: Color actualizado a " + color);
                break;
            case 6:
                String senas;
                do {
                    System.out.print("Nuevas señas particulares (mínimo 10 caracteres): ");
                    senas = sc.nextLine().trim();
                    if (senas.length() < 10) {
                        System.out.println("Señas particulares deben tener mínimo 10 caracteres.");
                        continue;
                    }
                    break;
                } while (true);
                reporte.setSenasParticulares(senas);
                System.out.println("Edición exitosa: Señas particulares actualizadas.");
                break;
            case 7:
                String telefono;
                do {
                    System.out.print("Nuevo teléfono de contacto (####-####): ");
                    telefono = sc.nextLine().trim();
                    if (!Validador.validarTelefono(telefono)) {
                        System.out.println("Formato de teléfono inválido.");
                        continue;
                    }
                    break;
                } while (true);
                reporte.setTelefonoContacto(telefono);
                System.out.println("Edición exitosa: Teléfono actualizado a " + telefono);
                break;
            case 8:
                System.out.print("Nuevo microchip (opcional, deje en blanco si no tiene): ");
                String microchip = sc.nextLine().trim();
                reporte.setMicrochip(microchip);
                System.out.println("Edición exitosa: Microchip actualizado.");
                break;
            default:
                System.out.println("Opción inválida.");
        }
    }

    private static void reingresarDatos(MascotaReporte reporte) {
        System.out.println("Reingrese los datos (excepto ID Reporte, ID Reportante y Fecha):");

        String nombreCompleto;
        do {
            System.out.print("Nombre completo: ");
            nombreCompleto = sc.nextLine().trim();
            if (nombreCompleto.length() < 7) {
                System.out.println("Nombre debe tener mínimo 7 caracteres.");
                continue;
            }
            break;
        } while (true);
        reporte.setNombreCompleto(nombreCompleto);

        String tipoReporte;
        do {
            System.out.print("Tipo de reporte (PDR/ENC): ");
            tipoReporte = sc.nextLine().trim();
            if (!Validador.validarCodigo3Letras(tipoReporte, new String[]{"PDR", "ENC"})) {
                System.out.println("Tipo inválido.");
                continue;
            }
            break;
        } while (true);
        reporte.setTipoReporte(tipoReporte);

        String zona;
        do {
            System.out.print("Zona: ");
            zona = sc.nextLine().trim();
            if (zona.isEmpty() || zona.length() > 30) {
                System.out.println("Zona es obligatoria y máximo 30 caracteres.");
                continue;
            }
            break;
        } while (true);
        reporte.setZona(zona);

        String especie;
        do {
            System.out.print("Especie (DOG/CAT): ");
            especie = sc.nextLine().trim();
            if (!Validador.validarCodigo3Letras(especie, new String[]{"DOG", "CAT"})) {
                System.out.println("Especie inválida.");
                continue;
            }
            break;
        } while (true);
        reporte.setEspecie(especie);

        String color;
        do {
            System.out.print("Color principal: ");
            color = sc.nextLine().trim();
            if (color.isEmpty()) {
                System.out.println("Color es obligatorio.");
                continue;
            }
            break;
        } while (true);
        reporte.setColor(color);
        String senas;
        do {
            System.out.print("Señas particulares (mínimo 10 caracteres): ");
            senas = sc.nextLine().trim();
            if (senas.length() < 10) {
                System.out.println("Señas particulares deben tener mínimo 10 caracteres.");
                continue;
            }
            break;
        } while (true);
        reporte.setSenasParticulares(senas);
        String telefono;
        do {
            System.out.print("Teléfono de contacto (####-####): ");
            telefono = sc.nextLine().trim();
            if (!Validador.validarTelefono(telefono)) {
                System.out.println("Formato de teléfono inválido.");
                continue;
            }
            break;
        } while (true);
        reporte.setTelefonoContacto(telefono);
        System.out.print("Microchip (opcional, deje en blanco si no tiene): ");
        String microchip = sc.nextLine().trim();
        reporte.setMicrochip(microchip);
        System.out.println("Edición exitosa: Todos los datos actualizados.");
        System.out.println("Nuevo registro actualizado:");
        System.out.println(reporte.toString());
    }
}

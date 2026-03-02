package utils;

import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Utils {

    public static String obtenerFechaActual() {
        LocalDate fechaActual = LocalDate.now();
        DateTimeFormatter formateador = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return fechaActual.format(formateador);
    }

    public static Double formatear2Decimales(Double precio) {
        DecimalFormat decim = new DecimalFormat("0.00");
        return Double.parseDouble(decim.format(precio));
    }
}

package tutoralerta.servicio;

import java.util.Locale;

public class fichaServicio {

    public String calcularPorcentajeAsistencia(int presentes, int registradas) {
        double porcentaje = ((double) presentes / registradas) * 100.0;
        return String.format(Locale.forLanguageTag("es-EC"), "%.1f %%", porcentaje);
    }
}
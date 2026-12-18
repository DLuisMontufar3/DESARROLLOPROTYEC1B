package tutoralerta.servicio;

public class RiesgoServicio {

    public String clasificarRiesgo(Double porcentajeAsistencia,
                                  Double promedio) {

        if ((porcentajeAsistencia != null && porcentajeAsistencia < 70.0)
                || (promedio != null && promedio < 14.0)) {
            return "Alto";
        }

        if ((porcentajeAsistencia != null && porcentajeAsistencia < 80.0)
                || (promedio != null && promedio < 16.0)) {
            return "Medio";
        }

        return "Bajo";
    }
}

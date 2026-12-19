package tutoralerta.servicio;

public class RiesgoServicio {

    public String clasificarRiesgo(Double porcentajeAsistencia,
                                  Double promedio) {

        if (estaPorDebajoDelLimite(porcentajeAsistencia, 70.0)
                || estaPorDebajoDelLimite(promedio, 14.0)) {
            return "Alto";
        }

        if (estaPorDebajoDelLimite(porcentajeAsistencia, 80.0)
                || estaPorDebajoDelLimite(promedio, 16.0)) {
            return "Medio";
        }

        return "Bajo";
    }

    private boolean estaPorDebajoDelLimite(Double valor, double limite) {
        return valor != null && valor < limite;
    }
}

package tutoralerta.modelo;

/**
 * Estudiante junto con su porcentaje de asistencia y su promedio.
 * Un valor null significa "sin dato" (por ejemplo, un estudiante sin notas).
 */
public class EstudianteEvaluado {

    private final Estudiante estudiante;
    private final Double porcentajeAsistencia;
    private final Double promedio;

    public EstudianteEvaluado(Estudiante estudiante, Double porcentajeAsistencia, Double promedio) {
        this.estudiante = estudiante;
        this.porcentajeAsistencia = porcentajeAsistencia;
        this.promedio = promedio;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public Double getPorcentajeAsistencia() {
        return porcentajeAsistencia;
    }

    public Double getPromedio() {
        return promedio;
    }
}

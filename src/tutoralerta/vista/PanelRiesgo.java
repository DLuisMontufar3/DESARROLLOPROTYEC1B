package tutoralerta.vista;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import tutoralerta.modelo.Estudiante;
import tutoralerta.modelo.EstudianteEvaluado;
import tutoralerta.modelo.Nota;
import tutoralerta.modelo.RegistroAsistencia;
import tutoralerta.servicio.AsistenciaServicio;
import tutoralerta.servicio.EstudianteServicio;
import tutoralerta.servicio.NotaServicio;
import tutoralerta.servicio.RiesgoServicio;

/**
 * HU-B5: lista de estudiantes en riesgo Alto y Medio.
 */
public class PanelRiesgo extends JPanel {

    private static final Locale LOCALE = Locale.forLanguageTag("es-EC");

    private final EstudianteServicio estudianteServicio;
    private final NotaServicio notaServicio;
    private final AsistenciaServicio asistenciaServicio;
    private final RiesgoServicio riesgoServicio;

    private final JLabel lblAlto = new JLabel("0");
    private final JLabel lblMedio = new JLabel("0");
    private final JLabel lblTotal = new JLabel("0");

    private final JLabel estado = Estilo.etiquetaEstado();

    private final DefaultTableModel modelo =
            new DefaultTableModel(
                    new String[]{"Nivel", "Apellidos", "Nombres",
                        "Asistencia", "Promedio"}, 0) {
                @Override
                public boolean isCellEditable(int fila, int columna) {
                    return false;
                }
            };

    private final JTable tabla =
            Estilo.crearTabla(modelo, (t, fila, columna) -> {
                Object nivel = t.getValueAt(fila, 0);
                if ("Alto".equals(nivel)) {
                    return Estilo.ROJO_CLARO;
                }
                if ("Medio".equals(nivel)) {
                    return Estilo.AMARILLO_CLARO;
                }
                return null;
            });

    public PanelRiesgo(Runnable alVolver) throws IOException {
        super(new BorderLayout());

        estudianteServicio = new EstudianteServicio();
        notaServicio = new NotaServicio();
        asistenciaServicio = new AsistenciaServicio();
        riesgoServicio = new RiesgoServicio();

        construirPanel(alVolver);
        cargarLista();
    }

    private void construirPanel(Runnable alVolver) {
        setBackground(Estilo.FONDO);

        add(Estilo.encabezadoModulo(
                "Lista de riesgo",
                "Consultar los estudiantes en riesgo alto y medio",
                new Color(206, 32, 32),
                alVolver), BorderLayout.NORTH);

        JPanel contenido = new JPanel(new BorderLayout(0, 14));
        contenido.setOpaque(false);
        contenido.setBorder(
                BorderFactory.createEmptyBorder(18, 24, 20, 24));

        JPanel resumen = new JPanel(new GridLayout(1, 3, 14, 0));
        resumen.setOpaque(false);
        resumen.add(crearTarjetaResumen(
                "Riesgo alto", lblAlto, Estilo.ROJO));
        resumen.add(crearTarjetaResumen(
                "Riesgo medio", lblMedio, Estilo.AMARILLO_OSCURO));
        resumen.add(crearTarjetaResumen(
                "Total en riesgo", lblTotal, Estilo.AZUL_OSCURO));

        JPanel panelTabla = Estilo.tarjeta();
        panelTabla.setLayout(new BorderLayout(0, 10));
        panelTabla.add(
                Estilo.etiqueta("Estudiantes que necesitan seguimiento"),
                BorderLayout.NORTH);
        panelTabla.add(new JScrollPane(tabla), BorderLayout.CENTER);

        JPanel centro = new JPanel(new BorderLayout(0, 14));
        centro.setOpaque(false);
        centro.add(resumen, BorderLayout.NORTH);
        centro.add(panelTabla, BorderLayout.CENTER);

        contenido.add(centro, BorderLayout.CENTER);
        contenido.add(estado, BorderLayout.SOUTH);

        add(contenido, BorderLayout.CENTER);
    }

    private JPanel crearTarjetaResumen(
            String titulo, JLabel valor, Color colorValor) {

        JPanel tarjeta = Estilo.tarjeta();
        tarjeta.setLayout(new GridLayout(2, 1, 0, 8));

        valor.setFont(Estilo.FUENTE_TITULO);
        valor.setForeground(colorValor);

        tarjeta.add(Estilo.etiqueta(titulo));
        tarjeta.add(valor);

        return tarjeta;
    }

    private void cargarLista() {
        modelo.setRowCount(0);
        lblAlto.setText("0");
        lblMedio.setText("0");
        lblTotal.setText("0");

        List<Estudiante> estudiantes = estudianteServicio.listarOrdenado();

        if (estudiantes.isEmpty()) {
            Estilo.estado(
                    estado,
                    "No hay estudiantes registrados.",
                    Estilo.Tipo.ALERTA);
            return;
        }

        List<EstudianteEvaluado> evaluados = new ArrayList<>();
        Map<String, EstudianteEvaluado> porCedula = new HashMap<>();

        for (Estudiante estudiante : estudiantes) {
            String cedula = estudiante.getCedula();

            List<RegistroAsistencia> asistencias =
                    asistenciaServicio.obtenerRegistrosEstudiante(cedula);
            List<Nota> notas =
                    notaServicio.obtenerNotasEstudiante(cedula);

            EstudianteEvaluado evaluado =
                    riesgoServicio.evaluar(estudiante, asistencias, notas);

            evaluados.add(evaluado);
            porCedula.put(cedula, evaluado);
        }

        List<Estudiante> enRiesgo =
                riesgoServicio.generarListaRiesgo(evaluados);

        int alto = 0;
        int medio = 0;

        for (Estudiante estudiante : enRiesgo) {
            EstudianteEvaluado evaluado =
                    porCedula.get(estudiante.getCedula());

            String nivel = riesgoServicio.clasificarRiesgo(
                    evaluado.getPorcentajeAsistencia(),
                    evaluado.getPromedio());

            if ("Alto".equals(nivel)) {
                alto++;
            } else {
                medio++;
            }

            modelo.addRow(new Object[]{
                nivel,
                estudiante.getApellidos(),
                estudiante.getNombres(),
                formatearAsistencia(evaluado.getPorcentajeAsistencia()),
                formatearPromedio(evaluado.getPromedio())
            });
        }

        lblAlto.setText(String.valueOf(alto));
        lblMedio.setText(String.valueOf(medio));
        lblTotal.setText(String.valueOf(enRiesgo.size()));

        if (enRiesgo.isEmpty()) {
            Estilo.estado(
                    estado,
                    "Ningún estudiante está en riesgo alto o medio.",
                    Estilo.Tipo.EXITO);
        } else {
            Estilo.estado(
                    estado,
                    "Lista de riesgo cargada correctamente.",
                    Estilo.Tipo.INFO);
        }
    }

    private String formatearAsistencia(Double asistencia) {
        return asistencia == null
                ? "Sin datos"
                : String.format(LOCALE, "%.1f %%", asistencia);
    }

    private String formatearPromedio(Double promedio) {
        return promedio == null
                ? "Sin notas"
                : String.format(LOCALE, "%.2f", promedio);
    }
}

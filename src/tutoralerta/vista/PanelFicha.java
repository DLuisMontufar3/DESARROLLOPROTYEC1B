/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package tutoralerta.vista;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import tutoralerta.modelo.Estudiante;
import tutoralerta.modelo.Evaluacion;
import tutoralerta.modelo.FichaEstudiante;
import tutoralerta.modelo.Nota;
import tutoralerta.modelo.RegistroAsistencia;
import tutoralerta.servicio.AsistenciaServicio;
import tutoralerta.servicio.EstudianteServicio;
import tutoralerta.servicio.FichaServicio;
import tutoralerta.servicio.NotaServicio;

/**
 * HU-B4: consulta de la ficha académica de cada estudiante.
 */
public class PanelFicha extends JPanel {

    private final EstudianteServicio estudianteServicio;
    private final NotaServicio notaServicio;
    private final AsistenciaServicio asistenciaServicio;
    private final FichaServicio fichaServicio;

    private final JComboBox<Estudiante> comboEstudiantes =
            new JComboBox<>();

    private final JLabel lblCedula =
            new JLabel("Seleccione un estudiante");

    private final JLabel lblPromedio =
            new JLabel("Sin notas");

    private final JLabel lblAsistencia =
            new JLabel("Sin datos");

    private final JLabel lblFaltas =
            new JLabel("0");

    private final JLabel estado =
            Estilo.etiquetaEstado();

    private final DefaultTableModel modeloNotas =
            new DefaultTableModel(
                    new String[]{"Evaluación", "Fecha", "Calificación"}, 0) {
                @Override
                public boolean isCellEditable(int fila, int columna) {
                    return false;
                }
            };

    private final DefaultTableModel modeloFaltas =
            new DefaultTableModel(
                    new String[]{"Fecha de inasistencia"}, 0) {
                @Override
                public boolean isCellEditable(int fila, int columna) {
                    return false;
                }
            };

    private final JTable tablaNotas =
            Estilo.crearTabla(modeloNotas, null);

    private final JTable tablaFaltas =
            Estilo.crearTabla(modeloFaltas, null);

    public PanelFicha(Runnable alVolver) throws IOException {
        super(new BorderLayout());

        estudianteServicio = new EstudianteServicio();
        notaServicio = new NotaServicio();
        asistenciaServicio = new AsistenciaServicio();
        fichaServicio = new FichaServicio();

        construirPanel(alVolver);
        cargarEstudiantes();

        comboEstudiantes.addActionListener(e -> actualizarFicha());

        if (comboEstudiantes.getItemCount() > 0) {
            comboEstudiantes.setSelectedIndex(0);
            actualizarFicha();
        } else {
            limpiarFicha();
            Estilo.estado(
                    estado,
                    "No hay estudiantes registrados.",
                    Estilo.Tipo.ALERTA);
        }
    }

    private void construirPanel(Runnable alVolver) {
        setBackground(Estilo.FONDO);

        add(Estilo.encabezadoModulo(
                "Ficha académica",
                "Consultar notas, promedio y asistencia del estudiante",
                new java.awt.Color(99, 102, 241),
                alVolver), BorderLayout.NORTH);

        JPanel contenido = new JPanel(new BorderLayout(0, 14));
        contenido.setOpaque(false);
        contenido.setBorder(
                BorderFactory.createEmptyBorder(18, 24, 20, 24));

        JPanel seleccion = Estilo.tarjeta();
        seleccion.setLayout(new BorderLayout(12, 8));

        JLabel etiqueta = Estilo.etiqueta("Seleccionar estudiante:");

        Estilo.estilizarCombo(comboEstudiantes);

        JPanel filaSeleccion = new JPanel(new BorderLayout(12, 0));
        filaSeleccion.setOpaque(false);
        filaSeleccion.add(etiqueta, BorderLayout.WEST);
        filaSeleccion.add(comboEstudiantes, BorderLayout.CENTER);

        seleccion.add(filaSeleccion, BorderLayout.CENTER);
        seleccion.add(lblCedula, BorderLayout.SOUTH);

        JPanel resumen = new JPanel(new GridLayout(1, 3, 14, 0));
        resumen.setOpaque(false);

        resumen.add(crearTarjetaResumen("Promedio", lblPromedio));
        resumen.add(crearTarjetaResumen("Asistencia", lblAsistencia));
        resumen.add(crearTarjetaResumen("Total de faltas", lblFaltas));

        JPanel parteSuperior = new JPanel(new BorderLayout(0, 12));
        parteSuperior.setOpaque(false);
        parteSuperior.add(seleccion, BorderLayout.NORTH);
        parteSuperior.add(resumen, BorderLayout.CENTER);

        JPanel panelNotas = Estilo.tarjeta();
        panelNotas.setLayout(new BorderLayout(0, 10));
        panelNotas.add(
                Estilo.etiqueta("Historial de calificaciones"),
                BorderLayout.NORTH);
        panelNotas.add(new JScrollPane(tablaNotas), BorderLayout.CENTER);

        JPanel panelFaltas = Estilo.tarjeta();
        panelFaltas.setLayout(new BorderLayout(0, 10));
        panelFaltas.add(
                Estilo.etiqueta("Historial de inasistencias"),
                BorderLayout.NORTH);
        panelFaltas.add(new JScrollPane(tablaFaltas), BorderLayout.CENTER);

        JPanel historiales = new JPanel(new GridLayout(1, 2, 14, 0));
        historiales.setOpaque(false);
        historiales.add(panelNotas);
        historiales.add(panelFaltas);

        JPanel centro = new JPanel(new BorderLayout(0, 14));
        centro.setOpaque(false);
        centro.add(parteSuperior, BorderLayout.NORTH);
        centro.add(historiales, BorderLayout.CENTER);

        contenido.add(centro, BorderLayout.CENTER);
        contenido.add(estado, BorderLayout.SOUTH);

        add(contenido, BorderLayout.CENTER);
    }

    private JPanel crearTarjetaResumen(
            String titulo, JLabel valor) {

        JPanel tarjeta = Estilo.tarjeta();
        tarjeta.setLayout(new GridLayout(2, 1, 0, 8));

        JLabel etiqueta = Estilo.etiqueta(titulo);
        valor.setFont(Estilo.FUENTE_TITULO);
        valor.setForeground(Estilo.AZUL_OSCURO);

        tarjeta.add(etiqueta);
        tarjeta.add(valor);

        return tarjeta;
    }

    private void cargarEstudiantes() {
        comboEstudiantes.removeAllItems();

        List<Estudiante> estudiantes =
                estudianteServicio.listarOrdenado();

        for (Estudiante estudiante : estudiantes) {
            comboEstudiantes.addItem(estudiante);
        }
    }

    private void actualizarFicha() {
        Estudiante estudiante =
                (Estudiante) comboEstudiantes.getSelectedItem();

        if (estudiante == null) {
            limpiarFicha();
            return;
        }

        try {
            String cedula = estudiante.getCedula();

            List<Nota> notas =
                    notaServicio.obtenerNotasEstudiante(cedula);

            List<RegistroAsistencia> asistencias =
                    asistenciaServicio.obtenerRegistrosEstudiante(cedula);

            FichaEstudiante ficha =
                    fichaServicio.obtenerFicha(cedula);

            lblCedula.setText(
                    "Cédula: " + cedula
                    + "     |     Correo: " + estudiante.getCorreo());

            cargarTablaNotas(notas);
            cargarTablaFaltas(ficha);

            List<Double> valores = new java.util.ArrayList<>();

            for (BigDecimal nota : ficha.getNotas()) {
                valores.add(nota.doubleValue());
            }

            lblPromedio.setText(
                    fichaServicio.calcularPromedio(valores));

            int presentes = 0;

            for (RegistroAsistencia registro : asistencias) {
                if (registro.isPresente()) {
                    presentes++;
                }
            }

            lblAsistencia.setText(
                    fichaServicio.calcularPorcentajeAsistencia(
                            presentes, asistencias.size()));

            lblFaltas.setText(
                    String.valueOf(ficha.getFechasFaltas().size()));

            Estilo.estado(
                    estado,
                    "Ficha académica cargada correctamente.",
                    Estilo.Tipo.EXITO);

        } catch (IOException | IllegalArgumentException ex) {
            limpiarFicha();
            Estilo.estado(
                    estado,
                    "No se pudo cargar la ficha: " + ex.getMessage(),
                    Estilo.Tipo.ERROR);
        }
    }

    private void cargarTablaNotas(List<Nota> notas) {
        modeloNotas.setRowCount(0);

        Map<Integer, Evaluacion> evaluaciones = new HashMap<>();

        for (Evaluacion evaluacion : notaServicio.listarEvaluaciones()) {
            evaluaciones.put(evaluacion.getId(), evaluacion);
        }

        for (Nota nota : notas) {
            Evaluacion evaluacion =
                    evaluaciones.get(nota.getIdEvaluacion());

            String nombre = evaluacion == null
                    ? "Evaluación"
                    : evaluacion.getNombre();

            String fecha = evaluacion == null
                    ? "Sin fecha"
                    : evaluacion.getFecha();

            modeloNotas.addRow(new Object[]{
                nombre,
                fecha,
                nota.getValor().toPlainString()
            });
        }

        if (notas.isEmpty()) {
            modeloNotas.addRow(new Object[]{
                "Sin notas", "-", "-"
            });
        }
    }

    private void cargarTablaFaltas(FichaEstudiante ficha) {
        modeloFaltas.setRowCount(0);

        for (String fecha : ficha.getFechasFaltas()) {
            modeloFaltas.addRow(new Object[]{fecha});
        }

        if (ficha.getFechasFaltas().isEmpty()) {
            modeloFaltas.addRow(new Object[]{
                "Sin faltas registradas"
            });
        }
    }

    private void limpiarFicha() {
        lblCedula.setText("Seleccione un estudiante");
        lblPromedio.setText("Sin notas");
        lblAsistencia.setText("Sin datos");
        lblFaltas.setText("0");

        modeloNotas.setRowCount(0);
        modeloFaltas.setRowCount(0);
    }
}

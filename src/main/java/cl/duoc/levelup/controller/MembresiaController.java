package cl.duoc.levelup.controller;

import cl.duoc.levelup.model.Membresia;
import cl.duoc.levelup.model.MembresiaBasica;
import cl.duoc.levelup.model.MembresiaPremium;
import cl.duoc.levelup.model.Socio;
import cl.duoc.levelup.repository.MembresiaRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.ArrayList;

public class MembresiaController {
    @FXML
    private ComboBox<String> comboBoxFiltroTipo;
    @FXML
    private TextField textFieldBuscar;
    @FXML
    private Button buttonLimpiar;
    @FXML
    private CheckBox checkBoxEntrenadorPersonal;
    @FXML
    private Label labelMensaje;
    @FXML
    private Label labelNombre;
    @FXML
    private Label labelRut;
    @FXML
    private Label labelTelefono;
    @FXML
    private Label labelApellido;
    @FXML
    private TextField textFieldRut;
    @FXML
    private TextField textFieldNombre;
    @FXML
    private TextField textFieldTelefono;
    @FXML
    private TextField textFieldApellido;
    @FXML
    private Label labelCodigo;
    @FXML
    private Label labelDuracion;
    @FXML
    private Label labelTipoPlan;
    @FXML
    private Label labelHorario;
    @FXML
    private Label labelEntrenadorPersonal;
    @FXML
    private Label labelFechaInicio;
    @FXML
    private Label labelEstado;
    @FXML
    private Label labelDiasAsistenciaSemana;
    @FXML
    private Label labelClasesGrupalesSemana;
    @FXML
    private TextField textFieldCodigo;
    @FXML
    private DatePicker datePickerFechaInicio;
    @FXML
    private ComboBox<String> comboBoxTipoPlan;
    @FXML
    private Spinner<Integer> spinnerDuracion;
    @FXML
    private ComboBox<String> comboBoxHorario;
    @FXML
    private ComboBox<String> comboBoxEstado;
    @FXML
    private TextField textFieldDiasAsistencia;
    @FXML
    private TextField textFieldClasesGrupales;
    @FXML
    private Button buttonAgendar;
    @FXML
    private Button buttonEliminar;
    @FXML
    private Button buttonModificar;
    @FXML
    private Button buttonBuscar;
    @FXML
    private TableColumn<Membresia, String> tableColumnCostoTotal;
    @FXML
    private TableColumn<Membresia, String> tableColumnRut;
    @FXML
    private TableColumn<Membresia, String> tableColumnTelefono;
    @FXML
    private TableColumn<Membresia, String> tableColumnClasesGrupales;
    @FXML
    private TableColumn<Membresia, String> tableColumnEntrenador;
    @FXML
    private TableColumn<Membresia, String> tableColumnDiasAsistencia;
    @FXML
    private TableView<Membresia> tableViewmembresias;
    @FXML
    private TableColumn<Membresia, String> tableColumnCodigo;
    @FXML
    private TableColumn<Membresia, String> tableColumnTipo;
    @FXML
    private TableColumn<Membresia, Integer> tableColumnMeses;
    @FXML
    private TableColumn<Membresia, String> tableColumnEstado;
    @FXML
    private TableColumn<Membresia, LocalDate> tableColumnFechaInicio;
    @FXML
    private TableColumn<Membresia, String> tableColumnNombre;
    @FXML
    private TableColumn<Membresia, String> tableColumnApellido;
    @FXML
    private TableColumn<Membresia, String> tableColumnHorario;
    @FXML
    private TableColumn<Membresia, Double> tableColumnValorBase;
    @FXML
    private Button buttonListarTodo;

    private final MembresiaRepository repositorio = new MembresiaRepository();

    // membresias guarda TODAS; listaVisible es la que muestra la tabla (ya filtrada)
    private final ObservableList<Membresia> membresias = FXCollections.observableArrayList();
    private final ObservableList<Membresia> listaVisible = FXCollections.observableArrayList();



    @FXML
    private void initialize() {
        spinnerDuracion.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 12, 1));//Cantidad de elementos asigados al spinmer
        comboBoxTipoPlan.getItems().addAll("BASICA", "PREMIUM");
        comboBoxEstado.getItems().addAll("Pendiente", "Activa", "Vencida");
        comboBoxHorario.getItems().addAll("Mañana", "Tarde", "Noche");

        comboBoxFiltroTipo.getItems().addAll("Todos", "BASICA", "PREMIUM");
        comboBoxFiltroTipo.setValue("Todos");

        deshabilitarCamposEspeciales();
        buttonModificar.setDisable(true);

        comboBoxTipoPlan.setOnAction(event -> {
            String tipo = comboBoxTipoPlan.getValue();
            textFieldDiasAsistencia.clear();
            comboBoxHorario.setValue(null);
            textFieldClasesGrupales.clear();
            checkBoxEntrenadorPersonal.setSelected(false);
            if ("BASICA".equals(tipo)) {
                habilitarCampos(true);
            } else if ("PREMIUM".equals(tipo)) {
                habilitarCampos(false);
            } else {
                deshabilitarCamposEspeciales();
            }
        });
        cargarColumasDeTabla();
        tableViewmembresias.setItems(listaVisible);
        cargarTabla();
    }

    // Se ejecuta al hacer clic en la tabla
    @FXML
    protected void seleccionarMembresia() {
        Membresia m = tableViewmembresias.getSelectionModel().getSelectedItem();
        if (m != null) {
            cargarFormulario(m);
        }
    }

    @FXML
    protected void filtrar() {
        aplicarFiltro();
    }

    @FXML
    public void mostrarMensaje(String mensaje) {
        if (labelMensaje != null) {
            labelMensaje.setText(mensaje);
        }
    }

    @FXML
    public void limpiarFormulario() {
        textFieldRut.clear();
        textFieldNombre.clear();
        textFieldApellido.clear();
        textFieldTelefono.clear();

        textFieldCodigo.clear();
        datePickerFechaInicio.setValue(null);
        comboBoxTipoPlan.getSelectionModel().clearSelection();
        spinnerDuracion.getValueFactory().setValue(1);
        comboBoxEstado.getSelectionModel().clearSelection();

        textFieldDiasAsistencia.clear();
        comboBoxHorario.getSelectionModel().clearSelection();
        textFieldClasesGrupales.clear();
        checkBoxEntrenadorPersonal.setSelected(false);
        textFieldCodigo.setDisable(false);
        textFieldRut.setDisable(false);

        deshabilitarCamposEspeciales();
        buttonAgendar.setDisable(false);
        buttonModificar.setDisable(true);
        tableViewmembresias.getSelectionModel().clearSelection();
        labelMensaje.setText("");
        textFieldRut.requestFocus(); //Este comando sirve para que el usuario pueda escribir ahí en el texfield de rut sin hacer clic.
    }


    @FXML
    public void cargarColumasDeTabla() {
        // Cada columna busca el getter en Membresia (o en su hija Básica/Premium)
        tableColumnCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        tableColumnTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        tableColumnFechaInicio.setCellValueFactory(new PropertyValueFactory<>("fechaInicio"));
        tableColumnMeses.setCellValueFactory(new PropertyValueFactory<>("duracionMeses"));
        tableColumnValorBase.setCellValueFactory(new PropertyValueFactory<>("valorBase"));
        tableColumnEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        tableColumnDiasAsistencia.setCellValueFactory(new PropertyValueFactory<>("dias"));
        tableColumnHorario.setCellValueFactory(new PropertyValueFactory<>("horario"));
        tableColumnEntrenador.setCellValueFactory(new PropertyValueFactory<>("entrenador"));
        tableColumnClasesGrupales.setCellValueFactory(new PropertyValueFactory<>("clases"));
        tableColumnCostoTotal.setCellValueFactory(new PropertyValueFactory<>("costoTotal"));
        tableColumnRut.setCellValueFactory(new PropertyValueFactory<>("rut"));
        tableColumnNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        tableColumnApellido.setCellValueFactory(new PropertyValueFactory<>("apellido"));
        tableColumnTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));
    }
    public void cargarTabla(){
        try {
            membresias.setAll(repositorio.obtenerMembresias());
            aplicarFiltro();
            mostrarMensaje("Total de membresías: " + membresias.size());
        } catch (Exception ex) {
            mostrarMensaje(ex.getMessage());
        }
    }


    // Deja en listaVisible solo las membresías que cumplen el tipo Y el texto
    private void aplicarFiltro() {
        String tipo = comboBoxFiltroTipo.getValue();
        String texto = textFieldBuscar.getText().trim().toLowerCase();

        listaVisible.clear();
        for (Membresia m : membresias) {
            boolean coincideTipo = false;
            if (tipo == null || tipo.equals("Todos") || tipo.equals(m.getTipo())) {
                coincideTipo = true;
            }

            boolean coincideTexto = false;
            if (texto.isEmpty()) {
                coincideTexto = true;
            } else if (m.getCodigo().toLowerCase().contains(texto)) { //true si el dato incluye lo escrito, en cualquier posición.
                coincideTexto = true;
            } else if (m.getRut().toLowerCase().contains(texto)) {
                coincideTexto = true;
            } else if (m.getNombre().toLowerCase().contains(texto)) {
                coincideTexto = true;
            } else if (m.getApellido().toLowerCase().contains(texto)) {
                coincideTexto = true;
            }

            if (coincideTipo && coincideTexto) {
                listaVisible.add(m);
            }
        }
    }


    //-------------CRUD-------------------
    @FXML
    public void agendarMembresia() {
        try {
            if (!validarCampos()) {
                return;
            }

            Membresia m = crearMembresia();
            Socio socio = crearSocio();

            boolean resp = repositorio.agregarMembresia(m, socio);
            if (resp) {
                limpiarFormulario();
                cargarTabla();
                mostrarMensaje("MEMBRESÍA AGENDADA");
            } else {
                mostrarMensaje("MEMBRESÍA NO AGENDADA: ya existe el código " + m.getCodigo());
            }
        } catch (NumberFormatException e) {
            mostrarMensaje("Ingrese valores numéricos válidos");
        } catch (Exception ex) {
            mostrarMensaje(ex.getMessage());
        }
    }


    @FXML
    public void modificarMembresia() {
        try {
            if (tableViewmembresias.getSelectionModel().getSelectedItem() == null) {
                mostrarMensaje("Seleccione una membresía de la tabla");
                return;
            }
            if (!validarCampos()) {
                return;
            }

            Membresia m = crearMembresia();
            Socio socio = crearSocio();

            boolean resp = repositorio.actualizarMembresia(m, socio);
            if (resp) {
                limpiarFormulario();
                cargarTabla();
                mostrarMensaje("MEMBRESÍA MODIFICADA");
            } else {
                mostrarMensaje("MEMBRESÍA NO MODIFICADA: no existe el código " + m.getCodigo());
            }
        } catch (NumberFormatException e) {
            mostrarMensaje("Ingrese valores numéricos válidos");
        } catch (Exception ex) {
            mostrarMensaje(ex.getMessage());
        }

    }

    @FXML
    public void eliminarMembresia() {
        try {
            Membresia seleccionada = tableViewmembresias.getSelectionModel().getSelectedItem();
            if (seleccionada == null) {
                mostrarMensaje("Seleccione una membresía de la tabla para eliminar");
                return;
            }

            boolean resp = repositorio.eliminarMembresia(seleccionada.getCodigo());
            if (resp) {
                limpiarFormulario();
                cargarTabla();
                mostrarMensaje("MEMBRESÍA ELIMINADA");
            } else {
                mostrarMensaje("MEMBRESÍA NO ELIMINADA");
            }
        } catch (Exception ex) {
            mostrarMensaje(ex.getMessage());
        }
    }



    @FXML
    public void buscarMembresia() {
        String codigo = textFieldCodigo.getText().trim();
        if (codigo.isBlank()) {
            labelMensaje.setText("Ingrese un código para buscar");
            return;
        }
        try {
            cargarTabla();
            Membresia encontrada = null;
            for (Membresia m : membresias) {
                if (m.getCodigo().equalsIgnoreCase(codigo)) {
                    encontrada = m;
                }
            }
            if (encontrada == null) {
                mostrarMensaje("MEMBRESÍA NO EXISTE");
                return;
            }
            comboBoxFiltroTipo.setValue("Todos");
            textFieldBuscar.clear();
            aplicarFiltro();
            tableViewmembresias.getSelectionModel().select(encontrada); //Select para marcar la membresia encontrada
            tableViewmembresias.scrollTo(encontrada); //Este comando sirve para que la tabla se desplace hasta la membresia encontrada en caso de que haya un lista larga.
            cargarFormulario(encontrada);
        } catch (Exception ex) {
            mostrarMensaje(ex.getMessage());
        }
    }

    @FXML
    protected void listarTodo() {
        comboBoxFiltroTipo.setValue("Todos");
        textFieldBuscar.clear();
        cargarTabla();
    }


    @FXML
    protected void limpiar() {
        limpiarFormulario();
    }


    //---------Metodos auxiliares----------------
    @FXML
    private boolean validarCampos() {
        if (textFieldRut.getText().isBlank()) {
            labelMensaje.setText("Ingrese el RUT.");
            return false;
        }
        if (textFieldNombre.getText().isBlank()) {
            labelMensaje.setText("Ingrese el nombre.");
            return false;
        }
        if (textFieldApellido.getText().isBlank()) {
            labelMensaje.setText("Ingrese el apellido.");
            return false;
        }
        if (textFieldTelefono.getText().isBlank()) {
            labelMensaje.setText("Ingrese el teléfono.");
            return false;
        }
        if (textFieldCodigo.getText().isBlank()) {
            labelMensaje.setText("Ingrese el código de la membresía.");
            return false;
        }
        if (datePickerFechaInicio.getValue() == null) {
            labelMensaje.setText("Seleccione la fecha de inicio.");
            return false;
        }
        if (comboBoxTipoPlan.getValue() == null) {
            labelMensaje.setText("Seleccione el tipo de plan.");
            return false;
        }
        if (comboBoxEstado.getValue() == null) {
            labelMensaje.setText("Seleccione el estado.");
            return false;
        }
        if ("BASICA".equals(comboBoxTipoPlan.getValue())) {
            if (textFieldDiasAsistencia.getText().isBlank()) {
                labelMensaje.setText("Ingrese los días de asistencia por semana.");
                return false;
            }
            if (comboBoxHorario.getValue() == null) {
                labelMensaje.setText("Seleccione el horario de acceso.");
                return false;
            }
        } else if ("PREMIUM".equals(comboBoxTipoPlan.getValue())) {
            if (textFieldClasesGrupales.getText().isBlank()) {
                labelMensaje.setText("Ingrese las clases grupales por semana.");
                return false;
            }
        }
        return true;
    }


    @FXML
    private Socio crearSocio() {
        int rut = Integer.parseInt(textFieldRut.getText().trim());
        String nombre = textFieldNombre.getText().trim();
        String apellido = textFieldApellido.getText().trim();
        int telefono = Integer.parseInt(textFieldTelefono.getText().trim());
        return new Socio(rut, nombre, apellido, telefono, new ArrayList<>());
    }

    @FXML
    private Membresia crearMembresia() {
        String tipo = comboBoxTipoPlan.getValue();
        if (tipo == null || tipo.isEmpty()) {
            throw new IllegalArgumentException("Debe seleccionar el tipo de plan.");
        }
        String codigo = textFieldCodigo.getText().trim();
        LocalDate fechaInicio = datePickerFechaInicio.getValue();
        int meses = spinnerDuracion.getValue();
        String estado = comboBoxEstado.getValue();

        if ("BASICA".equals(tipo)) {
            int dias = Integer.parseInt(textFieldDiasAsistencia.getText().trim());
            String horario = comboBoxHorario.getValue();
            return new MembresiaBasica(codigo, fechaInicio, meses, 20000.0, estado, dias, horario);
        } else {
            int clases = Integer.parseInt(textFieldClasesGrupales.getText().trim());
            boolean entrenador = checkBoxEntrenadorPersonal.isSelected();
            return new MembresiaPremium(codigo, fechaInicio, meses, 35000.0, estado, entrenador, clases);

        }
    }

    @FXML
    private void cargarFormulario(Membresia m) {
        textFieldCodigo.setText(m.getCodigo());
        datePickerFechaInicio.setValue(m.getFechaInicio());
        spinnerDuracion.getValueFactory().setValue(m.getDuracionMeses());
        comboBoxEstado.setValue(m.getEstado());

        Socio dueno = m.getSocio();
        if (dueno != null) {
            textFieldRut.setText(dueno.getRut() + "");
            textFieldNombre.setText(dueno.getNombre());
            textFieldApellido.setText(dueno.getApellido());
            textFieldTelefono.setText(dueno.getTelefono() + "");
        }

        if (m instanceof MembresiaBasica b) {
            comboBoxTipoPlan.setValue("BASICA");
            textFieldDiasAsistencia.setText(b.getDiasAsistencia() + "");
            comboBoxHorario.setValue(b.getHorarioAcceso());
        } else if (m instanceof MembresiaPremium p) {
            comboBoxTipoPlan.setValue("PREMIUM");
            textFieldClasesGrupales.setText(p.getClasesGrupales() + "");
            checkBoxEntrenadorPersonal.setSelected(p.isEntrenadorPersonal());
        }

        textFieldCodigo.setDisable(true);
        textFieldRut.setDisable(true);
        buttonAgendar.setDisable(true);
        buttonModificar.setDisable(false);

    }

    @FXML
    public void habilitarCampos(boolean esBasica) {
        textFieldDiasAsistencia.setDisable(!esBasica);
        comboBoxHorario.setDisable(!esBasica);
        textFieldClasesGrupales.setDisable(esBasica);
        checkBoxEntrenadorPersonal.setDisable(esBasica);
    }

    @FXML
    private void deshabilitarCamposEspeciales() {
        textFieldDiasAsistencia.setDisable(true);
        comboBoxHorario.setDisable(true);
        textFieldClasesGrupales.setDisable(true);
        checkBoxEntrenadorPersonal.setDisable(true);
    }


}

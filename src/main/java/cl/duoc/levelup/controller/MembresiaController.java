package cl.duoc.levelup.controller;

import cl.duoc.levelup.model.Membresia;
import cl.duoc.levelup.model.MembresiaBasica;
import cl.duoc.levelup.model.MembresiaPremium;
import cl.duoc.levelup.model.Socio;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.ArrayList;

public class MembresiaController {
    @FXML  private Label labelMensaje;
    @FXML  private Label labelNombre;
    @FXML  private Label labelRut;
    @FXML  private Label labelTelefono;
    @FXML  private Label labelApellido;
    @FXML  private TextField textFieldRut;
    @FXML  private TextField textFieldNombre;
    @FXML  private TextField textFieldTelefono;
    @FXML  private TextField textFieldApellido;
    @FXML  private Label labelCodigo;
    @FXML  private Label labelDuracion;
    @FXML  private Label labelTipoPlan;
    @FXML  private Label labelHorario;
    @FXML  private Label labelEntrenadorPersonal;
    @FXML  private Label labelFechaInicio;
    @FXML  private Label labelEstado;
    @FXML  private Label labelDiasAsistenciaSemana;
    @FXML  private Label labelClasesGrupalesSemana;
    @FXML  private TextField textFieldCodigo;
    @FXML  private DatePicker datePickerFechaInicio;
    @FXML  private ComboBox<String> comboBoxTipoPlan;
    @FXML  private Spinner<Integer> spinnerDuracion;
    @FXML  private ComboBox<String> comboBoxHorario;
    @FXML  private ComboBox<Boolean> comboBoxEntrenadorPersonal;
    @FXML  private ComboBox<String> comboBoxEstado;
    @FXML  private TextField textFieldDiasAsistencia;
    @FXML  private TextField textFieldClasesGrupales;
    @FXML  private Button buttonAgendar;
    @FXML  private Button buttonEliminar;
    @FXML  private Button buttonModificar;
    @FXML  private Button buttonBuscar;
    @FXML  private TableView<Membresia> tableViewmembresias;
    @FXML  private TableColumn<Membresia,String> tableColumnCodigo;
    @FXML  private TableColumn<Membresia,String> tableColumnTipo;
    @FXML  private TableColumn<Membresia,Integer> tableColumnMeses;
    @FXML  private TableColumn<Membresia,String> tableColumnEstado;
    @FXML  private TableColumn<Membresia,Double> tableColumnCostoTotal;
    @FXML  private TableColumn<Membresia,LocalDate> tableColumnFechaInicio;
    @FXML  private Button buttonListarTodo;



    private void initialize(){
        spinnerDuracion.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1,12,1));
        comboBoxTipoPlan.getItems().addAll("BASICA","PREMIUM");
        comboBoxEstado.getItems().addAll("ACTIVA","PENDIENTE","VENCIDA");
        comboBoxHorario.getItems().addAll("MAÑANA","TARDE","NOCHE");
        comboBoxEntrenadorPersonal.getItems().addAll(true,false);

        if (buttonModificar !=null){
            buttonModificar.setDisable(true);
        }
        habilitarCamposPorPlan(null);

        comboBoxTipoPlan.setOnAction(event -> {
            String tipo = comboBoxTipoPlan.getValue();
            textFieldDiasAsistencia.clear();
            comboBoxHorario.getSelectionModel().clearSelection();
            textFieldClasesGrupales.clear();
            comboBoxEntrenadorPersonal.getSelectionModel().clearSelection();
            habilitarCamposPorPlan(tipo);

        });
        cargarTabla();
    }

    public void habilitarCamposPorPlan(String tipo){
        boolean esBasica = "BASICA".equals(tipo);
        boolean esPremium = "PREMIUM".equals(tipo);

        textFieldDiasAsistencia.setDisable(!esBasica);
        comboBoxHorario.setDisable(!esBasica);
        textFieldClasesGrupales.setDisable(!esPremium);
        comboBoxEntrenadorPersonal.setDisable(!esPremium);

    }

    public void mostrarMensaje(String mensaje){
        if(labelMensaje !=null){
            labelMensaje.setText(mensaje);
        }
    }

    public void limpiar(){
        textFieldCodigo.clear();
        datePickerFechaInicio.setValue(null);
        if (spinnerDuracion.getValueFactory() != null){
            spinnerDuracion.getValueFactory().setValue(1);
        }
        comboBoxTipoPlan.getSelectionModel().clearSelection();
        comboBoxEstado.getSelectionModel().clearSelection();
        textFieldDiasAsistencia.clear();
        comboBoxHorario.getSelectionModel().clearSelection();
        textFieldClasesGrupales.clear();
        comboBoxEntrenadorPersonal.getSelectionModel().clearSelection();

        habilitarCamposPorPlan(null);
        tableViewmembresias.getSelectionModel().clearSelection();

        if (buttonAgendar !=null) buttonAgendar.setDisable(false);
        if (buttonModificar !=null) buttonModificar.setDisable(false);

        mostrarMensaje("");
    }

    public void cargarTabla(){
        tableColumnCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        tableColumnTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        tableColumnMeses.setCellValueFactory(new PropertyValueFactory<>("duracionMeses"));
        tableColumnEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        tableColumnFechaInicio.setCellValueFactory(new PropertyValueFactory<>("fechaInicio"));
        tableColumnCostoTotal.setCellValueFactory(new PropertyValueFactory<>("costoTotal"));

        ArrayList<Membresia>lista;
        boolean aplicarDescuento = false;

        if(!textFieldRut.getText().isBlank()){
            int rut = Integer.parseInt(textFieldRut.getText().trim());

        }

        ObservableList<Membresia>data = FXCollections.observableArrayList(membresias);
        tableViewmembresias.setItems(data);

    }

    private Socio crearSocio(){
        int rut = Integer.parseInt(textFieldRut.getText().trim());
        String nombre = textFieldNombre.getText().trim();
        String apellido = textFieldApellido.getText().trim();
        int telefono = Integer.parseInt(textFieldTelefono.getText().trim());
        return new Socio(rut,nombre,apellido,telefono, new ArrayList<>());
    }

    private Membresia crearMembresia() {
        String tipo = comboBoxTipoPlan.getValue();
        if (tipo == null || tipo.isEmpty()) {
            throw new IllegalArgumentException("Debe seleccionar el tipo de plan.");
        }
        String codigo = textFieldCodigo.getText().trim();
        LocalDate fechaInicio = datePickerFechaInicio.getValue();
        int meses = spinnerDuracion.getValue();
        String estado = comboBoxEstado.getValue();

        if("BASICA".equals(tipo)){
            int dias = Integer.parseInt(textFieldDiasAsistencia.getText().trim());
            String horario = comboBoxHorario.getValue();
            return new MembresiaBasica(codigo,fechaInicio,meses,estado,dias,horario);
        }else{
            int clases = Integer.parseInt(textFieldClasesGrupales.getText().trim());
            Boolean entrenador = comboBoxEntrenadorPersonal.getValue();
            if(entrenador==null){
                throw new IllegalArgumentException("Debe seleccionar si incluye entrenador personal.");

            }
            return new MembresiaPremium(codigo,fechaInicio,meses,estado,clases,entrenador);
        }
    }

    ArrayList<Membresia>membresias = new ArrayList<>();

    public void agendarMembresia(ActionEvent actionEvent) {
    }

    public void modificarMembresia(ActionEvent actionEvent) {
    }

    public void buscarMembresia(ActionEvent actionEvent) {
    }

    public void eliminarMembresia(ActionEvent actionEvent) {
    }

    public void listarTodo(ActionEvent actionEvent) {
    }
}
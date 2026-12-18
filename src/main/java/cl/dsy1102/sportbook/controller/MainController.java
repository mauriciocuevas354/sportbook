package cl.dsy1102.sportbook.controller;

import cl.dsy1102.sportbook.dao.ReservaDAO;
import cl.dsy1102.sportbook.dao.ReservaDAOImpl;
import cl.dsy1102.sportbook.model.Reserva;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.time.LocalTime;

public class MainController {

    @FXML private TextField txtNombre;
    @FXML private TextField txtRut;
    @FXML private DatePicker dpFecha;
    @FXML private ComboBox<String> cmbHora;
    @FXML private ComboBox<String> cmbEspacio;
    @FXML private Spinner<Integer> spnHoras;
    @FXML private Label lblTotal;

    @FXML private TableView<Reserva> tblReservas;
    @FXML private TableColumn<Reserva, Integer> colId;
    @FXML private TableColumn<Reserva, String> colCliente;
    @FXML private TableColumn<Reserva, String> colRut;
    @FXML private TableColumn<Reserva, LocalDate> colFecha;
    @FXML private TableColumn<Reserva, LocalTime> colHora;
    @FXML private TableColumn<Reserva, Integer> colHoras;
    @FXML private TableColumn<Reserva, Integer> colTotal;
    @FXML private TableColumn<Reserva, String> colEstado;

    private final ReservaDAO reservaDAO = new ReservaDAOImpl();
    private final ObservableList<Reserva> listaReservas = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // Configurar ComboBoxes
        cmbHora.setItems(FXCollections.observableArrayList(
                "09:00", "10:00", "11:00", "12:00", "14:00", "15:00", "16:00", "17:00", "18:00", "19:00", "20:00", "21:00"
        ));
        cmbHora.getSelectionModel().select("18:00");

        cmbEspacio.setItems(FXCollections.observableArrayList(
                "1 - Cancha Fútbol 7 - Norte ($25.000/h)",
                "2 - Cancha Fútbol 11 - Central ($45.000/h)",
                "3 - Cancha Tenis 1 - Arcilla ($15.000/h)",
                "4 - Cancha Tenis 2 - Rápida ($18.000/h)"
        ));
        cmbEspacio.getSelectionModel().selectFirst();

        // Configurar Spinner de horas (1 a 4 horas)
        spnHoras.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 4, 1));
        dpFecha.setValue(LocalDate.now());

        // Calcular total automáticamente cuando cambie la cancha o las horas
        cmbEspacio.valueProperty().addListener((obs, oldVal, newVal) -> calcularTotal());
        spnHoras.valueProperty().addListener((obs, oldVal, newVal) -> calcularTotal());
        calcularTotal();

        // Configurar columnas de la tabla
        colId.setCellValueFactory(new PropertyValueFactory<>("idReserva"));
        colCliente.setCellValueFactory(new PropertyValueFactory<>("nombreCliente"));
        colRut.setCellValueFactory(new PropertyValueFactory<>("rutCliente"));
        colFecha.setCellValueFactory(new PropertyValueFactory<>("fecha"));
        colHora.setCellValueFactory(new PropertyValueFactory<>("horaInicio"));
        colHoras.setCellValueFactory(new PropertyValueFactory<>("horasDuracion"));
        colTotal.setCellValueFactory(new PropertyValueFactory<>("totalPagar"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        tblReservas.setItems(listaReservas);
        cargarReservas();
    }

    private int obtenerIdEspacioSeleccionado() {
        String sel = cmbEspacio.getValue();
        if (sel == null) return 1;
        return Integer.parseInt(sel.split(" - ")[0]);
    }

    private int obtenerPrecioHoraSeleccionado() {
        return switch (obtenerIdEspacioSeleccionado()) {
            case 1 -> 25000;
            case 2 -> 45000;
            case 3 -> 15000;
            case 4 -> 18000;
            default -> 20000;
        };
    }

    private void calcularTotal() {
        int total = obtenerPrecioHoraSeleccionado() * spnHoras.getValue();
        lblTotal.setText("Total a pagar: $" + total);
    }

    @FXML
    public void onGuardarReserva() {
        String nombre = txtNombre.getText().trim();
        String rut = txtRut.getText().trim();
        LocalDate fecha = dpFecha.getValue();
        String horaStr = cmbHora.getValue();

        if (nombre.isEmpty() || rut.isEmpty() || fecha == null || horaStr == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Campos incompletos", "Por favor completa todos los datos del cliente y la reserva.");
            return;
        }

        int horas = spnHoras.getValue();
        int total = obtenerPrecioHoraSeleccionado() * horas;
        int idEspacio = obtenerIdEspacioSeleccionado();
        LocalTime hora = LocalTime.parse(horaStr + ":00");

        Reserva nueva = new Reserva(nombre, rut, fecha, hora, horas, total, "CONFIRMADA", idEspacio);

        if (reservaDAO.crear(nueva)) {
            mostrarAlerta(Alert.AlertType.INFORMATION, "Reserva creada", "La reserva se guardó correctamente en MySQL.");
            txtNombre.clear();
            txtRut.clear();
            cargarReservas();
        } else {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo guardar la reserva. Revisa la conexión a MySQL.");
        }
    }

    @FXML
    public void onCancelarReserva() {
        Reserva sel = tblReservas.getSelectionModel().getSelectedItem();
        if (sel == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Sin selección", "Selecciona una reserva de la tabla para cancelarla.");
            return;
        }
        if (reservaDAO.actualizarEstado(sel.getIdReserva(), "CANCELADA")) {
            cargarReservas();
        }
    }

    @FXML
    public void onEliminarReserva() {
        Reserva sel = tblReservas.getSelectionModel().getSelectedItem();
        if (sel == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Sin selección", "Selecciona una reserva de la tabla para eliminarla.");
            return;
        }
        if (reservaDAO.eliminar(sel.getIdReserva())) {
            cargarReservas();
        }
    }

    @FXML
    public void cargarReservas() {
        listaReservas.setAll(reservaDAO.listarTodas());
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
package com.example.motorsur.controller;

import com.example.motorsur.model.Auto;
import com.example.motorsur.model.Camion;
import com.example.motorsur.model.Motocicleta;
import com.example.motorsur.model.Propietario;
import com.example.motorsur.model.Vehiculo;
import com.example.motorsur.service.VehiculoService;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;


public class MainController {

    private final VehiculoService service = new VehiculoService();

    private static final Locale LOCALE_CL = Locale.forLanguageTag("es-CL");

    // Nombres que se muestran en pantalla (el de Camión lleva tilde; en la base y en
    // getTipoVehiculo() es "Camion"). La conversión se hace solo en nombreVisible().
    private static final String AUTO = "Auto";
    private static final String CAMION = "Camión";
    private static final String MOTO = "Motocicleta";
    private static final String TODOS = "Todos";

    private static final String MSG_SOLO_NUMEROS = "Este campo solo admite números. Elimine las letras o símbolos.";

    @FXML private TextField txtRut;
    @FXML private TextField txtNombre;
    @FXML private TextField txtTelefono;

    @FXML private ComboBox<String> cbTipo;
    @FXML private TextField txtPatente;
    @FXML private TextField txtMarca;
    @FXML private TextField txtModelo;
    @FXML private TextField txtAnio;
    @FXML private TextField txtKilometraje;
    @FXML private ComboBox<String> cbEstado;
    @FXML private CheckBox chkPermiso;

    @FXML private TextField txtPuertas;
    @FXML private ComboBox<String> cbCombustible;
    @FXML private TextField txtCapacidad;
    @FXML private TextField txtEjes;
    @FXML private TextField txtCilindrada;
    @FXML private ComboBox<String> cbTipoUso;

    @FXML private Button btnRegistrar;
    @FXML private Button btnCancelar;

    @FXML private TextField txtBuscar;
    @FXML private ComboBox<String> cbFiltroTipo;
    @FXML private TableView<Vehiculo> tabla;
    @FXML private TableColumn<Vehiculo, String> colTipo;
    @FXML private TableColumn<Vehiculo, String> colPatente;
    @FXML private TableColumn<Vehiculo, String> colMarca;
    @FXML private TableColumn<Vehiculo, String> colModelo;
    @FXML private TableColumn<Vehiculo, String> colAnio;
    @FXML private TableColumn<Vehiculo, String> colKilometraje;
    @FXML private TableColumn<Vehiculo, String> colPropietario;
    @FXML private TableColumn<Vehiculo, String> colEstado;
    @FXML private TableColumn<Vehiculo, String> colPermiso;
    @FXML private TableColumn<Vehiculo, String> colCosto;

    @FXML private Label lblMensaje;

    private Vehiculo enEdicion;

    private final ObservableList<Vehiculo> vehiculos = FXCollections.observableArrayList();
    private FilteredList<Vehiculo> filtrados;


    private final Map<Integer, Double> costos = new HashMap<>();

    @FXML
    private void initialize() {
        cbTipo.setItems(FXCollections.observableArrayList(AUTO, CAMION, MOTO));
        cbTipo.valueProperty().addListener((obs, anterior, actual) -> actualizarCamposPorTipo());
        cbEstado.setItems(FXCollections.observableArrayList("Recibido", "En reparación", "Listo", "Entregado"));
        cbCombustible.setItems(FXCollections.observableArrayList("Bencina", "Diésel", "Eléctrico"));
        cbTipoUso.setItems(FXCollections.observableArrayList("Urbana", "Deportiva", "Todoterreno"));
        cbFiltroTipo.setItems(FXCollections.observableArrayList(TODOS, AUTO, CAMION, MOTO));
        cbFiltroTipo.setValue(TODOS);

        colTipo.setCellValueFactory(c -> new SimpleStringProperty(nombreVisible(c.getValue().getTipoVehiculo())));
        colPatente.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getPatente()));
        colMarca.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getMarca()));
        colModelo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getModelo()));
        colAnio.setCellValueFactory(c -> new SimpleStringProperty(String.valueOf(c.getValue().getAnioDeFabricacion())));
        colKilometraje.setCellValueFactory(c ->
                new SimpleStringProperty(String.format(LOCALE_CL, "%,d", c.getValue().getKilometraje())));
        colPropietario.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getPropietario().getNombreCompleto()));
        colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstado()));
        colPermiso.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().isPermisoVigente() ? "Sí" : "No"));
        colCosto.setCellValueFactory(c -> new SimpleStringProperty(formatearCosto(
                costos.getOrDefault(c.getValue().getId(), c.getValue().calcularCosto()))));
        tabla.setPlaceholder(new Label("No hay vehículos para mostrar."));

        // Búsqueda en tiempo real + filtro por tipo, a la vez: FilteredList -> SortedList -> tabla.
        filtrados = new FilteredList<>(vehiculos, v -> true);
        txtBuscar.textProperty().addListener((obs, anterior, actual) -> aplicarFiltro());
        cbFiltroTipo.valueProperty().addListener((obs, anterior, actual) -> aplicarFiltro());
        SortedList<Vehiculo> ordenados = new SortedList<>(filtrados);
        ordenados.comparatorProperty().bind(tabla.comparatorProperty());
        tabla.setItems(ordenados);

        // Al salir del campo RUT: si el propietario ya está registrado, se completan sus datos.
        txtRut.focusedProperty().addListener((obs, tenia, tiene) -> {
            if (!tiene) {
                completarPropietarioExistente();
            }
        });

        limpiarFormulario();
        cargarTabla();
    }

    // ---------------------------------------------------------------- acciones

    @FXML
    private void onRegistrar() {
        Vehiculo vehiculo;
        try {
            vehiculo = crearDesdeFormulario();
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
            return;
        }

        try {
            if (enEdicion == null) {
                service.registrarVehiculo(vehiculo);
                cargarTabla();
                limpiarFormulario();
                mostrarExito(describir(vehiculo) + " registrado correctamente.");
            } else {
                service.actualizarVehiculo(enEdicion.getId(), vehiculo);
                cargarTabla();
                limpiarFormulario();
                mostrarExito(describir(vehiculo) + " actualizado correctamente.");
            }
        } catch (IllegalArgumentException e) {
            // Validaciones de negocio (por ejemplo, patente duplicada).
            mostrarError(e.getMessage());
        } catch (SQLException e) {
            mostrarError("Error de base de datos: " + e.getMessage());
        }
    }

    @FXML
    private void onEditar() {
        Vehiculo seleccionado = tabla.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Seleccione un vehículo de la tabla para editar.");
            return;
        }
        enEdicion = seleccionado;

        Propietario propietario = seleccionado.getPropietario();
        txtRut.setText(propietario.getRut());
        txtNombre.setText(propietario.getNombreCompleto());
        txtTelefono.setText(propietario.getTelefono());

        cbTipo.setValue(nombreVisible(seleccionado.getTipoVehiculo()));
        cbTipo.setDisable(true);
        txtPatente.setText(seleccionado.getPatente());
        txtPatente.setDisable(true);          // la patente no se puede modificar
        txtMarca.setText(seleccionado.getMarca());
        txtModelo.setText(seleccionado.getModelo());
        txtAnio.setText(String.valueOf(seleccionado.getAnioDeFabricacion()));
        txtKilometraje.setText(String.valueOf(seleccionado.getKilometraje()));
        cbEstado.setValue(seleccionado.getEstado());
        cbEstado.setDisable(false);           // en la edición el estado se puede cambiar
        chkPermiso.setSelected(seleccionado.isPermisoVigente());

        if (seleccionado instanceof Auto auto) {
            txtPuertas.setText(String.valueOf(auto.getCantidadDePuertas()));
            cbCombustible.setValue(auto.getCombustible());
        } else if (seleccionado instanceof Camion camion) {
            txtCapacidad.setText(String.valueOf(camion.getCapacidadDeCarga()));
            txtEjes.setText(String.valueOf(camion.getCantidadDeEjes()));
        } else if (seleccionado instanceof Motocicleta moto) {
            txtCilindrada.setText(String.valueOf(moto.getCilindrada()));
            cbTipoUso.setValue(moto.getTipo());
        }

        btnRegistrar.setText("Guardar cambios");
        btnCancelar.setDisable(false);
        txtMarca.requestFocus();
        mostrarInfo("Editando " + describir(seleccionado) + ". Modifique los datos y presione Guardar cambios.");
    }

    @FXML
    private void onCancelar() {
        limpiarFormulario();
        mostrarInfo("Edición cancelada.");
    }

    @FXML
    private void onEliminar() {
        Vehiculo seleccionado = tabla.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Seleccione un vehículo de la tabla para eliminar.");
            return;
        }
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION,
                "¿Eliminar el vehículo " + describir(seleccionado) + "?", ButtonType.YES, ButtonType.NO);
        confirmacion.setHeaderText(null);
        confirmacion.setTitle("Confirmar eliminación");
        Optional<ButtonType> respuesta = confirmacion.showAndWait();
        if (respuesta.isEmpty() || respuesta.get() != ButtonType.YES) {
            return;
        }
        try {
            service.eliminar(seleccionado.getId());
            if (enEdicion != null && enEdicion.getId() == seleccionado.getId()) {
                limpiarFormulario();
            }
            cargarTabla();
            mostrarExito(describir(seleccionado) + " eliminado correctamente.");
        } catch (SQLException e) {
            mostrarError("Error de base de datos: " + e.getMessage());
        }
    }

    // ---------------------------------------------------------------- apoyo


    private void cargarTabla() {
        try {
            List<Vehiculo> lista = service.listar();
            costos.clear();
            for (Vehiculo v : lista) {
                costos.put(v.getId(), service.precioMantencion(v));
            }
            vehiculos.setAll(lista);
            tabla.refresh();
        } catch (SQLException e) {
            vehiculos.clear();
            mostrarError("No se pudo leer la información de la base de datos: " + e.getMessage());
        }
    }

    private void aplicarFiltro() {
        String texto = txtBuscar.getText() == null ? "" : txtBuscar.getText().trim().toLowerCase(LOCALE_CL);
        String tipo = cbFiltroTipo.getValue() == null ? TODOS : cbFiltroTipo.getValue();
        filtrados.setPredicate(v -> {
            boolean coincideTipo = TODOS.equals(tipo) || tipo.equals(nombreVisible(v.getTipoVehiculo()));
            boolean coincideTexto = texto.isEmpty()
                    || v.getPatente().toLowerCase(LOCALE_CL).contains(texto)
                    || v.getMarca().toLowerCase(LOCALE_CL).contains(texto)
                    || v.getModelo().toLowerCase(LOCALE_CL).contains(texto)
                    || v.getPropietario().getNombreCompleto().toLowerCase(LOCALE_CL).contains(texto)
                    || v.getPropietario().getRut().toLowerCase(LOCALE_CL).contains(texto);
            return coincideTipo && coincideTexto;
        });
    }

    private void completarPropietarioExistente() {
        if (enEdicion != null || txtRut.getText() == null || !txtRut.getText().trim().matches("[0-9]{7,8}-[0-9K]")) {
            return;
        }
        try {
            Propietario existente = service.buscarPropietario(txtRut.getText().trim());
            if (existente != null) {
                txtNombre.setText(existente.getNombreCompleto());
                txtTelefono.setText(existente.getTelefono());
            }
        } catch (SQLException e) {
            mostrarError("Error de base de datos: " + e.getMessage());
        }
    }

    private Vehiculo crearDesdeFormulario() {
        Propietario propietario = new Propietario(
                textoDe(txtRut), textoDe(txtNombre), textoDe(txtTelefono));

        String tipo = cbTipo.getValue();
        if (tipo == null) {
            throw new IllegalArgumentException("Seleccione el tipo de vehículo (Auto, Camión o Motocicleta).");
        }
        String patente = textoDe(txtPatente);
        String marca = textoDe(txtMarca);
        String modelo = textoDe(txtModelo);
        int anio = leerEntero(txtAnio.getText(), "Ingrese el año como número entero, entre 1980 y el año actual.");
        int kilometraje = leerEntero(txtKilometraje.getText(),
                "Ingrese el kilometraje como número entero igual o mayor que 0.");

        Vehiculo vehiculo;
        if (AUTO.equals(tipo)) {
            int puertas = leerEntero(txtPuertas.getText(), "Ingrese un número entero de puertas entre 2 y 5.");
            vehiculo = new Auto(patente, marca, modelo, anio, kilometraje, propietario, puertas,
                    cbCombustible.getValue());
        } else if (CAMION.equals(tipo)) {
            double capacidad = leerDecimal(txtCapacidad.getText(),
                    "Ingrese una capacidad de carga mayor que 0 y de hasta 45 toneladas.");
            int ejes = leerEntero(txtEjes.getText(), "Ingrese un número entero de ejes entre 2 y 6.");
            vehiculo = new Camion(patente, marca, modelo, anio, kilometraje, propietario, capacidad, ejes);
        } else {
            int cilindrada = leerEntero(txtCilindrada.getText(),
                    "Ingrese la cilindrada como número entero, entre 50 y 2.000 cc.");
            vehiculo = new Motocicleta(patente, marca, modelo, anio, kilometraje, propietario, cilindrada,
                    cbTipoUso.getValue());
        }

        vehiculo.setPermisoVigente(chkPermiso.isSelected());
        if (enEdicion != null) {
            vehiculo.setId(enEdicion.getId());
            vehiculo.setEstado(cbEstado.getValue());
        }
        return vehiculo;
    }

    private String textoDe(TextField campo) {
        return campo.getText() == null ? "" : campo.getText().trim();
    }


    private int leerEntero(String texto, String mensajeCampo) {
        String t = texto == null ? "" : texto.trim();
        if (t.isEmpty()) {
            throw new IllegalArgumentException(mensajeCampo);
        }
        if (t.matches("-?[0-9]+")) {
            try {
                return Integer.parseInt(t);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException(mensajeCampo);
            }
        }
        if (t.matches("-?[0-9]+[.,][0-9]+")) {
            throw new IllegalArgumentException(mensajeCampo);
        }
        throw new IllegalArgumentException(MSG_SOLO_NUMEROS);
    }

    private double leerDecimal(String texto, String mensajeCampo) {
        String t = texto == null ? "" : texto.trim();
        if (t.isEmpty()) {
            throw new IllegalArgumentException(mensajeCampo);
        }
        if (t.matches("-?[0-9]+([.,][0-9]+)?")) {
            return Double.parseDouble(t.replace(',', '.'));
        }
        throw new IllegalArgumentException(MSG_SOLO_NUMEROS);
    }


    private void actualizarCamposPorTipo() {
        boolean esAuto = AUTO.equals(cbTipo.getValue());
        boolean esCamion = CAMION.equals(cbTipo.getValue());
        boolean esMoto = MOTO.equals(cbTipo.getValue());
        txtPuertas.setDisable(!esAuto);
        cbCombustible.setDisable(!esAuto);
        txtCapacidad.setDisable(!esCamion);
        txtEjes.setDisable(!esCamion);
        txtCilindrada.setDisable(!esMoto);
        cbTipoUso.setDisable(!esMoto);
    }

    private void limpiarFormulario() {
        enEdicion = null;
        txtRut.clear();
        txtNombre.clear();
        txtTelefono.clear();
        cbTipo.setDisable(false);
        cbTipo.setValue(null);
        txtPatente.setDisable(false);
        txtPatente.clear();
        txtMarca.clear();
        txtModelo.clear();
        txtAnio.clear();
        txtKilometraje.clear();
        cbEstado.setValue("Recibido");   // todo vehículo nuevo entra como "Recibido"
        cbEstado.setDisable(true);
        chkPermiso.setSelected(false);
        txtPuertas.clear();
        cbCombustible.setValue(null);
        txtCapacidad.clear();
        txtEjes.clear();
        txtCilindrada.clear();
        cbTipoUso.setValue(null);
        btnRegistrar.setText("Registrar");
        btnCancelar.setDisable(true);
        actualizarCamposPorTipo();
        tabla.getSelectionModel().clearSelection();
    }


    private String nombreVisible(String tipoInterno) {
        return "Camion".equals(tipoInterno) ? CAMION : tipoInterno;
    }

    private String describir(Vehiculo v) {
        return v.getPatente() + " (" + nombreVisible(v.getTipoVehiculo()) + ")";
    }

    private String formatearCosto(double costo) {
        return String.format(LOCALE_CL, "$%,.0f", costo);
    }

    private void mostrarExito(String mensaje) {
        mostrarMensaje(mensaje, "#eef5ec", "#a9cfa1", "#1e4620");
    }

    private void mostrarInfo(String mensaje) {
        mostrarMensaje(mensaje, "#eef3f8", "#a8c1d9", "#1f3a56");
    }

    private void mostrarError(String mensaje) {
        mostrarMensaje(mensaje, "#fbeeee", "#e0a3a3", "#8a1f1f");
    }

    private void mostrarMensaje(String mensaje, String fondo, String borde, String texto) {
        lblMensaje.setStyle("-fx-padding: 8 10 8 10; -fx-background-color: " + fondo
                + "; -fx-border-color: " + borde + "; -fx-text-fill: " + texto + ";");
        lblMensaje.setText(mensaje);
    }
}

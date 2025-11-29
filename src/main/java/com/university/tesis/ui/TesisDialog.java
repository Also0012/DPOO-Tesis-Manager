package com.university.tesis.ui;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import com.university.tesis.model.*;

public class TesisDialog extends Stage {
    private Tesis tesis;
    private TextField tfTitulo;
    private ComboBox<String> cbTipo;
    private TextField tfAutor;
    private CheckBox cbEsInformatica;
    private ComboBox<GestionInformacion.NivelAplicacion> cbNivel;
    private Spinner<Double> spinAplicabilidad;
    private TextArea taMetodos;
    private TextArea taCampos;
    private boolean confirmed;

    public TesisDialog(Stage owner, String titulo) {
        initOwner(owner);
        initModality(Modality.WINDOW_MODAL);
        setTitle(titulo);
        confirmed = false;

        VBox root = new VBox(10);
        root.setPadding(new Insets(10));

        // Tipo de tesis
        HBox hboxTipo = new HBox(10);
        Label lblTipo = new Label("Tipo de Tesis:");
        cbTipo = new ComboBox<>();
        cbTipo.getItems().addAll("Gestión de Información", "Investigación");
        cbTipo.setValue("Gestión de Información");
        cbTipo.setOnAction(e -> actualizarCampos());
        hboxTipo.getChildren().addAll(lblTipo, cbTipo);

        // Título
        HBox hboxTitulo = new HBox(10);
        Label lblTitulo = new Label("Título:");
        tfTitulo = new TextField();
        tfTitulo.setPromptText("Título de la tesis");
        tfTitulo.setPrefWidth(400);
        hboxTitulo.getChildren().addAll(lblTitulo, tfTitulo);

        // Autor
        HBox hboxAutor = new HBox(10);
        Label lblAutor = new Label("Autor:");
        tfAutor = new TextField();
        tfAutor.setPromptText("Nombre del autor");
        tfAutor.setPrefWidth(400);
        hboxAutor.getChildren().addAll(lblAutor, tfAutor);

        // Campos específicos para Gestión
        VBox vboxGestion = new VBox(10);
        vboxGestion.setStyle("-fx-border-color: #cccccc; -fx-border-radius: 5; -fx-padding: 10;");
        Label lblGestion = new Label("Parámetros - Gestión de Información");
        lblGestion.setStyle("-fx-font-weight: bold;");
        cbEsInformatica = new CheckBox("¿Es informática?");
        cbEsInformatica.setSelected(true);
        Label lblNivel = new Label("Nivel de Aplicación:");
        cbNivel = new ComboBox<>();
        cbNivel.getItems().addAll(GestionInformacion.NivelAplicacion.values());
        cbNivel.setValue(GestionInformacion.NivelAplicacion.OPERATIVO);
        vboxGestion.getChildren().addAll(lblGestion, cbEsInformatica, lblNivel, cbNivel);

        // Campos específicos para Investigación
        VBox vboxInvestigacion = new VBox(10);
        vboxInvestigacion.setStyle("-fx-border-color: #cccccc; -fx-border-radius: 5; -fx-padding: 10;");
        vboxInvestigacion.setVisible(false);
        Label lblInvestigacion = new Label("Parámetros - Investigación");
        lblInvestigacion.setStyle("-fx-font-weight: bold;");
        Label lblMetodos = new Label("Métodos (separados por coma):");
        taMetodos = new TextArea();
        taMetodos.setWrapText(true);
        taMetodos.setPrefHeight(60);
        taMetodos.setPromptText("Analítico, Estadístico, ...");
        Label lblCampos = new Label("Campos de Aplicación (separados por coma):");
        taCampos = new TextArea();
        taCampos.setWrapText(true);
        taCampos.setPrefHeight(60);
        taCampos.setPromptText("Salud, Deporte, ...");
        Label lblAplicabilidad = new Label("% Aplicabilidad (0-100):");
        spinAplicabilidad = new Spinner<>(0.0, 100.0, 50.0, 5.0);
        spinAplicabilidad.setPrefWidth(100);
        vboxInvestigacion.getChildren().addAll(lblInvestigacion, lblMetodos, taMetodos, 
                                              lblCampos, taCampos, lblAplicabilidad, spinAplicabilidad);

        // Botones
        Button btnOK = new Button("Crear Tesis");
        btnOK.setStyle("-fx-padding: 8px 30px;");
        btnOK.setOnAction(e -> confirmar());

        Button btnCancel = new Button("Cancelar");
        btnCancel.setStyle("-fx-padding: 8px 30px;");
        btnCancel.setOnAction(e -> cancelar());

        HBox hboxBotones = new HBox(10);
        hboxBotones.setPadding(new Insets(10));
        hboxBotones.getChildren().addAll(btnOK, btnCancel);

        root.getChildren().addAll(
            hboxTipo,
            hboxTitulo,
            hboxAutor,
            new Separator(),
            vboxGestion,
            vboxInvestigacion,
            new Separator(),
            hboxBotones
        );

        ScrollPane scroll = new ScrollPane(root);
        scroll.setFitToWidth(true);
        Scene scene = new Scene(scroll, 600, 700);
        setScene(scene);
    }

    private void actualizarCampos() {
        boolean esGestion = cbTipo.getValue().equals("Gestión de Información");
        VBox[] vboxes = new VBox[2];
        for (int i = 0; i < getScene().getRoot().getChildrenUnmodifiable().size(); i++) {
            Object obj = getScene().getRoot().getChildrenUnmodifiable().get(i);
            if (obj instanceof VBox) {
                VBox vbox = (VBox) obj;
                if (vbox.getStyle().contains("border")) {
                    if (vboxes[0] == null) vboxes[0] = vbox;
                    else vboxes[1] = vbox;
                }
            }
        }
        if (vboxes[0] != null) vboxes[0].setVisible(esGestion);
        if (vboxes[1] != null) vboxes[1].setVisible(!esGestion);
    }

    private void confirmar() {
        if (tfTitulo.getText().trim().isEmpty() || tfAutor.getText().trim().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Validación");
            alert.setHeaderText("Campos requeridos");
            alert.setContentText("Título y Autor son obligatorios");
            alert.showAndWait();
            return;
        }

        Persona autor = new Persona(tfAutor.getText(), "", "");
        
        if (cbTipo.getValue().equals("Gestión de Información")) {
            tesis = new GestionInformacion(
                tfTitulo.getText(),
                autor,
                cbEsInformatica.isSelected(),
                cbNivel.getValue()
            );
        } else {
            tesis = new Investigacion(
                tfTitulo.getText(),
                autor,
                spinAplicabilidad.getValue()
            );
        }

        confirmed = true;
        close();
    }

    private void cancelar() {
        confirmed = false;
        close();
    }

    public Tesis getTesis() {
        return tesis;
    }

    public boolean isConfirmed() {
        return confirmed;
    }
}

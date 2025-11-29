package com.university.tesis.ui;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import com.university.tesis.model.Persona;

public class PersonaDialog extends Stage {
    private Persona persona;
    private TextField tfNombre;
    private TextField tfIdentificador;
    private TextField tfEmail;
    private boolean confirmed;

    public PersonaDialog(Stage owner, String titulo) {
        initOwner(owner);
        initModality(Modality.WINDOW_MODAL);
        setTitle(titulo);
        confirmed = false;

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10));
        grid.setHgap(10);
        grid.setVgap(10);

        Label lblNombre = new Label("Nombre:");
        tfNombre = new TextField();
        tfNombre.setPromptText("Nombre completo");

        Label lblIdentificador = new Label("Identificador:");
        tfIdentificador = new TextField();
        tfIdentificador.setPromptText("V-12345678");

        Label lblEmail = new Label("Email:");
        tfEmail = new TextField();
        tfEmail.setPromptText("persona@universidad.edu");

        grid.add(lblNombre, 0, 0);
        grid.add(tfNombre, 1, 0);
        grid.add(lblIdentificador, 0, 1);
        grid.add(tfIdentificador, 1, 1);
        grid.add(lblEmail, 0, 2);
        grid.add(tfEmail, 1, 2);

        Button btnOK = new Button("Aceptar");
        btnOK.setStyle("-fx-padding: 8px 30px;");
        btnOK.setOnAction(e -> confirmar());

        Button btnCancel = new Button("Cancelar");
        btnCancel.setStyle("-fx-padding: 8px 30px;");
        btnCancel.setOnAction(e -> cancelar());

        GridPane buttonPane = new GridPane();
        buttonPane.setPadding(new Insets(10));
        buttonPane.setHgap(10);
        buttonPane.add(btnOK, 0, 0);
        buttonPane.add(btnCancel, 1, 0);

        VBox root = new VBox(10);
        root.setPadding(new Insets(10));
        root.getChildren().addAll(grid, new Separator(), buttonPane);

        Scene scene = new Scene(root, 400, 200);
        setScene(scene);
    }

    private void confirmar() {
        if (tfNombre.getText().trim().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Validación");
            alert.setHeaderText("Campo requerido");
            alert.setContentText("El nombre es obligatorio");
            alert.showAndWait();
            return;
        }

        persona = new Persona(
            tfNombre.getText(),
            tfIdentificador.getText(),
            tfEmail.getText()
        );
        confirmed = true;
        close();
    }

    private void cancelar() {
        confirmed = false;
        close();
    }

    public Persona getPersona() {
        return persona;
    }

    public boolean isConfirmed() {
        return confirmed;
    }
}

package com.university.tesis.ui;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import com.university.tesis.model.Tesis;

/**
 * Diálogo para registrar horas de trabajo mensuales
 */
public class HorasDialog extends Stage {
    private Tesis tesis;
    private Spinner<Double>[] spinners;
    private boolean confirmed;

    @SuppressWarnings("unchecked")
    public HorasDialog(Stage owner, Tesis tesis) {
        initOwner(owner);
        initModality(Modality.WINDOW_MODAL);
        setTitle("Registrar Horas - " + tesis.getTitulo());
        this.tesis = tesis;
        confirmed = false;

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10));
        grid.setHgap(10);
        grid.setVgap(10);

        spinners = new Spinner[6];
        String[] meses = {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio"};

        grid.add(new Label("Registre las horas trabajadas por mes:"), 0, 0, 2, 1);

        for (int mes = 0; mes < 6; mes++) {
            Label lblMes = new Label(meses[mes] + ":");
            spinners[mes] = new Spinner<>(0.0, 100.0, tesis.getHorasPorMes().get(mes + 1), 0.5);
            spinners[mes].setPrefWidth(100);
            grid.add(lblMes, 0, mes + 1);
            grid.add(spinners[mes], 1, mes + 1);
        }

        Button btnOK = new Button("Guardar");
        btnOK.setStyle("-fx-padding: 8px 30px;");
        btnOK.setOnAction(e -> confirmar());

        Button btnCancel = new Button("Cancelar");
        btnCancel.setStyle("-fx-padding: 8px 30px;");
        btnCancel.setOnAction(e -> cancelar());

        HBox hboxBotones = new HBox(10);
        hboxBotones.setPadding(new Insets(10));
        hboxBotones.getChildren().addAll(btnOK, btnCancel);

        grid.add(hboxBotones, 0, 7, 2, 1);

        ScrollPane scroll = new ScrollPane(grid);
        scroll.setFitToWidth(true);
        Scene scene = new Scene(scroll, 350, 400);
        setScene(scene);
    }

    private void confirmar() {
        for (int mes = 0; mes < 6; mes++) {
            tesis.registrarHoras(mes + 1, spinners[mes].getValue());
        }
        confirmed = true;
        close();
    }

    private void cancelar() {
        confirmed = false;
        close();
    }

    public boolean isConfirmed() {
        return confirmed;
    }
}

package com.securepass.controller;

import com.securepass.model.VaultItem;
import com.securepass.service.VaultService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class VaultController {

    @FXML private TextField siteField;
    @FXML private TextField usernameField;
    @FXML private TextField passwordField;

    @FXML private TableView<VaultItem> table;
    @FXML private TableColumn<VaultItem, String> siteCol;
    @FXML private TableColumn<VaultItem, String> userCol;
    @FXML private TableColumn<VaultItem, String> passCol;

    private ObservableList<VaultItem> data = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        siteCol.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getSite()));
        userCol.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getUsername()));
        passCol.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getPassword()));
        loadData();
    }

    @FXML
    public void handleAdd() {
        VaultService.add(siteField.getText(), usernameField.getText(), passwordField.getText());
        siteField.clear();
        usernameField.clear();
        passwordField.clear();
        loadData();
    }

    @FXML
    public void handleDelete() {
        VaultItem item = table.getSelectionModel().getSelectedItem();
        if (item != null) {
            VaultService.delete(item.getId());
            loadData();
        }
    }

    private void loadData() {
        data.clear();
        for (String[] r : VaultService.getAll()) {
            data.add(new VaultItem(
                    Integer.parseInt(r[0]),
                    r[1], r[2], r[3]
            ));
        }
        table.setItems(data);
    }
}

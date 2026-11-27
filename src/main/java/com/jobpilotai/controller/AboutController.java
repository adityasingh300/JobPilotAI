package com.jobpilotai.controller;

import com.jobpilotai.config.AppConfig;
import com.jobpilotai.logs.AppLogger;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;

import java.awt.Desktop;
import java.net.URI;
import java.net.URL;
import java.util.ResourceBundle;

/**
 * Controller for the About panel.
 *
 * @author Aditya Kumar
 * @version 1.0.0
 */
public class AboutController implements Initializable {

    private static final String REPO_URL = AppConfig.APP_AUTHOR_GITHUB + "/JobPilotAI";

    @FXML private Label versionLabel;
    @FXML private Label authorLabel;
    @FXML private Hyperlink githubLink;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        versionLabel.setText(AppConfig.APP_NAME + " " + AppConfig.APP_VERSION);
        authorLabel .setText("Built by " + AppConfig.APP_AUTHOR);
        githubLink  .setText(REPO_URL);
        githubLink  .setOnAction(e -> {
            try {
                if (githubLink.getScene() != null && githubLink.getScene().getWindow() != null) {
                    ((javafx.stage.Stage) githubLink.getScene().getWindow()).setIconified(true);
                }
                if (Desktop.isDesktopSupported()) {
                    Desktop.getDesktop().browse(new URI(REPO_URL));
                }
            } catch (Exception ex) {
                AppLogger.warn("Unable to open repository URL: " + ex.getMessage());
            }
        });
    }
}

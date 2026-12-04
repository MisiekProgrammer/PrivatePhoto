package pl.misiekprogrammer.privatephoto.ui;

import javafx.beans.binding.Bindings;
import javafx.concurrent.Task;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.stage.DirectoryChooser;
import javafx.stage.Window;
import pl.misiekprogrammer.privatephoto.model.EditorState;
import pl.misiekprogrammer.privatephoto.model.PhotoItem;
import pl.misiekprogrammer.privatephoto.model.PrintAspectRatio;
import pl.misiekprogrammer.privatephoto.service.ImageLoaderService;

import java.io.File;
import java.util.List;

public class TopControlBar extends HBox {

    private final EditorState state;
    private final Button openFolderButton;
    private final ComboBox<PrintAspectRatio> aspectRatioComboBox;
    private final Button startExportButton;
    private final ImageLoaderService imageLoaderService = new ImageLoaderService();

    public TopControlBar(EditorState state) {
        this.state = state;
        this.openFolderButton = new Button("Open Folder");
        this.aspectRatioComboBox = new ComboBox<>();
        this.startExportButton = new Button("Start Export");

        setupLayout();
        setupActions();
    }

    private void setupLayout() {
        setSpacing(12);
        setPadding(new Insets(10, 15, 10, 15));
        setAlignment(Pos.CENTER_LEFT);
        setStyle("-fx-background-color: #333333; -fx-border-color: #444444; -fx-border-width: 0 0 1 0;");

        openFolderButton.setStyle("-fx-base: #4a4a4a; -fx-text-fill: white; -fx-font-weight: bold;");

        Label ratioLabel = new Label("Print Aspect Ratio:");
        ratioLabel.setStyle("-fx-text-fill: #cccccc;");

        aspectRatioComboBox.getItems().addAll(PrintAspectRatio.values());
        aspectRatioComboBox.setValue(PrintAspectRatio.NONE);
        aspectRatioComboBox.setStyle("-fx-base: #4a4a4a;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        startExportButton.disableProperty().bind(Bindings.isEmpty(state.getPhotoList()));
        startExportButton.setStyle("-fx-base: #2d6a4f; -fx-text-fill: white; -fx-font-weight: bold;");

        getChildren().addAll(
                openFolderButton,
                new Separator(javafx.geometry.Orientation.VERTICAL),
                ratioLabel,
                aspectRatioComboBox,
                spacer,
                startExportButton
        );
    }

    private void setupActions() {
        openFolderButton.setOnAction(event -> {
            DirectoryChooser directoryChooser = new DirectoryChooser();
            directoryChooser.setTitle("Wybierz folder ze zdjęciami");

            if (state.getSelectedDirectory() != null && state.getSelectedDirectory().exists()) {
                directoryChooser.setInitialDirectory(state.getSelectedDirectory());
            }

            Window ownerWindow = getScene().getWindow();
            File selectedDir = directoryChooser.showDialog(ownerWindow);

            if (selectedDir != null) {
                state.setSelectedDirectory(selectedDir);
                loadDirectoryInBackground(selectedDir);
            }
        });

        aspectRatioComboBox.valueProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                state.setSelectedAspectRatio(newVal);
                System.out.println("Wybrano proporcje: " + newVal);
            }
        });

        startExportButton.setOnAction(event -> {
            System.out.println("Rozpoczynanie eksportu...");
        });
    }

    public void setExportEnabled(boolean enabled) {
        startExportButton.setDisable(!enabled);
    }

    private void loadDirectoryInBackground(File directory) {
        Task<List<PhotoItem>> loadTask = imageLoaderService.createLoadTask(directory);

        loadTask.setOnSucceeded(workerStateEvent -> {
            List<PhotoItem> items = loadTask.getValue();
            state.getPhotoList().setAll(items);
        });

        loadTask.setOnFailed(workerStateEvent -> {
            System.err.println("Błąd podczas skanowania folderu: " + loadTask.getException().getMessage());
        });

        Thread backgroundThread = new Thread(loadTask);
        backgroundThread.setDaemon(true);
        backgroundThread.start();
    }
}


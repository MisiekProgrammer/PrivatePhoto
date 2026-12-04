package pl.misiekprogrammer.privatephoto.ui;

import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import pl.misiekprogrammer.privatephoto.model.EditorState;

public class WorkspacePane extends StackPane {

    private final ImageView mainImageView;

    public WorkspacePane(EditorState state) {
        this.mainImageView = new ImageView();
        setupLayout();
        bindState(state);
    }

    private void setupLayout() {
        setStyle("-fx-background-color: #1e1e1e;");
        setMinWidth(0);
        setMinHeight(0);

        mainImageView.setPreserveRatio(true);
        mainImageView.setSmooth(true);
        mainImageView.fitWidthProperty().bind(widthProperty().subtract(20));
        mainImageView.fitHeightProperty().bind(heightProperty().subtract(20));

        Label emptyLabel = new Label("Wybierz zdjęcie z listy po lewej stronie");
        emptyLabel.setTextFill(Color.LIGHTGRAY);
        emptyLabel.setStyle("-fx-font-size: 16px;");
        emptyLabel.visibleProperty().bind(mainImageView.imageProperty().isNull());

        getChildren().addAll(emptyLabel, mainImageView);
    }

    private void bindState(EditorState state) {
        // Automatyczna reakcja na zmianę wybranego zdjęcia w całej aplikacji
        mainImageView.imageProperty().bind(state.currentImageProperty());
    }
}


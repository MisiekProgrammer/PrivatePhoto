package pl.misiekprogrammer.privatephoto.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import pl.misiekprogrammer.privatephoto.model.EditorState;

public class ThumbnailSidebar extends ScrollPane {

    private final VBox container;
    private final EditorState state;

    public ThumbnailSidebar(EditorState state) {
        this.state = state;
        this.container = new VBox(10);

        setupLayout();
        loadPlaceholders(); // Do zastąpienia w kolejnym zadaniu
    }

    private void setupLayout() {
        container.setPadding(new Insets(10));
        container.setAlignment(Pos.TOP_CENTER);
        container.setStyle("-fx-background-color: #2b2b2b;");

        setContent(container);
        setFitToWidth(true);
        setHbarPolicy(ScrollBarPolicy.NEVER);
        setVbarPolicy(ScrollBarPolicy.AS_NEEDED);
        setMinWidth(150);
        setPrefWidth(220);
        setStyle("-fx-background: #2b2b2b; -fx-border-color: transparent;");
    }

    private void loadPlaceholders() {
        for (int i = 1; i <= 15; i++) {
            Rectangle rect = new Rectangle(160, 110, Color.web("#3c3f41"));
            rect.setArcWidth(8);
            rect.setArcHeight(8);
            rect.setStroke(Color.web("#555555"));

            Label label = new Label("Zdjęcie " + i);
            label.setTextFill(Color.WHITE);

            StackPane item = new StackPane(rect, label);
            VBox.setVgrow(item, Priority.NEVER);
            container.getChildren().add(item);
        }
    }
}


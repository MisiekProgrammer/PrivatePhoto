package pl.misiekprogrammer.privatephoto.ui;

import javafx.collections.ListChangeListener;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import pl.misiekprogrammer.privatephoto.model.EditorState;
import pl.misiekprogrammer.privatephoto.model.PhotoItem;

public class ThumbnailSidebar extends ScrollPane {

    private final VBox container;
    private final EditorState state;
    private VBox currentlySelectedCard;

    public ThumbnailSidebar(EditorState state) {
        this.state = state;
        this.container = new VBox(12);

        setupLayout();
        bindState();
    }

    private void setupLayout() {
        container.setPadding(new Insets(10));
        container.setAlignment(Pos.TOP_CENTER);
        container.setStyle("-fx-background-color: #2b2b2b;");

        setContent(container);
        setFitToWidth(true);
        setHbarPolicy(ScrollBarPolicy.NEVER);
        setVbarPolicy(ScrollBarPolicy.AS_NEEDED);
        setMinWidth(170);
        setPrefWidth(220);
        setStyle("-fx-background: #2b2b2b; -fx-border-color: transparent;");
    }

    private void bindState() {
        state.getPhotoList().addListener((ListChangeListener<PhotoItem>) change -> {
            rebuildThumbnails();
        });
    }

    private void rebuildThumbnails() {
        container.getChildren().clear();
        currentlySelectedCard = null;
        setVvalue(0);

        for (PhotoItem item : state.getPhotoList()) {
            VBox card = createThumbnailCard(item);
            container.getChildren().add(card);
        }

        if (!state.getPhotoList().isEmpty()) {
            PhotoItem firstItem = state.getPhotoList().get(0);
            state.setSelectedPhoto(firstItem);
            highlightCard((VBox) container.getChildren().get(0));
        } else {
            state.setSelectedPhoto(null);
        }
    }

    private VBox createThumbnailCard(PhotoItem item) {
        ImageView imageView = new ImageView(item.getThumbnail());
        imageView.setFitWidth(160);
        imageView.setFitHeight(110);
        imageView.setPreserveRatio(true);
        imageView.setSmooth(true);

        Label nameLabel = new Label(item.getFileName());
        nameLabel.setTextFill(Color.LIGHTGRAY);
        nameLabel.setMaxWidth(160);
        nameLabel.setStyle("-fx-font-size: 11px;");

        VBox card = new VBox(5, imageView, nameLabel);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(6));
        card.setCursor(Cursor.HAND);
        card.setStyle(getDefaultCardStyle());

        card.setOnMouseClicked(event -> {
            state.setSelectedPhoto(item);
            highlightCard(card);
        });

        return card;
    }

    private void highlightCard(VBox card) {
        if (currentlySelectedCard != null) {
            currentlySelectedCard.setStyle(getDefaultCardStyle());
        }
        currentlySelectedCard = card;
        currentlySelectedCard.setStyle(getSelectedCardStyle());
    }

    private String getDefaultCardStyle() {
        return "-fx-background-color: #3c3f41; -fx-background-radius: 6; -fx-border-color: #555555; -fx-border-radius: 6;";
    }

    private String getSelectedCardStyle() {
        return "-fx-background-color: #4b6eaf; -fx-background-radius: 6; -fx-border-color: #7ea3eb; -fx-border-radius: 6; -fx-border-width: 2;";
    }
}

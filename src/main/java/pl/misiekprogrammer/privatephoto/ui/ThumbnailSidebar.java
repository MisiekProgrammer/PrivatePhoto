package pl.misiekprogrammer.privatephoto.ui;

import javafx.application.Platform;
import javafx.collections.ListChangeListener;
import javafx.geometry.Bounds;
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

import java.util.HashMap;
import java.util.Map;

public class ThumbnailSidebar extends ScrollPane {

    private final VBox container;
    private final EditorState state;
    private final Map<PhotoItem, VBox> cardMap = new HashMap<>();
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
        // 1. Reakcja na załadowanie nowego folderu
        state.getPhotoList().addListener((ListChangeListener<PhotoItem>) change -> {
            rebuildThumbnails();
        });

        // 2. Reakcja na zmianę aktywnego zdjęcia (zarówno myszą, jak i klawiaturą)
        state.selectedPhotoProperty().addListener((obs, oldPhoto, newPhoto) -> {
            updateSelectionVisuals(newPhoto);
        });
    }

    private void rebuildThumbnails() {
        container.getChildren().clear();
        cardMap.clear();
        currentlySelectedCard = null;
        setVvalue(0);

        for (PhotoItem item : state.getPhotoList()) {
            VBox card = createThumbnailCard(item);
            cardMap.put(item, card);
            container.getChildren().add(card);
        }

        if (!state.getPhotoList().isEmpty()) {
            state.setSelectedPhoto(state.getPhotoList().get(0));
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

        // Kliknięcie zmienia tylko stan w EditorState; reszta zadzieje się w listenerze
        card.setOnMouseClicked(event -> state.setSelectedPhoto(item));

        return card;
    }

    private void updateSelectionVisuals(PhotoItem selectedItem) {
        if (currentlySelectedCard != null) {
            currentlySelectedCard.setStyle(getDefaultCardStyle());
            currentlySelectedCard = null;
        }

        if (selectedItem != null && cardMap.containsKey(selectedItem)) {
            VBox targetCard = cardMap.get(selectedItem);
            targetCard.setStyle(getSelectedCardStyle());
            currentlySelectedCard = targetCard;

            // Przewiń ScrollPane, aby aktywna miniatura była zawsze widoczna
            Platform.runLater(() -> ensureCardIsVisible(targetCard));
        }
    }

    private void ensureCardIsVisible(VBox card) {
        Bounds viewportBounds = getViewportBounds();
        Bounds cardBounds = card.getBoundsInParent();

        double contentHeight = container.getBoundsInLocal().getHeight();
        double viewportHeight = viewportBounds.getHeight();

        if (contentHeight <= viewportHeight) return;

        double currentScrollY = getVvalue() * (contentHeight - viewportHeight);
        double cardTop = cardBounds.getMinY();
        double cardBottom = cardBounds.getMaxY();

        if (cardTop < currentScrollY) {
            setVvalue(cardTop / (contentHeight - viewportHeight));
        } else if (cardBottom > currentScrollY + viewportHeight) {
            setVvalue((cardBottom - viewportHeight) / (contentHeight - viewportHeight));
        }
    }

    private String getDefaultCardStyle() {
        return "-fx-background-color: #3c3f41; -fx-background-radius: 6; -fx-border-color: #555555; -fx-border-radius: 6;";
    }

    private String getSelectedCardStyle() {
        return "-fx-background-color: #4b6eaf; -fx-background-radius: 6; -fx-border-color: #7ea3eb; -fx-border-radius: 6; -fx-border-width: 2;";
    }
}

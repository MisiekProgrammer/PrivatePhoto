package pl.misiekprogrammer.privatephoto.model;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.image.Image;

public class EditorState {

    private final ObjectProperty<Image> currentImage = new SimpleObjectProperty<>();

    public ObjectProperty<Image> currentImageProperty() {
        return currentImage;
    }

    public Image getCurrentImage() {
        return currentImage.get();
    }

    public void setCurrentImage(Image image) {
        currentImage.set(image);
    }
}

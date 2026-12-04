package pl.misiekprogrammer.privatephoto.model;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.image.Image;

import java.io.File;

public class EditorState {

    private final ObjectProperty<Image> currentImage = new SimpleObjectProperty<>();
    private final ObjectProperty<File> selectedDirectory = new SimpleObjectProperty<>();
    private final ObjectProperty<PrintAspectRatio> selectedAspectRatio = new SimpleObjectProperty<>(PrintAspectRatio.NONE);

    public ObjectProperty<Image> currentImageProperty() {
        return currentImage;
    }

    public Image getCurrentImage() {
        return currentImage.get();
    }

    public void setCurrentImage(Image image) {
        currentImage.set(image);
    }

    public ObjectProperty<File> selectedDirectoryProperty() {
        return selectedDirectory;
    }

    public File getSelectedDirectory() {
        return selectedDirectory.get();
    }

    public void setSelectedDirectory(File directory) {
        selectedDirectory.set(directory);
    }

    public ObjectProperty<PrintAspectRatio> selectedAspectRatioProperty() {
        return selectedAspectRatio;
    }

    public PrintAspectRatio getSelectedAspectRatio() {
        return selectedAspectRatio.get();
    }

    public void setSelectedAspectRatio(PrintAspectRatio ratio) {
        selectedAspectRatio.set(ratio);
    }
}

package pl.misiekprogrammer.privatephoto.model;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.image.Image;

import java.io.File;

public class EditorState {
    private final ObjectProperty<Image> currentImage = new SimpleObjectProperty<>();
    private final ObjectProperty<File> selectedDirectory = new SimpleObjectProperty<>();
    private final ObjectProperty<PrintAspectRatio> selectedAspectRatio = new SimpleObjectProperty<>(PrintAspectRatio.NONE);

    // Nowe pola dla zadania #3
    private final ObservableList<PhotoItem> photoList = FXCollections.observableArrayList();
    private final ObjectProperty<PhotoItem> selectedPhoto = new SimpleObjectProperty<>();

    public EditorState() {
        // Gdy zmieni się wybrane zdjęcie (PhotoItem), automatycznie załaduj pełny obraz do podglądu w tle
        selectedPhoto.addListener((obs, oldPhoto, newPhoto) -> {
            if (newPhoto != null) {
                Image fullSizeImage = new Image(newPhoto.getFile().toURI().toString(), true);
                setCurrentImage(fullSizeImage);
            } else {
                setCurrentImage(null);
            }
        });
    }

    public ObjectProperty<Image> currentImageProperty() { return currentImage; }
    public Image getCurrentImage() { return currentImage.get(); }
    public void setCurrentImage(Image image) { currentImage.set(image); }

    public ObjectProperty<File> selectedDirectoryProperty() { return selectedDirectory; }
    public File getSelectedDirectory() { return selectedDirectory.get(); }
    public void setSelectedDirectory(File directory) { selectedDirectory.set(directory); }

    public ObjectProperty<PrintAspectRatio> selectedAspectRatioProperty() { return selectedAspectRatio; }
    public PrintAspectRatio getSelectedAspectRatio() { return selectedAspectRatio.get(); }
    public void setSelectedAspectRatio(PrintAspectRatio ratio) { selectedAspectRatio.set(ratio); }

    public ObservableList<PhotoItem> getPhotoList() { return photoList; }

    public ObjectProperty<PhotoItem> selectedPhotoProperty() { return selectedPhoto; }
    public PhotoItem getSelectedPhoto() { return selectedPhoto.get(); }
    public void setSelectedPhoto(PhotoItem photo) { selectedPhoto.set(photo); }
}

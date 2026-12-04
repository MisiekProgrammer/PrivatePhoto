package pl.misiekprogrammer.privatephoto.model;

import javafx.scene.image.Image;
import java.io.File;

public class PhotoItem {
    private final File file;
    private final Image thumbnail;

    public PhotoItem(File file, Image thumbnail) {
        this.file = file;
        this.thumbnail = thumbnail;
    }

    public File getFile() {
        return file;
    }

    public String getFileName() {
        return file.getName();
    }

    public Image getThumbnail() {
        return thumbnail;
    }
}


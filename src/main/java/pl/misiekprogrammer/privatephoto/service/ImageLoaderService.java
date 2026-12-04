package pl.misiekprogrammer.privatephoto.service;

import javafx.concurrent.Task;
import javafx.scene.image.Image;
import pl.misiekprogrammer.privatephoto.model.PhotoItem;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

public class ImageLoaderService {

    private static final Set<String> SUPPORTED_EXTENSIONS = Set.of(".jpg", ".jpeg", ".png");
    private static final double THUMBNAIL_WIDTH = 160;
    private static final double THUMBNAIL_HEIGHT = 110;

    public Task<List<PhotoItem>> createLoadTask(File directory) {
        return new Task<>() {
            @Override
            protected List<PhotoItem> call() {
                List<PhotoItem> loadedItems = new ArrayList<>();

                if (directory == null || !directory.isDirectory()) {
                    return loadedItems;
                }

                File[] files = directory.listFiles(file -> file.isFile() && isSupportedImage(file.getName()));

                if (files != null) {
                    Arrays.sort(files, Comparator.comparing(File::getName, String.CASE_INSENSITIVE_ORDER));

                    for (File file : files) {
                        if (isCancelled()) {
                            break;
                        }
                        String url = file.toURI().toString();

                        Image thumbnail = new Image(url, THUMBNAIL_WIDTH, THUMBNAIL_HEIGHT, true, true, true);
                        loadedItems.add(new PhotoItem(file, thumbnail));
                    }
                }
                return loadedItems;
            }
        };
    }

    private boolean isSupportedImage(String fileName) {
        String lowerName = fileName.toLowerCase();
        for (String ext : SUPPORTED_EXTENSIONS) {
            if (lowerName.endsWith(ext)) {
                return true;
            }
        }
        return false;
    }
}


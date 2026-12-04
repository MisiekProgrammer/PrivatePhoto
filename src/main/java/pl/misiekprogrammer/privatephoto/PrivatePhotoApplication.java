package pl.misiekprogrammer.privatephoto;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.SplitPane;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import pl.misiekprogrammer.privatephoto.model.EditorState;
import pl.misiekprogrammer.privatephoto.ui.ThumbnailSidebar;
import pl.misiekprogrammer.privatephoto.ui.TopControlBar;
import pl.misiekprogrammer.privatephoto.ui.WorkspacePane;

import java.io.IOException;

public class PrivatePhotoApplication extends Application {
    @Override
    public void start(Stage primaryStage) throws IOException {
        EditorState editorState = new EditorState();

        TopControlBar topBar = new TopControlBar(editorState);
        ThumbnailSidebar sidebar = new ThumbnailSidebar(editorState);
        WorkspacePane workspace = new WorkspacePane(editorState);

        SplitPane splitPane = new SplitPane(sidebar, workspace);
        splitPane.setDividerPositions(0.22);
        SplitPane.setResizableWithParent(sidebar, false);

        BorderPane rootLayout = new BorderPane();
        rootLayout.setTop(topBar);
        rootLayout.setCenter(splitPane);

        Scene scene = new Scene(rootLayout, 1100, 720);

        setupKeyboardNavigation(scene, editorState);

        primaryStage.setTitle("Edytor Zdjęć");
        primaryStage.setScene(scene);
        primaryStage.setMinWidth(600);
        primaryStage.setMinHeight(400);
        primaryStage.show();
    }

    private void setupKeyboardNavigation(Scene scene, EditorState state) {
        scene.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
            if (scene.getFocusOwner() instanceof ComboBox<?> combo && combo.isShowing()) {
                return;
            }

            switch (event.getCode()) {
                case UP, LEFT -> {
                    state.selectPreviousPhoto();
                    event.consume();
                }
                case DOWN, RIGHT -> {
                    state.selectNextPhoto();
                    event.consume();
                }
            }
        });
    }
}

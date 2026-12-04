package pl.misiekprogrammer.privatephoto;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.SplitPane;
import javafx.stage.Stage;
import pl.misiekprogrammer.privatephoto.model.EditorState;
import pl.misiekprogrammer.privatephoto.ui.ThumbnailSidebar;
import pl.misiekprogrammer.privatephoto.ui.WorkspacePane;

import java.io.IOException;

public class PrivatePhotoApplication extends Application {
    @Override
    public void start(Stage primaryStage) throws IOException {
        EditorState editorState = new EditorState();

        ThumbnailSidebar sidebar = new ThumbnailSidebar(editorState);
        WorkspacePane workspace = new WorkspacePane(editorState);

        SplitPane splitPane = new SplitPane(sidebar, workspace);
        splitPane.setDividerPositions(0.22);
        SplitPane.setResizableWithParent(sidebar, false);

        Scene scene = new Scene(splitPane, 1100, 720);
        primaryStage.setTitle("Edytor Zdjęć");
        primaryStage.setScene(scene);
        primaryStage.setMinWidth(600);
        primaryStage.setMinHeight(400);
        primaryStage.show();
    }
}

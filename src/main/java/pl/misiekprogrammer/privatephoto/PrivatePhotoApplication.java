package pl.misiekprogrammer.privatephoto;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.SplitPane;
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
        primaryStage.setTitle("Edytor Zdjęć");
        primaryStage.setScene(scene);
        primaryStage.setMinWidth(600);
        primaryStage.setMinHeight(400);
        primaryStage.show();
    }
}

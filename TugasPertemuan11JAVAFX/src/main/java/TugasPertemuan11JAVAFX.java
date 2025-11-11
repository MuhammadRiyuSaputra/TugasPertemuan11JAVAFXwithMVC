
import java.io.File;
import java.net.URL;
import javafx.application.Application;
import static javafx.application.Application.launch;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 *
 * @author AERO
 */
public class TugasPertemuan11JAVAFX extends Application {

    public static void main(String[] args) {
        launch();
    }

    @Override
    public void start(Stage stage) throws Exception {
        URL url = new File("src/main/java/View/Pertemuan11.fxml").toURI().toURL();
        Scene scene = new Scene(FXMLLoader.load(url));

        
        stage.setTitle("Belajar JavaFX");
        stage.setScene(scene);
        stage.show();
    }
}

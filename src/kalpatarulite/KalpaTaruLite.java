package kalpatarulite;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;

public class KalpaTaruLite extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        
//        Stage st = new Stage();
//        FXMLLoader loader = new FXMLLoader(getClass().getResource("WeightTAG.fxml"));
//        Parent sceneMain = loader.load();
//        TagController controller = loader.<TagController> getController();
//        controller.initVariable();
//        Scene scene = new Scene(sceneMain, 1280, 820);
//        st.centerOnScreen();
//        st.setScene(scene);
//        st.setTitle("KalpaTaru");
//        st.sizeToScene();
//        st.getIcons().add(new Image("/kalpatarulite/icon.png"));
//        scene.getRoot().requestFocus();
//        st.show();
        initialScene();
    }
    private void initialScene() {
        try {
            // Check if the required file exists
            if (!Constants.isExists()) {
                // If the file doesn't exist, load the activation page
                loadActivationAndLoginScreen();
            } else {
                // If the file exists, load the login screen
                loadLoginScreen();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    private void loadActivationAndLoginScreen() throws IOException {
        Stage st = new Stage();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("Activation.fxml"));
        Parent sceneMain = loader.load();
        Activation controller = loader.getController();
        controller.initVariable();
        Scene scene = new Scene(sceneMain, 1280, 720);
        st.centerOnScreen();
        st.setScene(scene);
        st.setTitle("KalpaTaruLite");
        st.sizeToScene();
        st.getIcons().add(new Image("/kalpatarulite/icon.png"));
        scene.getRoot().requestFocus();
        st.show();
        controller.setOnActivationCompleteListener(() -> {
            st.close();
            Platform.runLater(() -> {
                try {
                    loadLoginScreen();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            });
        });
    }
    private void loadLoginScreen() throws IOException {
        System.out.println("date compare ="+Constants.compareDate());
        System.out.println("licence user compare ="+Constants.licenseUser());

        if (Constants.compareDate() == -1 || (Constants.compareDate() == -1 && Constants.licenseUser())) {
            Stage st = new Stage();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("WeightTAG.fxml"));
        Parent sceneMain = loader.load();
        TagController controller = loader.<TagController> getController();
        controller.initVariable();
        Scene scene = new Scene(sceneMain, 1280, 820);
        st.centerOnScreen();
        st.setScene(scene);
        st.setTitle("KalpaTaruLite");
        st.sizeToScene();
        st.getIcons().add(new Image("/kalpatarulite/icon.png"));
        scene.getRoot().requestFocus();
        st.show();
        }else if (Constants.compareDate() == 1) {
            String content = "License expired";
            System.out.println("Content: " + content);
            // Handle license expiration logic
            loadActivationExpiredScreen(content); // Show the expired page
        }
        // Scenario 3: Date tampered (compareDateResult == -2)
        else if (Constants.compareDate() == -2) {
            String content = "Please Connect to Internet";
            System.out.println("Content: " + content);
            loadActivationExpiredScreen(content); // Show the message to connect to the internet
        }
        // Scenario 4: Unknown issue or potential error handling
        else {
            String content = "An unexpected error occurred.";
            System.out.println("Content: " + content);
            loadActivationExpiredScreen(content); // Show generic error screen
        }
        Constants.licensExpiry();
    }
    private void loadActivationExpiredScreen(String content) throws IOException {
        Stage st = new Stage();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("Expired.fxml"));
        Parent sceneMain = loader.load();
        ActivationExpired controller = loader.getController();
        controller.initVariable(content);
        Scene scene = new Scene(sceneMain, 1280, 720);
        st.centerOnScreen();
        st.setScene(scene);
        st.setTitle("KalpaTaruLite");
        st.sizeToScene();
        st.getIcons().add(new Image("/kalpatarulite/icon.png"));
        scene.getRoot().requestFocus();
        st.show();
    }
    public static void main(String[] args) {
        launch(args);
    }

}

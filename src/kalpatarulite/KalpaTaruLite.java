package kalpatarulite;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class KalpaTaruLite extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        
        Stage st = new Stage();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("WeightTAG.fxml"));
        Parent sceneMain = loader.load();
        TagController controller = loader.<TagController> getController();
        controller.initVariable();
        Scene scene = new Scene(sceneMain, 1280, 820);
        st.centerOnScreen();
        st.setScene(scene);
        st.setTitle("KalpaTaru");
        st.sizeToScene();
        st.getIcons().add(new Image("/kalpatarulite/icon.png"));
        scene.getRoot().requestFocus();
        st.show();

//        if (Constants.isExists()) {
//            if (Constants.compareDate() == -1 || (Constants.compareDate() == -1 && Constants.licenseUser())) {
//                Stage st = new Stage();
//                FXMLLoader loader = new FXMLLoader(getClass().getResource("WeightTAG.fxml"));
//                Parent sceneMain = loader.load();
//                TagController controller = loader.<TagController> getController();
//                controller.initVariable();
//                Scene scene = new Scene(sceneMain, 1280, 720);
//                st.centerOnScreen();
//                st.setScene(scene);
//                st.setTitle("KalpaTaru");
//                st.sizeToScene();
//                st.getIcons().add(new Image("/kalpatarulite/icon.png"));
//                scene.getRoot().requestFocus();
//                st.show();
//            }
//        } else {
//            if (!Constants.isExists()) {
//                Stage st = new Stage();
//                FXMLLoader loader = new FXMLLoader(getClass().getResource("Activation.fxml"));
//                Parent sceneMain = loader.load();
//                Activation controller = loader.<Activation> getController();
//                controller.initVariable();
//                Scene scene = new Scene(sceneMain, 1280, 720);
//                st.centerOnScreen();
//                st.setScene(scene);
//                st.setTitle("KalpaTaru");
//                st.sizeToScene();
//                st.getIcons().add(new Image("/kalpatarulite/icon.png"));
//                scene.getRoot().requestFocus();
//                st.show();
//            } else {
//                String content = "";
//                if (Constants.compareDate() == -1 || (Constants.compareDate() == -1 && Constants.licenseUser())) {
//                    content = "License expired";
//                } else if (Constants.compareDate() == 1) {
//                    content = "Please Connect to Internet";
//                }
//                Constants.licensExpiry();
//                Stage st = new Stage();
//                FXMLLoader loader = new FXMLLoader(getClass().getResource("Expired.fxml"));
//                Parent sceneMain = loader.load();
//                ActivationExpired controller = loader.<ActivationExpired> getController();
//                controller.initVariable(content);
//                Scene scene = new Scene(sceneMain, 1280, 720);
//                st.centerOnScreen();
//                st.setScene(scene);
//                st.setTitle("KalpaTaru");
//                st.sizeToScene();
//                st.getIcons().add(new Image("/kalpatarulite/icon.png"));
//                scene.getRoot().requestFocus();
//                st.show();
//            }
//        }
    }

    public static void main(String[] args) {
        launch(args);
    }

}

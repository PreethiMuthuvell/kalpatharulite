package kalpatarulite;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.file.Paths;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.json.simple.JSONObject;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Activation {

    @FXML
    private TextField productKey;

    @FXML
    private Button activate;

    @FXML
    private Label lbl_error;

    @FXML
    void activate(ActionEvent event) {
        if (Constants.emptyValidation("Product Key", productKey.getText().isEmpty(), lbl_error)) {
            save();
        }
    }

    @SuppressWarnings("unchecked")
    private void save() {
        try {

//            String bit = System.getProperty("os.arch");
//            File filePath;
//
//            if (bit.contains("64")) {
//                filePath = Constants.fileMove64;
//            } else {
//                filePath = Constants.fileMove32;
//            }

//            copyFileUsingApacheCommonsIO(filePath);

            JSONObject requestParam = new JSONObject();
            requestParam.put("licenseKey", productKey.getText());
            requestParam.put("productCode","KL");
            requestParam.put("motherbordId", Constants.getSystemMotherBoardSerialNumber());
            requestParam.put("harddriveId", Constants.hddSerialNumber());
            requestParam.put("macAddressId", Constants.macAddress());
            requestParam.put("machineName", Constants.hostName());

            System.out.println("requestParam " + requestParam);
            URL url = new URL(Constants.urlParams + "/userLimits/signup");
            byte[] postDataBytes = requestParam.toString().getBytes("UTF-8");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            System.out.println(conn);
            conn.setConnectTimeout(50000);
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setRequestProperty("Content-Length", String.valueOf(postDataBytes.length));
            conn.setDoOutput(true);
            conn.getOutputStream().write(postDataBytes);
            int responseCode = conn.getResponseCode();
            System.out.println("ResponseCode -->"+responseCode);
            Reader in = new BufferedReader(new InputStreamReader(conn.getInputStream(), "UTF-8"));
            StringBuilder data = new StringBuilder();
            for (int c; (c = in.read()) >= 0;) {
                data.append((char) c);
            }
            String intentData = data.toString();

            org.json.JSONObject object = new org.json.JSONObject(intentData);
            org.json.JSONObject objectParams = object.getJSONObject("response");
            System.out.println(objectParams);

            if (object.getInt("statusCode") == 201) {
                String propertiesLic = Constants.home + "/" + Constants.macAddress().replace("-", "PSR") + ".KalpaTaruKey";
                File file = new File(propertiesLic);
                Properties properties = new Properties();
                if (!file.exists()) {
                    file.createNewFile();
                }
                FileInputStream inputStream = new FileInputStream(file);
                properties.load(inputStream);
                FileOutputStream outputStream = new FileOutputStream(file);
                properties.setProperty("license", productKey.getText());
                properties.setProperty("yesterday", EncryptionDecryptionAES.encrypt(Constants.currentdateandtime()));
                properties.setProperty("expirydate", EncryptionDecryptionAES.encrypt(Constants.licDateTime(objectParams.getString("expiryDate"))));
                properties.store(outputStream, "Create Section");
//                Constants.setHiddenAttrib(Paths.get(propertiesLic));
//                Platform.exit();
//               Runtime.getRuntime().exec(Constants.fileMove.getAbsolutePath());
                if (listener != null) {
                    listener.onActivationComplete();
                }

            }
            else if (object.getInt("statusCode") == 400){
                lbl_error.setText("Licence Key Invalid");
                lbl_error.setStyle("-fx-text-fill : red; -fx-font-size : 16px; -fx-font-weight : Bold;");
            }
            else if (object.getInt("statusCode") == 422){
                lbl_error.setText("Licence Exceeded");
                lbl_error.setStyle("-fx-text-fill : red; -fx-font-size : 16px; -fx-font-weight : Bold;");
            }
            else if (object.getInt("statusCode") == 423) {
                lbl_error.setText("License Key Expired");
                lbl_error.setStyle("-fx-text-fill: red; -fx-font-size: 16px; -fx-font-weight: Bold;");
            }
            else if (object.getInt("statusCode") == 424) {
                lbl_error.setText("Product Invalid");
                lbl_error.setStyle("-fx-text-fill: red; -fx-font-size: 16px; -fx-font-weight: Bold;");
            }else {
                lbl_error.setText("An unexpected error occurred");
                lbl_error.setStyle("-fx-text-fill: red; -fx-font-size: 16px; -fx-font-weight: Bold;");
            }
        } catch (Exception e) {
            e.printStackTrace();
            lbl_error.setStyle("-fx-text-fill : red; -fx-font-size : 16px; -fx-font-weight : Bold;");
            if (e.getMessage().toString().contains("connection reset")) {
                lbl_error.setText("Please Check Your Internet Connection !!");
            } else {
                lbl_error.setText("Please Contact KalpaTaru Support Team !!");
            }
        }
    }
    private static void copyFileUsingApacheCommonsIO(File source) throws IOException {
        File fileDest = new File(Constants.fileDirectory);
        File fileSource = new File(source.getParentFile() + "/KalpaTaruLite/");
        try {
            if (!fileDest.exists()) {
                fileDest.mkdir();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        FileUtils.copyDirectory(fileSource, fileDest);
    }
    public interface OnActivationCompleteListener {
        void onActivationComplete();
    }

    private OnActivationCompleteListener listener;

    public void setOnActivationCompleteListener(OnActivationCompleteListener listener) {
        this.listener = listener;
    }
    public void initVariable() {

    }

}
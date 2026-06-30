package kalpatarulite;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.DosFileAttributes;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;
import java.util.Properties;
import java.util.Random;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import net.sf.jasperreports.engine.*;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.json.JSONObject;
import org.json.simple.parser.JSONParser;

import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.stage.StageStyle;

public class Constants {

    public static String home = System.getProperty("user.home");
    public static final String fileDirectory = home + "/KalpaTaruLite";
    public static final String urlParams =  "http://31.97.230.196:8080/beebox";
    public static final File fileMove64 = new File("C:/Program Files (x86)/KalpaTaruLite/KalpaTaruLite.exe");
    public static final File fileMove32 = new File("C:/Program Files/KalpaTaruLite/KalpaTaruLite.exe");
    public static final String WeightTag = fileDirectory + "/WeightTag.jasper";
    private static final String LICENSE_FILE_NAME = "KalpaTaruLite.KalpaTaruKey";

    private static File canonicalLicenseFile() {
        return new File(home, LICENSE_FILE_NAME);
    }

    public static String currentLicenseFilePath() throws Exception {
        return canonicalLicenseFile().getAbsolutePath();
    }

    private static String safeCurrentLicenseFilePath() {
        try {
            return canonicalLicenseFile().getAbsolutePath();
        } catch (Exception e) {
            System.err.println("Unable to resolve current machine license path: " + e.getMessage());
        }
        return null;
    }

    private static File[] existingLicenseFiles() {
        File homeDir = new File(home);
        File[] existingLicenseFiles = homeDir.listFiles(
                (dir, name) -> name != null
                        && name.endsWith(".KalpaTaruKey")
                        && !name.equalsIgnoreCase(LICENSE_FILE_NAME));

        if (existingLicenseFiles != null && existingLicenseFiles.length > 0) {
            Arrays.sort(existingLicenseFiles, (a, b) -> Long.compare(b.lastModified(), a.lastModified()));
        }
        return existingLicenseFiles;
    }

    public static File resolveLicenseFile() throws Exception {
        File canonicalFile = canonicalLicenseFile();
        if (canonicalFile.exists()) {
            return canonicalFile;
        }

        File[] legacyLicenseFiles = existingLicenseFiles();
        if (legacyLicenseFiles != null && legacyLicenseFiles.length > 0) {
            File latestLegacyFile = legacyLicenseFiles[0];
            try {
                Files.copy(latestLegacyFile.toPath(), canonicalFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
                return canonicalFile;
            } catch (IOException e) {
                System.err.println("Unable to migrate legacy license file: " + e.getMessage());
                return latestLegacyFile;
            }
        }

        String currentPath = safeCurrentLicenseFilePath();
        if (currentPath != null) {
            return new File(currentPath);
        }

        return new File(home + "/KalpaTaruLite.KalpaTaruKey");
    }

    public static String currentdateandtime() throws ParseException {
        String today = "";
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.S");
        Calendar cal = Calendar.getInstance();
        Date todaydate = cal.getTime();
        today = (String) formatter.format(todaydate);
        return today;
    }

    public static String dateTimeConv(String date) throws ParseException {
        SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        SimpleDateFormat outputFormat = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss a");
        Date parsedDate = inputFormat.parse(date);
        String formattedDate = outputFormat.format(parsedDate);
        return formattedDate;
    }

    public static String todayDateZero() {
        DateFormat df = new SimpleDateFormat("yyyy-MM-dd 00:00:00");
        Date dateobj = new Date();
        return String.valueOf(df.format(dateobj));
    }

    public static String todayDatetwle() {
        DateFormat df = new SimpleDateFormat("yyyy-MM-dd 23:59:59");
        Date dateobj = new Date();
        return String.valueOf(df.format(dateobj));
    }

    public static final LocalDate nowLocalDate() {
        String date = new SimpleDateFormat("dd-MM-yyyy").format(Calendar.getInstance().getTime());
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate localDate = LocalDate.parse(date, formatter);
        return localDate;
    }

    public static LocalDate sqlTogetDate(String setdate) {
        try {
            if (!setdate.contentEquals("0000-00-00 00:00:00")) {
                SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                SimpleDateFormat outputFormat = new SimpleDateFormat("dd-MMM-yyyy");
                Date parsedDate = inputFormat.parse(setdate);
                String formattedDate = outputFormat.format(parsedDate);
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
                LocalDate date = LocalDate.parse(formattedDate, formatter);
                return date;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static LocalDate getDate(String setdate) {
        try {
            if (setdate != null) {
                DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
                Date date = format.parse(setdate);
                LocalDateTime conv = LocalDateTime.ofInstant(date.toInstant(), ZoneId.systemDefault());
                LocalDate convDate = conv.toLocalDate();
                return convDate;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static LocalDate getDate(String setdate, String formatString) {
        try {
            DateFormat format = new SimpleDateFormat(formatString);
            Date date = format.parse(setdate);
            LocalDateTime conv = LocalDateTime.ofInstant(date.toInstant(), ZoneId.systemDefault());
            LocalDate convDate = conv.toLocalDate();
            return convDate;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Date setDate(LocalDate localDate) {
        if (localDate != null) {
            Instant instant = Instant.from(localDate.atStartOfDay(ZoneId.systemDefault()));
            return Date.from(instant);
        }
        return null;
    }

    public static String setDateTime(LocalDate localDate) {
        if (localDate != null) {
            Instant instant = Instant.from(localDate.atStartOfDay(ZoneId.systemDefault()));
            Date date = Date.from(instant);
            DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            return dateFormat.format(date).toString();
        }
        return null;
    }

    public static String setSqlDateTime(LocalDate localDate) {
        if (localDate != null) {
            Instant instant = Instant.from(localDate.atStartOfDay(ZoneId.systemDefault()));
            Date date = Date.from(instant);
            DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            return dateFormat.format(date).toString();
        }
        return "";
    }

    public static String setSqlDateTOTime(LocalDate localDate) {
        if (localDate != null) {
            Instant instant = Instant.from(localDate.atStartOfDay(ZoneId.systemDefault()));
            Date date = Date.from(instant);
            DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
            return dateFormat.format(date).toString();
        }
        return "";
    }

    public static String sqlDatetoJavaDate(String date) {
        try {
            if (date != null) {
                SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
                SimpleDateFormat outputFormat = new SimpleDateFormat("yyyy-MM-dd");
                Date parsedDate = inputFormat.parse(date);
                String formattedDate = outputFormat.format(parsedDate);
                return formattedDate;
            }
        } catch (Exception e) {
            return null;
        }
        return null;
    }

    public static String localDate(String receivedDate) {
        if (receivedDate != null) {
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                Date date = simpleDateFormat.parse(receivedDate);
                SimpleDateFormat simpleDateFormatLocal = new SimpleDateFormat("dd-MM-yyyy");
                String receivedDates = simpleDateFormatLocal.format(date);
                return receivedDates;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return receivedDate;
    }

    public static String localDateTime(String receivedDate) {
        if (receivedDate != null && !receivedDate.equalsIgnoreCase("")) {
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                Date date = simpleDateFormat.parse(receivedDate);
                SimpleDateFormat simpleDateFormatLocal = new SimpleDateFormat("dd-MM-yyyy=hh:mm:s a");
                return simpleDateFormatLocal.format(date).toString();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return receivedDate;
    }

    public static String licDateTime(String receivedDate) {
        try {
            if (receivedDate != null && !receivedDate.isEmpty()) {
                SimpleDateFormat inputDateFormat = new SimpleDateFormat("dd-MM-yyyy");
                Date date = inputDateFormat.parse(receivedDate);
                SimpleDateFormat outputDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                return outputDateFormat.format(date);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static String tagId() {
        Random rnd = new Random();
        int number = rnd.nextInt(99999999);
        return String.format("%08d", number);
    }

    public static String setYesOrNo(String values) {
        String value = "";
        if (values.equalsIgnoreCase("Yes")) {
            value = "Y";
        } else if (values.equalsIgnoreCase("No")) {
            value = "N";
        } else if (values.equalsIgnoreCase("Full day")) {
            value = "1.0";
        } else if (values.equalsIgnoreCase("Half day")) {
            value = "0.5";
        }
        return value;
    }

    public static String setYesNo(String values) {
        String value = "";
        if (values.equalsIgnoreCase("Yes")) {
            value = "1";
        } else if (values.equalsIgnoreCase("No")) {
            value = "0";
        }
        return value;
    }

    public static String getYesNo(String values) {
        String value = "";
        if (values.equalsIgnoreCase("1")) {
            value = "Yes";
        } else if (values.equalsIgnoreCase("0")) {
            value = "No";
        }
        return value;
    }

    public static String getYesOrNo(String values) {
        String value = "";
        if (values.equalsIgnoreCase("Y")) {
            value = "Yes";
        } else if (values.equalsIgnoreCase("N")) {
            value = "No";
        } else if (values.equalsIgnoreCase("1.0")) {
            value = "Full day";
        } else if (values.equalsIgnoreCase("0.5")) {
            value = "Half day";
        }
        return value;
    }

    public static boolean confirmAlert() {
        ButtonType buttonTypeYes = new ButtonType("Yes", ButtonBar.ButtonData.OK_DONE);
        ButtonType buttonTypeNo = new ButtonType("No", ButtonBar.ButtonData.CANCEL_CLOSE);
        Alert alert = new Alert(Alert.AlertType.NONE, "Are you sure you want to delete the selected record ?", buttonTypeNo, buttonTypeYes);
        alert.setTitle("");
        alert.initStyle(StageStyle.UTILITY);
        Button button1 = (Button) alert.getDialogPane().lookupButton(buttonTypeYes);
        button1.setDefaultButton(false); // ***set default to false***
        Button button2 = (Button) alert.getDialogPane().lookupButton(buttonTypeNo);
        button1.setOnKeyReleased(event -> {
            if (event.getCode() == KeyCode.ENTER)
                alert.setResult(buttonTypeYes);
        });
        button2.setOnKeyReleased(event -> {
            if (event.getCode() == KeyCode.ENTER)
                alert.setResult(buttonTypeNo);
        });
        alert.showAndWait();
        return alert.getResult() == buttonTypeYes;
    }

    public static boolean confirmAlert(String message) {
        ButtonType buttonTypeYes = new ButtonType("Yes", ButtonBar.ButtonData.OK_DONE);
        ButtonType buttonTypeNo = new ButtonType("No", ButtonBar.ButtonData.CANCEL_CLOSE);
        Alert alert = new Alert(Alert.AlertType.NONE, message, buttonTypeNo, buttonTypeYes);
        alert.setTitle("");
        alert.initStyle(StageStyle.UTILITY);
        Button button1 = (Button) alert.getDialogPane().lookupButton(buttonTypeYes);
        button1.setDefaultButton(false); // ***set default to false***
        Button button2 = (Button) alert.getDialogPane().lookupButton(buttonTypeNo);
        button1.setOnKeyReleased(event -> {
            if (event.getCode() == KeyCode.ENTER)
                alert.setResult(buttonTypeYes);
        });
        button2.setOnKeyReleased(event -> {
            if (event.getCode() == KeyCode.ENTER)
                alert.setResult(buttonTypeNo);
        });
        alert.showAndWait();
        return alert.getResult() == buttonTypeYes;
    }

    /* * ------------- Start Validations------------- * */
    public static boolean validate(String field, String value, String pattern, Label errormgs) {
        if (!value.isEmpty()) {
            Pattern p = Pattern.compile(pattern);
            Matcher m = p.matcher(value);
            if (m.find() && m.group().equals(value)) {
                return true;
            } else {
                validationAlert(field, false, errormgs);
                return false;
            }
        } else {
            validationAlert(field, true, errormgs);
            return false;
        }
    }

    public static boolean emptyValidation(String field, boolean empty, Label errormgs) {
        if (!empty) {
            return true;
        } else {
            validationAlert(field, true, errormgs);
            return false;
        }
    }

    public static void validationAlert(String field, boolean empty, Label errormgs) {
        errormgs.setStyle("-fx-text-fill: red;");
        if (field.equals("Status"))
            errormgs.setText("Please Select " + field);
        else {
            if (empty)
                errormgs.setText("Please Enter " + field);
            else
                errormgs.setText("Please Enter Valid " + field);
        }
    }
    /* * ------------- End Validations------------- * */

    public static String getRandomNumberString() {
        Random rnd = new Random();
        int number = rnd.nextInt(999999);
        return String.format("%06d", number);
    }

    public void excelBtn(Button excelbtn) {
        Image excel = new Image(getClass().getResourceAsStream("/com/jewellery/module/media/sheets.png"));
        excelbtn.setStyle("-fx-background-color: transparent;");
        ImageView iv = new ImageView();
        iv.setImage(excel);
        iv.setFitWidth(30);
        iv.setPreserveRatio(true);
        iv.setSmooth(true);
        iv.setCache(true);
        excelbtn.setGraphic(iv);
    }

    public void pdfBtn(Button pdfbtn) {
        Image pdf = new Image(getClass().getResourceAsStream("/com/jewellery/module/media/pdf.png"));
        pdfbtn.setStyle("-fx-background-color: transparent;");
        ImageView ivf = new ImageView();
        ivf.setImage(pdf);
        ivf.setFitWidth(30);
        ivf.setPreserveRatio(true);
        ivf.setSmooth(true);
        ivf.setCache(true);
        pdfbtn.setGraphic(ivf);
    }

    public void editBtn(Button btnEdit) {
        Image imgEdit = new Image(getClass().getResourceAsStream("/com/jewellery/module/media/edit.png"));
        btnEdit.setStyle("-fx-background-color: transparent;");
        ImageView ivf = new ImageView();
        ivf.setImage(imgEdit);
        ivf.setFitWidth(30);
        ivf.setPreserveRatio(true);
        ivf.setSmooth(true);
        ivf.setCache(true);
        btnEdit.setGraphic(ivf);
    }

    public void deleteBtn(Button btnDelete) {
        Image imgDelete = new Image(getClass().getResourceAsStream("/com/jewellery/module/media/delete.png"));
        btnDelete.setStyle("-fx-background-color: transparent;");
        ImageView iv = new ImageView();
        iv.setImage(imgDelete);
        iv.setPreserveRatio(true);
        iv.setSmooth(true);
        iv.setCache(true);
        btnDelete.setGraphic(iv);
    }

    public static int intcheckNull(String inputString) {
        int checkNull = 0;
        if (inputString == null) {
            checkNull = 0;
            return checkNull;
        } else if (inputString.equals("")) {
            return checkNull;
        }
        return Integer.parseInt(inputString);
    }

    public static double roundTwoDecimals(double d) {
        DecimalFormat twoDForm = new DecimalFormat("#.##");
        return Double.valueOf(twoDForm.format(d));
    }

    public static double roundThreeDecimals(double d) {
        DecimalFormat twoDForm = new DecimalFormat("#.###");
        return Double.valueOf(twoDForm.format(d));
    }

    public static String setPOrS(String values) {
        String value = "";
        if (values.equalsIgnoreCase("Primary")) {
            value = "P";
        } else if (values.equalsIgnoreCase("Secondary")) {
            value = "S";
        }
        return value;
    }

    public static String getPOrS(String values) {
        String value = "";
        if (values.equalsIgnoreCase("P")) {
            value = "Primary";
        } else if (values.equalsIgnoreCase("S")) {
            value = "Secondary";
        }
        return value;
    }

    public static String percentageAppender(String getPercentage) {
        if (!getPercentage.contains(".")) {
            getPercentage = getPercentage + ".0";
        } else {
            String temp = getPercentage.substring(getPercentage.indexOf('.') + 1);
            if (temp.length() == 0) {
                getPercentage = getPercentage + "0";
            }
            if (temp.length() > 1) {
                getPercentage = getPercentage.substring(0, getPercentage.indexOf('.') + 2);
            }
        }
        if (getPercentage.equals(".0")) {
            getPercentage = "";
        }
        return getPercentage;
    }

    public static String gramAppenderWithoutG(String getGrams) {
        if (!getGrams.contains(".")) {
            getGrams = getGrams + ".000";
        } else {
            String temp = getGrams.substring(getGrams.indexOf('.') + 1);
            if (temp.length() == 0) {
                getGrams = getGrams + "00";
            }
            if (temp.length() == 1) {
                getGrams = getGrams + "00";
            }
            if (temp.length() == 2) {
                getGrams = getGrams + "00";
            }
            if (temp.length() == 3) {
                getGrams = getGrams + "0";
            }
            if (temp.length() > 4) {
                getGrams = getGrams.substring(0, getGrams.indexOf('.') + 5);
            }
        }
        if (getGrams.equals(".0000")) {
            getGrams = "";
        }
        return getGrams;
    }

    public static String rsAppenderWithout(String getGrams) {
        if (!getGrams.contains(".")) {
            getGrams = getGrams + ".00";
        } else {
            String temp = getGrams.substring(getGrams.indexOf('.') + 1);
            if (temp.length() == 0) {
                getGrams = getGrams + "00";
            }
            if (temp.length() == 1) {
                getGrams = getGrams + "00";
            }
            if (temp.length() == 2) {
                getGrams = getGrams + "00";
            }
            if (temp.length() == 3) {
                getGrams = getGrams + "0";
            }
            if (temp.length() > 4) {
                getGrams = getGrams.substring(0, getGrams.indexOf('.') + 5);
            }
        }
        if (getGrams.equals(".00")) {
            getGrams = "";
        }
        return getGrams;
    }

    public static String gramRoundOff(String getGrams) {
        String temp = getGrams.substring(getGrams.indexOf('.') + 1);
        if (getGrams.contains(".")) {
            if (temp.length() == 0) {
                getGrams = getGrams + "000";
            }
            if (temp.length() == 1) {
                getGrams = getGrams + "00";
            }
            if (temp.length() == 2) {
                getGrams = getGrams + "0";
            }
        } else {
            getGrams = getGrams + ".000";
        }
        return getGrams;
    }

    public static String rupeeRoundOff(String getRupee) {
        String temp = getRupee.substring(getRupee.indexOf('.') + 1);
        if (temp.length() == 0) {
            getRupee = getRupee + "00";
        }
        if (temp.length() == 1) {
            getRupee = getRupee + "0";
        }
        return getRupee;
    }

    // Empty Or 0 Replace the values
    public static String getReplaceValues(String getDecimal) {
        String setValues = ((getDecimal != null) && !getDecimal.equals("")) ? getDecimal : "0";
        return setValues;
    }

    public static String setReplaceValues(String getvalues) {
        if (getvalues != null) {
            if (getvalues.equalsIgnoreCase("0")) {
                return getvalues.replace("0", "");
            }
            return getvalues;
        }
        return getvalues;
    }

    public static String getSelectValues(String select) {
        String setValues = ((select != null) && !select.equalsIgnoreCase("select")) ? select : "";
        return setValues;
    }

    public static String getRandomNumberString(int length) {

        Random rnd = new Random();
        String return_val = "";
        int number = 0;

        if (length == 9) {
            number = rnd.nextInt(999999999);
            return_val = String.format("%09d", number);
        }
        if (length == 8) {
            number = rnd.nextInt(99999999);
            return_val = String.format("%08d", number);
        }
        if (length == 7) {
            number = rnd.nextInt(9999999);
            return_val = String.format("%07d", number);
        }
        if (length == 6) {
            number = rnd.nextInt(999999);
            return_val = String.format("%06d", number);
        }
        if (length == 5) {
            number = rnd.nextInt(99999);
            return_val = String.format("%05d", number);
        }
        if (length == 4) {
            number = rnd.nextInt(9999);
            return_val = String.format("%04d", number);
        }
        if (length == 3) {
            number = rnd.nextInt(999);
            return_val = String.format("%03d", number);
        }
        return return_val;
    }

    public static LocalDate getDateFormatY1(String setdate) {
        try {
            DateFormat format = new SimpleDateFormat("yyyy-MM-dd");
            Date date = format.parse(setdate);
            LocalDateTime conv = LocalDateTime.ofInstant(date.toInstant(), ZoneId.systemDefault());
            LocalDate convDate = conv.toLocalDate();
            return convDate;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean print(String fileName, Map<String, Object> parameters) throws JRException {
        JasperPrint jasperPrint = JasperFillManager.fillReport(fileName, parameters, new JREmptyDataSource());
        String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        String uniqueFileName = "filename_" + timestamp + ".pdf";
        String filePath = System.getProperty("user.home") + File.separator + "Downloads" + File.separator + uniqueFileName;
        JasperExportManager.exportReportToPdfFile(jasperPrint, filePath);
        boolean isPrinted = JasperPrintManager.printReport(jasperPrint, false);
        return isPrinted;
    }

    public static boolean dateCompareTo(String sqlDate) throws ParseException {
        if (sqlDate != null) {
            Date date = new Date();
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
            String todayDate = formatter.format(date);
            SimpleDateFormat sdfo = new SimpleDateFormat("yyyy-MM-dd");
            Date todayDatetemp = sdfo.parse(todayDate);
            Date sqlDatetemp = sdfo.parse(sqlDate);
            if (sqlDatetemp.before(todayDatetemp)) {
                return true;
            }
        } else {
            return true;
        }
        return false;
    }

    public static void localErrorMessageLable(String message, String localErrorDescription, Label errormgs) {
        errormgs.setText(message);
        errormgs.setStyle("-fx-text-fill: red;");
    }

    public boolean isValid(String s) {
        Pattern p = Pattern.compile("(0/91)?[5-9][0-9]{9}");
        Matcher m = p.matcher(s);
        return (m.find() && m.group().equals(s));
    }

    public boolean isValidCustomerId(String s) {
        Pattern p = Pattern.compile("^[0-9a-zA-Z]+$");
        Matcher m = p.matcher(s);
        return (m.find() && m.group().equals(s));
    }

    public static double calculatePercentage(double obtained, double total) {
        return total > 0 ? obtained * 100 / total : 0;
    }

    public static String getSystemMotherBoardSerialNumber() {
        try {
            String OSName = System.getProperty("os.name");
            if (OSName.contains("Windows")) {
                return (getWindowsMotherboardSerialNumber());
            }
        } catch (Exception E) {
            System.err.println("System MotherBoard Exp : " + E.getMessage());
            return null;
        }
        return null;
    }

    private static String getWindowsMotherboardSerialNumber() {
        String result = "";
        try {
            File file = File.createTempFile("realhowto", ".vbs");
            file.deleteOnExit();
            FileWriter fw = new java.io.FileWriter(file);
            String vbs = "Set objWMIService = GetObject(\"winmgmts:\\\\.\\root\\cimv2\")\n" + "Set colItems = objWMIService.ExecQuery _ \n" + "   (\"Select * from Win32_BaseBoard\") \n" + "For Each objItem in colItems \n" + "    Wscript.Echo objItem.SerialNumber \n" + "    exit for  ' do the first cpu only! \n" + "Next \n";
            fw.write(vbs);
            fw.close();
            Process p = Runtime.getRuntime().exec("cscript //NoLogo " + file.getPath());
            BufferedReader input = new BufferedReader(new InputStreamReader(p.getInputStream()));
            String line;
            while ((line = input.readLine()) != null) {
                result += line;
            }
            input.close();
        } catch (Exception E) {
            System.err.println("Windows MotherBoard Exp : " + E.getMessage());
        }
        return result.trim();
    }

    public static String hddSerialNumber() throws IOException, InterruptedException {
        String sc = "cmd /c" + "wmic diskdrive get serialnumber";
        Process phd = Runtime.getRuntime().exec(sc);
        phd.waitFor();
        BufferedReader reader = new BufferedReader(new InputStreamReader(phd.getInputStream()));
        String linehd;
        StringBuilder sb = new StringBuilder();
        while ((linehd = reader.readLine()) != null) {
            sb.append(linehd);
        }
        return sb.substring(sb.toString().lastIndexOf("r") + 1).trim();
    }

    public static String macAddress() throws IOException {
        Process p = Runtime.getRuntime().exec("getmac /fo csv /nh");
        java.io.BufferedReader in = new java.io.BufferedReader(new java.io.InputStreamReader(p.getInputStream()));
        String line;
        line = in.readLine();
        String[] result = line.split(",");
        return result[0].replace('"', ' ').trim();
    }

    public static String hostName() throws UnknownHostException {
        java.net.InetAddress localMachine = java.net.InetAddress.getLocalHost();
        return localMachine.getHostName();
    }

    @SuppressWarnings("unchecked")
    public static boolean licenseUser() {
        try {
            JSONObject requestParam = new JSONObject();
            requestParam.put("licenseKey", Constants.propertiesFile().getProperty("license"));
            requestParam.put("productCode","KL");
            requestParam.put("motherbordId", Constants.getSystemMotherBoardSerialNumber());
            requestParam.put("harddriveId", Constants.hddSerialNumber());
            requestParam.put("macAddressId", Constants.macAddress());
            requestParam.put("machineName", Constants.hostName());
            // (requestParam);
            URL url = new URL(Constants.urlParams + "/userLimits/signin");
            byte[] postDataBytes = requestParam.toString().getBytes("UTF-8");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setRequestProperty("Content-Length", String.valueOf(postDataBytes.length));
            conn.setDoOutput(true);
            conn.setConnectTimeout(15 * 1000);
            conn.getOutputStream().write(postDataBytes);
            Reader in = new BufferedReader(new InputStreamReader(conn.getInputStream(), "UTF-8"));
            StringBuilder data = new StringBuilder();
            for (int c; (c = in.read()) >= 0;) {
                data.append((char) c);
            }
            String intentData = data.toString();
            JSONObject object = new JSONObject(intentData);
            System.out.println("Login Response :"+object);
            int keyStatus = object.optInt("KeyStatus", -1);
            System.out.println("keyStatus :"+keyStatus);
            return keyStatus == 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @SuppressWarnings("unchecked")
    public static boolean licensExpiry() {
        try {
            String localLicenseKey = Constants.propertiesFile().getProperty("license");
            JSONObject requestParam = new JSONObject();
            requestParam.put("licenseKey", localLicenseKey);
            requestParam.put("productCode","KL");
            requestParam.put("motherbordId", Constants.getSystemMotherBoardSerialNumber());
            requestParam.put("harddriveId", Constants.hddSerialNumber());
            requestParam.put("macAddressId", Constants.macAddress());
            requestParam.put("machineName", Constants.hostName());
            // (requestParam);
            URL url = new URL(Constants.urlParams + "/userLimits/signin");
            byte[] postDataBytes = requestParam.toString().getBytes("UTF-8");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setRequestProperty("Content-Length", String.valueOf(postDataBytes.length));
            conn.setConnectTimeout(15 * 10000000);
            conn.setDoOutput(true);
            conn.getOutputStream().write(postDataBytes);
            Reader in = new BufferedReader(new InputStreamReader(conn.getInputStream(), "UTF-8"));
            StringBuilder data = new StringBuilder();
            for (int c; (c = in.read()) >= 0;) {
                data.append((char) c);
            }
            String intentData = data.toString();
            JSONObject object = new JSONObject(intentData);
            JSONObject objectParams = object.getJSONObject("response");
            System.out.println("objectParams for license Expiry Method ;" + objectParams);
            if (object.getInt("statusCode") == 200) {
                File file = resolveLicenseFile();
                String propertiesLic = file.getAbsolutePath();

                if (!file.exists()) {
                    System.err.println("The file does not exist: " + propertiesLic);
                    return false;
                }

                if (!file.canRead() || !file.canWrite()) {
                    System.err.println("The file cannot be read or written: " + propertiesLic);
                    return false;
                }

                Properties properties = new Properties();
                String newExpiryEncrypted = EncryptionDecryptionAES.encrypt(Constants.licDateTime(objectParams.getString("expiryDate")));
                String newYesterdayEncrypted = EncryptionDecryptionAES.encrypt(Constants.currentdateandtime());

                try (FileInputStream inputStream = new FileInputStream(file)) {
                    properties.load(inputStream);
                }

                String existingLicense = properties.getProperty("license", "");
                String existingExpiry = properties.getProperty("expirydate", "");
                String existingYesterday = properties.getProperty("yesterday", "");

                boolean refreshYesterday = shouldRefreshYesterday(existingYesterday);
                boolean shouldWrite = !localLicenseKey.equals(existingLicense)
                        || !newExpiryEncrypted.equals(existingExpiry)
                        || refreshYesterday;

                if (!shouldWrite) {
                    return true;
                }

                try (FileOutputStream outputStream = new FileOutputStream(file)) {
                    properties.setProperty("license", localLicenseKey);
                    properties.setProperty("yesterday", refreshYesterday ? newYesterdayEncrypted : existingYesterday);
                    properties.setProperty("expirydate", newExpiryEncrypted);
                    properties.store(outputStream, "Create Section");
                } catch (FileNotFoundException e) {
                    System.err.println("File not found: " + e.getMessage());
                    e.printStackTrace();
                }
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    private static boolean shouldRefreshYesterday(String encryptedYesterday) {
        try {
            if (encryptedYesterday == null || encryptedYesterday.trim().isEmpty()) {
                return true;
            }

            String decryptedYesterday = EncryptionDecryptionAES.decrypt(encryptedYesterday);
            LocalDate storedDate = getDate(decryptedYesterday, "yyyy-MM-dd HH:mm:ss.S");
            return storedDate == null || !nowLocalDate().equals(storedDate);
        } catch (Exception e) {
            return true;
        }
    }

    public static JSONObject createJSONObject(String jsonString) {
        JSONObject jsonObject = new JSONObject();
        JSONParser jsonParser = new JSONParser();
        if ((jsonString != null) && !(jsonString.isEmpty())) {
            try {
                jsonObject = (JSONObject) jsonParser.parse(jsonString);
            } catch (org.json.simple.parser.ParseException e) {
                e.printStackTrace();
            }
        }
        return jsonObject;
    }

    public static Properties propertiesFile() throws Exception {
        FileInputStream fis = null;
        Properties prop = null;
        try {
            File licenseFile = resolveLicenseFile();
            fis = new FileInputStream(licenseFile);
            prop = new Properties();
            prop.load(fis);
        } catch (FileNotFoundException fnfe) {
            fnfe.printStackTrace();
        } catch (IOException ioe) {
            ioe.printStackTrace();
        } finally {
            if (fis != null) {
                fis.close();
            }
        }
        return prop;
    }

    public static int compareDate() {
        try {
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

            // Decrypt and parse 'yesterday' and 'expirydate'
            Date yesterday = formatter.parse(EncryptionDecryptionAES.decrypt(Constants.propertiesFile().getProperty("yesterday")));
            Date expirydate = formatter.parse(EncryptionDecryptionAES.decrypt(Constants.propertiesFile().getProperty("expirydate")));

            // Get today's date

            Calendar cal = Calendar.getInstance();
            cal.set(Calendar.HOUR_OF_DAY, 0);
            cal.set(Calendar.MINUTE, 0);
            cal.set(Calendar.SECOND, 0);
            cal.set(Calendar.MILLISECOND, 0);
//            Date todaydate =Constants.nowLocalDate();
            Date todaydate= new Date();

            System.out.println("Yesterday Date: " + formatter.format(yesterday));
            System.out.println("Today Date: " + formatter.format(todaydate));
            System.out.println("Expiry Date: " + formatter.format(expirydate));

            // Check if system date is tampered
            if (todaydate.before(yesterday)) {
                System.out.println("System date tampered!");
                return -2; // Indicate date tampering
            }

            // Check if the license is expired
            if (todaydate.after(expirydate)) {
                System.out.println("License expired!");
                return 1; // Indicate license expired
            }

            // Valid date
            return -1; // License is valid

        } catch (Exception e) {
            return -4; // Default to indicating license expired on exception
        }
    }
    public static boolean isExists() {
        try {
            File licenseFile = resolveLicenseFile();
            return licenseFile.exists();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public static void setHiddenAttrib(Path filePath) {
        try {
            Files.readAttributes(filePath, DosFileAttributes.class);
            Files.setAttribute(filePath, "dos:hidden", true);
            Files.readAttributes(filePath, DosFileAttributes.class);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void export(String filename, String sheetname, String sheetheader) throws Exception {
        String excelFilePath = System.getProperty("user.home") + File.separator + "Downloads" + File.separator + filename + ".xlsx";
        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet = workbook.createSheet(sheetname);
        XSSFCellStyle cellStyle = workbook.createCellStyle();
        writeHeaderLine(sheet, cellStyle, sheetheader);
        FileOutputStream outputStream = new FileOutputStream(excelFilePath);
        workbook.write(outputStream);
        workbook.close();
        outputStream.close();
    }

    public static void writeHeaderLine(XSSFSheet sheet, XSSFCellStyle ss, String sheetheader) {
        String[] cellHeads = sheetheader.split(",");
        Cell headerCell;
        Row headerRow = sheet.createRow(0);
        for (int i = 0; i < cellHeads.length; i++) {
            headerCell = headerRow.createCell(i);
            String strHead = cellHeads[i];
            headerCell.setCellValue(strHead);
            headerCell.setCellStyle(ss);
        }
    }
}

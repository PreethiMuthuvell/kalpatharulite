package kalpatarulite;


import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.net.URL;
import java.time.LocalDate;
import java.util.*;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.input.KeyEvent;
import javafx.stage.FileChooser;

public class TagController implements Initializable {

    @FXML
    private TextField tagNumber;

    @FXML
    private TextField tagGrossWt;

    @FXML
    private TextField tagStoneWt;

    @FXML
    private TextField tagKundanWt;

    @FXML
    private TextField tagPearlWt;

    @FXML
    private TextField tagNetWt;

    @FXML
    private TextField tagHUID;

    @FXML
    private TextField tagPurity;

    @FXML
    private TextField tagBeadsWt;

    @FXML
    private TextField tagEmeraldWt;

    @FXML
    private TextField tagRubyWt;

    @FXML
    private TextField tagWsadWt;

    @FXML
    private TextField tagNumber2;

    @FXML
    private TextField tagGrossWt2;

    @FXML
    private TextField tagStoneWt2;

    @FXML
    private TextField tagBeadsWt2;

    @FXML
    private TextField tagPearlWt2;

    @FXML
    private TextField tagEmeraldWt2;

    @FXML
    private TextField tagRubyWt2;

    @FXML
    private TextField tagKundanWt2;

    @FXML
    private TextField tagWsadWt2;

    @FXML
    private TextField tagNetWt2;

    @FXML
    private TextField tagHUID2;

    @FXML
    private TextField tagPurity2;

    @FXML
    private Button print;

    @FXML
    private Button tagReset;

    @FXML
    private TextField rNumber;

    @FXML
    private TextField rGrossWt;

    @FXML
    private TextField rStoneWt;

    @FXML
    private TextField rKundanWt;

    @FXML
    private TextField rPearlWt;
    @FXML
    private TextField rBeadsWt;

    @FXML
    private TextField rCoralWt;

    @FXML
    private TextField rEmeraldWt;
    @FXML
    private TextField rRubyWt;
    @FXML
    private TextField rWsadWt;

    @FXML
    private TextField rNetWt;

    @FXML
    private TextField rHUID;

    @FXML
    private TextField rPurity;

    @FXML
    private Button reprint;

    @FXML
    private Button reprintReset;

    @FXML
    private Button tagTemplate;

    @FXML
    private Button tagBulkPrint;

    @FXML
    private TextField companyCode;

    @FXML
    private TextField prefix;

    @FXML
    private ComboBox<String> tagDigit;

    @FXML
    private Label reduceStoneWtLable;

    @FXML
    private ComboBox<String> reduceStoneWt;

    @FXML
    private Button reset;

    @FXML
    private Label error;

    @FXML
    private TextField laserCarat;

    @FXML
    private TextField laserPurity;

    @FXML
    private TextField laserHUID;

    @FXML
    private TextField laserPrefixJobId;

    @FXML
    private TextField laserTagno;

    @FXML
    private Button generatePrint;

    @FXML
    private Button laserReset;

    @FXML
    private Button laserTemplate;

    @FXML
    private Button laserBulkUpload;

    @FXML
    private Label errorLaserMaking;
    @FXML
    private TextField tagCoralWt;

    @FXML
    private TextField tagCoralWt2;


    Constants constants = new Constants();

    private static final String home = System.getProperty("user.home");

    @FXML
    void reset(ActionEvent event) {
        resetCompany();
    }

    private void resetCompany() {
        companyCode.clear();
        prefix.setText("A");
        tagDigit.getSelectionModel().select("6");
        error.setText("");
        reduceStoneWt.getSelectionModel().select("Yes");
        tagNumber.setText(prefix.getText() + Constants.getRandomNumberString(Integer.parseInt(tagDigit.getSelectionModel().getSelectedItem())));
    }

    @FXML
    void handle(KeyEvent event) {
        final KeyCombination keyCtrlENTER = new KeyCodeCombination(KeyCode.ENTER, KeyCombination.CONTROL_DOWN);

        if (event.getCode().equals(KeyCode.F1)) {
            if (Constants.emptyValidation("Tag Gross Wt", tagGrossWt.getText().isEmpty(), error) && Constants.emptyValidation("Tag Net Wt", tagNetWt.getText().isEmpty(), error)) {
                print();
            }
            if (Constants.emptyValidation("Carat", laserCarat.getText().isEmpty(), errorLaserMaking) && Constants.emptyValidation("Purity", laserPurity.getText().isEmpty(), errorLaserMaking) && Constants.emptyValidation("laser HUID", laserHUID.getText().isEmpty(), errorLaserMaking)) {
                generatePrint();
            }

        }
        if (event.getCode().equals(KeyCode.F2)) {
            if (Constants.emptyValidation("Re Tag No", rNumber.getText().isEmpty(), error) && Constants.emptyValidation("Re Gross Wt", rGrossWt.getText().isEmpty(), error) && Constants.emptyValidation("Re Net Wt", rNetWt.getText().isEmpty(), error)) {
                reprint();
            }
        }

        if (event.getCode().equals(KeyCode.F3)) {
            tagReset();
            laserReset();
        }

        if (event.getCode().equals(KeyCode.F4)) {
            reprintReset();
        }

        if (event.getCode().equals(KeyCode.F5)) {
            tagTemplate();
        }

        if (event.getCode().equals(KeyCode.F6)) {
            resetCompany();
        }

        if (event.getCode().equals(KeyCode.F7)) {
            tagBulkPrint();
        }

        if (event.getCode().equals(KeyCode.F8)) {
            laserTemplate();
        }

        if (event.getCode().equals(KeyCode.F9)) {
            laserBulkUpload();
        }

        if (keyCtrlENTER.match(event)) {
            SerialPortRead simpleRead = new SerialPortRead();
            simpleRead.run();
            tagGrossWt.setText(SerialPortRead.getData().toString());
        }

    }

    @FXML
    void tagTemplate(ActionEvent event) {
        tagTemplate();
    }

    private void tagTemplate() {
        try {
            Constants.export("Tag Template", "Tag Template", "Tag Number,Gross Wt,Stone Wt,Beads Wt,Kundan Wt,Pearl Wt,Emerald Wt,Ruby Wt,WS/AD Wt,Coral Wt,Net Wt,HUID,Company Code");
            error.setStyle("-fx-font-size: 15; -fx-text-fill: Green; -fx-font-weight: Bold;");
            error.setText("Please Check The Download Folder");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void tagBulkPrint(ActionEvent event) {
        tagBulkPrint();
    }

    private void tagBulkPrint() {
        try {
            FileChooser fileChooser = new FileChooser();
            File file = fileChooser.showOpenDialog(null);
            error.setText("");
            if (file != null) {
                FileInputStream fis = new FileInputStream(file);
                XSSFWorkbook wb = new XSSFWorkbook(fis);
                XSSFSheet sheet = wb.getSheetAt(0);
                Iterator<Row> itr = sheet.iterator();
                int rowCount = 0;
                Map<String, Object> parameters = new HashMap<>();
                List<Map<String, Object>> rowDataList = new ArrayList<>();
                while (itr.hasNext()) {
                    Row row = itr.next();
                    Iterator<Cell> cellIterator = row.cellIterator();
                    int i = 0;
                    if (rowCount >= 1) {
                        Map<String, Object> rowParameters = new HashMap<>();
                        while (cellIterator.hasNext()) {
                            Cell cell = cellIterator.next();
                            Object tempCellValue = "";
                            switch (cell.getCellTypeEnum()) {
                                case NUMERIC:
                                    tempCellValue = cell.getNumericCellValue();
                                    break;
                                case STRING:
                                    tempCellValue = cell.getStringCellValue();
                                    break;
                                default:
                                    break;
                            }
                            if (rowCount % 2 != 0) {
                                if (i == 0) {
                                    rowParameters.put("tagNo", !tempCellValue.toString().isEmpty() ? tempCellValue.toString().replace(".0", "") : "");
                                } else if (i == 1) {
                                    rowParameters.put("grossWt", !tempCellValue.toString().isEmpty() ?  Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(Double.parseDouble(tempCellValue.toString())))) : "");
                                } else if (i == 2) {
                                    rowParameters.put("stoneWt", !tempCellValue.toString().isEmpty() ? Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(Double.parseDouble(tempCellValue.toString())))) : "");
                                }  else if (i == 3) {
                                    rowParameters.put("beadsWt", !tempCellValue.toString().isEmpty() ?Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(Double.parseDouble(tempCellValue.toString())))) : "");
                                } else if (i == 4) {
                                    rowParameters.put("kundanWt", !tempCellValue.toString().isEmpty() ? Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(Double.parseDouble(tempCellValue.toString())))) : "");
                                } else if (i == 5) {
                                    rowParameters.put("pearlWt", !tempCellValue.toString().isEmpty() ?  Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(Double.parseDouble(tempCellValue.toString())))): "");
                                } else if (i == 6) {
                                    rowParameters.put("emeraldWt", !tempCellValue.toString().isEmpty() ? Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(Double.parseDouble(tempCellValue.toString())))) : "");
                                } else if (i == 7) {
                                    rowParameters.put("rubyWt", !tempCellValue.toString().isEmpty() ? Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(Double.parseDouble(tempCellValue.toString())))) : "");
                                }
                                else if (i == 8) {
                                    rowParameters.put("wsadWt", !tempCellValue.toString().isEmpty() ? Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(Double.parseDouble(tempCellValue.toString())))) : "");
                                }
                                else if (i == 9) {
                                    rowParameters.put("coralWt", !tempCellValue.toString().isEmpty() ? Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(Double.parseDouble(tempCellValue.toString())))) : "");
                                }
                                else if (i == 10) {
//                                    rowParameters.put("netWt", !tempCellValue.toString().isEmpty() ? tempCellValue.toString().replace(".0", "") : "");
                                    double grossWt = Double.parseDouble(rowParameters.get("grossWt").toString());
                                    double stoneWt = Double.parseDouble(rowParameters.get("stoneWt").toString());
                                    double beadsWt = Double.parseDouble(rowParameters.get("beadsWt").toString());
                                    double kundanWt = Double.parseDouble(rowParameters.get("kundanWt").toString());
                                    double pearlWt = Double.parseDouble(rowParameters.get("pearlWt").toString());
                                    double emeraldWt = Double.parseDouble(rowParameters.get("emeraldWt").toString());
                                    double rubyWt = Double.parseDouble(rowParameters.get("rubyWt").toString());
                                    double wsadWt = Double.parseDouble(rowParameters.get("wsadWt").toString());
                                    double coralWt = Double.parseDouble(rowParameters.get("coralWt").toString());
                                    double netWt = grossWt - (stoneWt + beadsWt + kundanWt + pearlWt + emeraldWt + rubyWt + wsadWt+coralWt);
                                    rowParameters.put("netWt", Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(netWt))));
                                }
                                else if (i == 11) {
                                    rowParameters.put("huid", !tempCellValue.toString().isEmpty() ? tempCellValue.toString().replace(".0", "") : "");
                                }
                                else if (i == 12) {
                                    rowParameters.put("companyCode", !tempCellValue.toString().isEmpty() ? tempCellValue.toString().replace(".0", "") : "");
                                }
                                rowParameters.put("tagType", "");
                            } else {
                                if (i == 0) {
                                    rowParameters.put("tagNo2", !tempCellValue.toString().isEmpty() ? tempCellValue.toString().replace(".0", "") : "");
                                } else if (i == 1) {
                                    rowParameters.put("grossWt2", !tempCellValue.toString().isEmpty() ? Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(Double.parseDouble(tempCellValue.toString())))) : "");
                                } else if (i == 2) {
                                    rowParameters.put("stoneWt2", !tempCellValue.toString().isEmpty() ? Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(Double.parseDouble(tempCellValue.toString())))) : "");
                                } else if (i == 3) {
                                    rowParameters.put("beadsWt2", !tempCellValue.toString().isEmpty() ? Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(Double.parseDouble(tempCellValue.toString())))) : "");
                                } else if (i == 4) {
                                    rowParameters.put("kundanWt2", !tempCellValue.toString().isEmpty() ? Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(Double.parseDouble(tempCellValue.toString())))) : "");
                                } else if (i == 5) {
                                    rowParameters.put("pearlWt2", !tempCellValue.toString().isEmpty() ?  Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(Double.parseDouble(tempCellValue.toString())))) : "");
                                } else if (i == 6) {
                                    rowParameters.put("emeraldWt2", !tempCellValue.toString().isEmpty() ? Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(Double.parseDouble(tempCellValue.toString())))) : "");
                                } else if (i == 7) {
                                    rowParameters.put("rubyWt2", !tempCellValue.toString().isEmpty() ? Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(Double.parseDouble(tempCellValue.toString())))): "");
                                }
                                else if (i == 8) {
                                    rowParameters.put("wsadWt2", !tempCellValue.toString().isEmpty() ?Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(Double.parseDouble(tempCellValue.toString())))) : "");
                                }
                                else if (i == 9) {
                                    rowParameters.put("coralWt2", !tempCellValue.toString().isEmpty() ? Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(Double.parseDouble(tempCellValue.toString())))) : "");
                                }
                                else if (i == 10) {
//                                    rowParameters.put("netWt2", !tempCellValue.toString().isEmpty() ? tempCellValue.toString().replace(".0", "") : "");
                                    double grossWt2 = Double.parseDouble(rowParameters.get("grossWt2").toString());
                                    double stoneWt2 = Double.parseDouble(rowParameters.get("stoneWt2").toString());
                                    double beadsWt2 = Double.parseDouble(rowParameters.get("beadsWt2").toString());
                                    double kundanWt2 = Double.parseDouble(rowParameters.get("kundanWt2").toString());
                                    double pearlWt2 = Double.parseDouble(rowParameters.get("pearlWt2").toString());
                                    double emeraldWt2 = Double.parseDouble(rowParameters.get("emeraldWt2").toString());
                                    double rubyWt2 = Double.parseDouble(rowParameters.get("rubyWt2").toString());
                                    double wsadWt2 = Double.parseDouble(rowParameters.get("wsadWt2").toString());
                                    double coralWt2 = Double.parseDouble(rowParameters.get("coralWt2").toString());
                                    double netWt2 = grossWt2 - (stoneWt2 + beadsWt2 + kundanWt2 + pearlWt2 + emeraldWt2 + rubyWt2 + wsadWt2+coralWt2);
                                    rowParameters.put("netWt2", Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(netWt2))));
                                }
                                else if (i == 11) {
                                    rowParameters.put("huid2", !tempCellValue.toString().isEmpty() ? tempCellValue.toString().replace(".0", "") : "");
                                }
                                else if (i == 12) {
                                    rowParameters.put("companyCode2", !tempCellValue.toString().isEmpty() ? tempCellValue.toString().replace(".0", "") : "");
                                }
                                rowParameters.put("tagType", "");
                            }
                            i++;
                        }
                        rowDataList.add(rowParameters);
                        if (rowDataList.size() % 2 == 0) {
                            Map<String, Object> parameters1 = rowDataList.get(rowDataList.size() - 2);
                            Map<String, Object> parameters2 = rowDataList.get(rowDataList.size() - 1);
                            Map<String, Object> combinedParameters = new HashMap<>();
                            combinedParameters.putAll(parameters1);
                            combinedParameters.putAll(parameters2);
                            Constants.print(Constants.WeightTag.toString().replace("file:/", ""), combinedParameters);
                        }
                    }
                    rowCount++;
                }
                if (rowDataList.size() % 2 != 0) {
                    Map<String, Object> lastParameters = rowDataList.get(rowDataList.size() - 1);
                    Constants.print(Constants.WeightTag.toString().replace("file:/", ""), lastParameters);
                }
                wb.close();
                error.setStyle("-fx-font-size: 15; -fx-text-fill: Green; -fx-font-weight: Bold;");
                error.setText("Print Successful");
            }
        } catch (Exception e) {
            e.printStackTrace();
            error.setText("Print Failure. Check Your Excel " + e.getMessage());
            error.setStyle("-fx-font-size: 15; -fx-text-fill: red; -fx-font-weight: Bold;");
        }
    }

        @FXML
    void print(ActionEvent event) {
        if (Constants.emptyValidation("Tag Gross Wt", tagGrossWt.getText().isEmpty(), error) && Constants.emptyValidation("Tag Net Wt", tagNetWt.getText().isEmpty(), error)) {
            print();
        }
    }

    private void print() {
        try {
            error.setText("");
            Map<String, Object> parameters = new HashMap<String, Object>();
            parameters.put("companyCode", companyCode.getText().toString());
            parameters.put("tagNo", tagNumber.getText().toString());
            parameters.put("grossWt", Constants.gramRoundOff(tagGrossWt.getText().toString()));
            parameters.put("netWt", Constants.gramRoundOff(tagNetWt.getText().toString()));
            parameters.put("tagType", "");
            parameters.put("tagPurity", tagPurity.getText());
            parameters.put("huid", !tagHUID.getText().isEmpty() ? "H: " + tagHUID.getText().toString() : "");
            parameters.put("stoneWt", Constants.gramRoundOff(tagStoneWt.getText().toString()));
            parameters.put("kundanWt", Constants.gramRoundOff(tagKundanWt.getText().toString()));
            parameters.put("pearlWt", Constants.gramRoundOff(tagPearlWt.getText().toString()));
            parameters.put("beadsWt", Constants.gramRoundOff(tagBeadsWt.getText().toString()));
            parameters.put("emeraldWt", Constants.gramRoundOff(tagEmeraldWt.getText().toString()));
            parameters.put("rubyWt", Constants.gramRoundOff(tagRubyWt.getText().toString()));
            parameters.put("wsadWt", Constants.gramRoundOff(tagWsadWt.getText().toString()));
            parameters.put("coralWt", Constants.gramRoundOff(tagCoralWt.getText().toString()));
            parameters.put("tagNo2", tagNumber2.getText().toString());
            parameters.put("grossWt2", Constants.gramRoundOff(tagGrossWt2.getText().toString()));
            parameters.put("netWt2", Constants.gramRoundOff(tagNetWt2.getText().toString()));
            parameters.put("tagType2", "");
            parameters.put("tagPurity2", tagPurity2.getText());
            parameters.put("huid2", !tagHUID2.getText().isEmpty() ? "H: " + tagHUID2.getText().toString() : "");
            parameters.put("stoneWt2", Constants.gramRoundOff(tagStoneWt2.getText().toString()));
            parameters.put("kundanWt2", Constants.gramRoundOff(tagKundanWt2.getText().toString()));
            parameters.put("pearlWt2", Constants.gramRoundOff(tagPearlWt2.getText().toString()));
            parameters.put("beadsWt2", Constants.gramRoundOff(tagBeadsWt2.getText().toString()));
            parameters.put("emeraldWt2", Constants.gramRoundOff(tagEmeraldWt2.getText().toString()));
            parameters.put("rubyWt2", Constants.gramRoundOff(tagRubyWt2.getText().toString()));
            parameters.put("wsadWt2", Constants.gramRoundOff(tagWsadWt2.getText().toString()));
            parameters.put("coralWt2", Constants.gramRoundOff(tagCoralWt2.getText().toString()));
            parameters.put("companyCode2", companyCode.getText().toString());
            Constants.print(Constants.WeightTag.toString().replace("file:/", ""), parameters);
            tagReset();
            error.setStyle("-fx-font-size: 15; -fx-text-fill: Green; -fx-font-weight: Bold;");
            error.setText("Print Successful");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void generatePrint(ActionEvent event) {
        generatePrint();

    }

    private void generatePrint() {
        try {
            LocalDate date = LocalDate.now();
            final String directory = home + "/Svg_" + date;
            final File newDirectory = new File(directory);
            if (!newDirectory.exists()) {
                newDirectory.mkdir();
            }
            BufferedWriter bw = new BufferedWriter(new FileWriter(newDirectory + "/" + laserPrefixJobId.getText() + "_" + laserTagno.getText() + ".svg"));
            bw.write("<svg id=\"Layer_1\" data-name=\"Layer 1\" xmlns=\"http://www.w3.org/2000/svg\" viewBox=\"0 0 24.5 17.19\"> <defs> <style> .cls-1,.cls-2,.cls-3{fill:none;stroke-width:0.05px;}.cls-1,.cls-2,.cls-3,.cls-4{stroke:#010101;stroke-miterlimit:10;}.cls-2{font-size:5.22px;}.cls-2,.cls-3,.cls-4{font-family: \"Myriad Pro\", Myriad, \"Liberation Sans\", \"Nimbus Sans L\", \"Helvetica Neue\", Helvetica, Arial, sans-serif;}.cls-3{font-size:5.22px;}.cls-4{font-size:2.29px;fill:#010101;stroke-width:0.01px;} </style> </defs> <title>SVG-KalpaTaruLite-Template</title> <g id=\"Group_21622\" data-name=\"Group 21622\"> <path id=\"Path_26112\" data-name=\"Path 26112\" class=\"cls-1\" d=\"M137.53,140.74a0.19,0.19,0,0,1,.13.07l1,1.07c0.17,0.17.07,0.31-.15,0.29h-1l0.61,0.65h1.29a0.42,0.42,0,0,0,.32-0.76l-1.8-1.87a0.46,0.46,0,0,0-.83,0l-1.8,1.87a0.42,0.42,0,0,0,.32.76h1.29l0.61-.65h-1c-0.22,0-.32-0.12-0.15-0.29l1-1.07a0.19,0.19,0,0,1,.13-0.07\" transform=\"translate(-134.79 -133.07)\"/> <path id=\"Path_26113\" data-name=\"Path 26113\" class=\"cls-1\" d=\"M137.53,141.37a0.39,0.39,0,1,0,.37.39,0.38,0.38,0,0,0-.37-0.39\" transform=\"translate(-134.79 -133.07)\"/> <path id=\"Path_26114\" data-name=\"Path 26114\" class=\"cls-1\" d=\"M137.53,143.53h1.89c0.31,0,.39-0.09.64-0.61a0.76,0.76,0,0,1-.64.37h-3.77a0.77,0.77,0,0,1-.64-0.37c0.25,0.52.33,0.6,0.64,0.61h1.89Z\" transform=\"translate(-134.79 -133.07)\"/> </g> <text id=\"1\" class=\"cls-2\" transform=\"translate(6.53 10.2) scale(0.69 1)\">" + laserCarat.getText() + "</text> <text id=\"2\" class=\"cls-2\" transform=\"translate(12.96 10.2) scale(0.88 1)\">" + laserPurity.getText() + "</text> <text id=\"3\" class=\"cls-3\" transform=\"translate(0.02 15.86)\">" + laserHUID.getText() + "</text> <text class=\"cls-4\" transform=\"translate(7.21 1.93) scale(1.17 1)\">" + laserPrefixJobId.getText() + ":</text> <text id=\"4\" class=\"cls-4\" transform=\"translate(13.94 1.93) scale(1.17 1)\">" + laserTagno.getText() + "</text> </svg>");
            bw.close();
            laserReset();
            errorLaserMaking.setStyle("-fx-font-size: 15; -fx-text-fill: Green; -fx-font-weight: Bold;");
            errorLaserMaking.setText("Please Check The Download Folder");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void laserReset(ActionEvent event) {
        laserReset();
    }

    private void laserReset() {
        laserPrefixJobId.clear();
        laserTagno.clear();
        laserCarat.clear();
        laserPurity.clear();
        laserHUID.clear();
        errorLaserMaking.setText("");

    }

    @FXML
    void laserTemplate(ActionEvent event) {

        laserTemplate();

    }

    private void laserTemplate() {
        try {
            Constants.export("Laser Template", "Laser Template", "Prefix,TAG No,Carat,Purity,Item Category,No.of Units,HUID,Weight(Gms)");
            errorLaserMaking.setStyle("-fx-font-size: 15; -fx-text-fill: Green; -fx-font-weight: Bold;");
            errorLaserMaking.setText("Please Check The Download Folder");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void laserBulkUpload(ActionEvent event) {
        laserBulkUpload();
    }

    private void laserBulkUpload() {
        try {
            FileChooser fileChooser = new FileChooser();
            File file = fileChooser.showOpenDialog(null);
            errorLaserMaking.setText("");
            if (file != null) {
                LocalDate date = LocalDate.now();
                final String directory = home + "/Svg_" + date;
                final File newDirectory = new File(directory);
                if (!newDirectory.exists()) {
                    newDirectory.mkdir();
                }
                FileInputStream fis = new FileInputStream(file);
                XSSFWorkbook wb = new XSSFWorkbook(fis);
                XSSFSheet sheet = wb.getSheetAt(0);
                Iterator<Row> itr = sheet.iterator();
                int rowCount = 0;
                while (itr.hasNext()) {
                    Row row = itr.next();
                    Iterator<Cell> cellIterator = row.cellIterator();
                    int i = 0;
                    String prefixJobId = "", tagno = "", carat = "";
                    String purity = "", huid = "";
                    if (rowCount >= 1) {
                        while (cellIterator.hasNext()) {
                            Cell cell = cellIterator.next();
                            Object tempCellValue = "";
                            switch (cell.getCellTypeEnum()) {
                                case NUMERIC:
                                    tempCellValue = cell.getNumericCellValue();
                                    break;
                                case STRING:
                                    tempCellValue = cell.getStringCellValue();
                                    break;
                                default:
                                    break;
                            }
                            if (i == 0) {
                                prefixJobId = tempCellValue.toString();
                            } else if (i == 1) {
                                tagno = tempCellValue.toString();
                            } else if (i == 2) {
                                carat = tempCellValue.toString();
                            } else if (i == 3) {
                                purity = tempCellValue.toString();
                            } else if (i == 4) {

                            } else if (i == 5) {

                            } else if (i == 6) {
                                huid = tempCellValue.toString();
                            } else if (i == 7) {
                                BufferedWriter bw = new BufferedWriter(new FileWriter(newDirectory + "/" + prefixJobId + "_" + tagno + ".svg"));
                                bw.write("<svg id=\"Layer_1\" data-name=\"Layer 1\" xmlns=\"http://www.w3.org/2000/svg\" viewBox=\"0 0 24.5 17.19\"> <defs> <style> .cls-1,.cls-2,.cls-3{fill:none;stroke-width:0.05px;}.cls-1,.cls-2,.cls-3,.cls-4{stroke:#010101;stroke-miterlimit:10;}.cls-2{font-size:5.22px;}.cls-2,.cls-3,.cls-4{font-family: \"Myriad Pro\", Myriad, \"Liberation Sans\", \"Nimbus Sans L\", \"Helvetica Neue\", Helvetica, Arial, sans-serif;}.cls-3{font-size:5.22px;}.cls-4{font-size:2.29px;fill:#010101;stroke-width:0.01px;} </style> </defs> <title>SVG-KalpaTaruLite-Template</title> <g id=\"Group_21622\" data-name=\"Group 21622\"> <path id=\"Path_26112\" data-name=\"Path 26112\" class=\"cls-1\" d=\"M137.53,140.74a0.19,0.19,0,0,1,.13.07l1,1.07c0.17,0.17.07,0.31-.15,0.29h-1l0.61,0.65h1.29a0.42,0.42,0,0,0,.32-0.76l-1.8-1.87a0.46,0.46,0,0,0-.83,0l-1.8,1.87a0.42,0.42,0,0,0,.32.76h1.29l0.61-.65h-1c-0.22,0-.32-0.12-0.15-0.29l1-1.07a0.19,0.19,0,0,1,.13-0.07\" transform=\"translate(-134.79 -133.07)\"/> <path id=\"Path_26113\" data-name=\"Path 26113\" class=\"cls-1\" d=\"M137.53,141.37a0.39,0.39,0,1,0,.37.39,0.38,0.38,0,0,0-.37-0.39\" transform=\"translate(-134.79 -133.07)\"/> <path id=\"Path_26114\" data-name=\"Path 26114\" class=\"cls-1\" d=\"M137.53,143.53h1.89c0.31,0,.39-0.09.64-0.61a0.76,0.76,0,0,1-.64.37h-3.77a0.77,0.77,0,0,1-.64-0.37c0.25,0.52.33,0.6,0.64,0.61h1.89Z\" transform=\"translate(-134.79 -133.07)\"/> </g> <text id=\"1\" class=\"cls-2\" transform=\"translate(6.53 10.2) scale(0.69 1)\">" + carat + "</text> <text id=\"2\" class=\"cls-2\" transform=\"translate(12.96 10.2) scale(0.88 1)\">" + purity + "</text> <text id=\"3\" class=\"cls-3\" transform=\"translate(0.02 15.86)\">" + huid + "</text> <text class=\"cls-4\" transform=\"translate(7.21 1.93) scale(1.17 1)\">" + prefixJobId + ":</text> <text id=\"4\" class=\"cls-4\" transform=\"translate(13.94 1.93) scale(1.17 1)\">" + tagno + "</text> </svg>");
                                bw.close();
                            }
                            i++;
                        }
                    }
                    rowCount++;
                }
                wb.close();
                errorLaserMaking.setStyle("-fx-font-size: 15; -fx-text-fill: Green; -fx-font-weight: Bold;");
                errorLaserMaking.setText("Print Successful");
            }
        } catch (Exception e) {
            e.printStackTrace();
            errorLaserMaking.setText("Print Faliure Check Your Execel");
            errorLaserMaking.setStyle("-fx-font-size: 15; -fx-text-fill: red; -fx-font-weight: Bold;");
        }
    }

    @FXML
    void reprint(ActionEvent event) {
        if (Constants.emptyValidation("Re Tag No", rNumber.getText().isEmpty(), error) && Constants.emptyValidation("Re Gross Wt", rGrossWt.getText().isEmpty(), error) && Constants.emptyValidation("Re Net Wt", rNetWt.getText().isEmpty(), error)) {
            reprint();
        }
    }

    private void reprint() {
        try {
            error.setText("");
            Map<String, Object> parameters = new HashMap<String, Object>();
            parameters.put("tagNo", rNumber.getText().toString());
            parameters.put("grossWt", Constants.gramRoundOff(rGrossWt.getText().toString()));
            parameters.put("netWt", Constants.gramRoundOff(rNetWt.getText().toString()));
            parameters.put("stoneWt", Constants.gramRoundOff(rStoneWt.getText().toString()));
            parameters.put("kundanWt", Constants.gramRoundOff(rKundanWt.getText().toString()));
            parameters.put("beadsWt", Constants.gramRoundOff(rBeadsWt.getText().toString()));
            parameters.put("pearlWt", Constants.gramRoundOff(rPearlWt.getText().toString()));
            parameters.put("emeraldWt", Constants.gramRoundOff(rEmeraldWt.getText().toString()));
            parameters.put("rubyWt", Constants.gramRoundOff(rRubyWt.getText().toString()));
            parameters.put("wsadWt", Constants.gramRoundOff(rWsadWt.getText().toString()));
            parameters.put("coralWt", Constants.gramRoundOff(rCoralWt.getText().toString()));
            parameters.put("huid", !rHUID.getText().isEmpty() ? "H: " + rHUID.getText().toString() : "");
            parameters.put("tagType", "");
            parameters.put("companyCode", companyCode.getText().toString());
            parameters.put("tagPurity", rPurity.getText());
            Constants.print(Constants.WeightTag.toString().replace("file:/", ""), parameters);
            reprintReset();
            error.setStyle("-fx-font-size: 15; -fx-text-fill: Green; -fx-font-weight: Bold;");
            error.setText("Print Successful");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void reprintReset(ActionEvent event) {
        reprintReset();
    }

    private void reprintReset() {
        rNumber.clear();
        rGrossWt.clear();
        rStoneWt.clear();
        rKundanWt.clear();
        rPearlWt.clear();
        rNetWt.clear();
        rBeadsWt.clear();
        rRubyWt.clear();
        rEmeraldWt.clear();
        rWsadWt.clear();
        rCoralWt.clear();
        rHUID.clear();
        error.setText("");
        rPurity.clear();
    }

    @FXML
    void tagReset(ActionEvent event) {
        tagReset();
    }

    private void tagReset() {
        tagNumber.clear();
        tagGrossWt.clear();
        tagStoneWt.clear();
        tagKundanWt.clear();
        tagPearlWt.clear();
        tagNetWt.clear();
        tagHUID.clear();
        tagPurity.clear();
        tagNumber.setText(prefix.getText() + Constants.getRandomNumberString(Integer.parseInt(tagDigit.getSelectionModel().getSelectedItem())));
        error.setText("");
        tagBeadsWt.clear();
        tagEmeraldWt.clear();
        tagRubyWt.clear();
        tagWsadWt.clear();
        tagCoralWt.clear();;
        tagNumber2.setText(prefix.getText() + Constants.getRandomNumberString(Integer.parseInt(tagDigit.getSelectionModel().getSelectedItem())));
        tagGrossWt2.clear();
        tagStoneWt2.clear();
        tagBeadsWt2.clear();
        tagPearlWt2.clear();
        tagEmeraldWt2.clear();
        tagRubyWt2.clear();
        tagKundanWt2.clear();
        tagWsadWt2.clear();
        tagCoralWt2.clear();
        tagNetWt2.clear();
        tagHUID2.clear();
        tagPurity2.clear();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        reduceStoneWt.getItems().addAll("Yes", "No");
        reduceStoneWt.getSelectionModel().select("Yes");
        prefix.setText("A");
        tagDigit.getItems().addAll("3", "4", "5", "6", "7", "8", "9");
        tagDigit.getSelectionModel().select("6");
        tagNumber.setText(prefix.getText() + Constants.getRandomNumberString(Integer.parseInt(tagDigit.getSelectionModel().getSelectedItem())));
        tagNumber2.setText(prefix.getText() + Constants.getRandomNumberString(Integer.parseInt(tagDigit.getSelectionModel().getSelectedItem())));

        print.setOnKeyPressed(event -> {
            if (event.getCode().equals(KeyCode.ENTER)) {
                if (Constants.emptyValidation("Tag Gross Wt", tagGrossWt.getText().isEmpty(), error) && Constants.emptyValidation("Tag Net Wt", tagNetWt.getText().isEmpty(), error)) {
                    print();
                }
            }
        });
        reprint.setOnKeyPressed(event -> {
            if (event.getCode().equals(KeyCode.ENTER)) {
                if (Constants.emptyValidation("Re Tag No", rNumber.getText().isEmpty(), error) && Constants.emptyValidation("Re Gross Wt", rGrossWt.getText().isEmpty(), error) && Constants.emptyValidation("Re Net Wt", rNetWt.getText().isEmpty(), error)) {
                    reprint();
                }
            }
        });

        tagReset.setOnKeyPressed(event -> {
            if (event.getCode().equals(KeyCode.ENTER)) {
                tagReset();
            }
        });

        reprintReset.setOnKeyPressed(event -> {
            if (event.getCode().equals(KeyCode.ENTER)) {
                reprintReset();
            }
        });

        reset.setOnKeyPressed(event -> {
            if (event.getCode().equals(KeyCode.ENTER)) {
                resetCompany();
            }
        });

        tagTemplate.setOnKeyPressed(event -> {
            if (event.getCode().equals(KeyCode.ENTER)) {
                tagTemplate();
            }
        });

        tagBulkPrint.setOnKeyPressed(event -> {
            if (event.getCode().equals(KeyCode.ENTER)) {
                tagBulkPrint();
            }
        });
        generatePrint.setOnKeyPressed(event -> {
            if (event.getCode().equals(KeyCode.ENTER)) {
                generatePrint();
            }
        });

        laserReset.setOnKeyPressed(event -> {
            if (event.getCode().equals(KeyCode.ENTER)) {
                laserReset();
            }
        });

        laserTemplate.setOnKeyPressed(event -> {
            if (event.getCode().equals(KeyCode.ENTER)) {
                laserTemplate();
            }
        });

        laserBulkUpload.setOnKeyPressed(event -> {
            if (event.getCode().equals(KeyCode.ENTER)) {
                laserBulkUpload();
            }
        });

        prefix.setOnKeyReleased(event -> {
            tagNumber.setText(prefix.getText() + Constants.getRandomNumberString(Integer.parseInt(tagDigit.getSelectionModel().getSelectedItem())));
        });

        prefix.setOnKeyReleased(event -> {
            tagNumber2.setText(prefix.getText() + Constants.getRandomNumberString(Integer.parseInt(tagDigit.getSelectionModel().getSelectedItem())));
        });

        tagGrossWt.setOnKeyReleased(e -> {
            double stWt = Double.parseDouble(!tagStoneWt.getText().isEmpty() ? tagStoneWt.getText() : "0") + Double.parseDouble(!tagKundanWt.getText().isEmpty() ? tagKundanWt.getText() : "0") + Double.parseDouble(!tagPearlWt.getText().isEmpty() ? tagPearlWt.getText() : "0") + Double.parseDouble(!tagBeadsWt.getText().isEmpty() ? tagBeadsWt.getText() : "0") + Double.parseDouble(!tagEmeraldWt.getText().isEmpty() ? tagEmeraldWt.getText() : "0") + Double.parseDouble(!tagRubyWt.getText().isEmpty() ? tagRubyWt.getText() : "0") + Double.parseDouble(!tagWsadWt.getText().isEmpty() ? tagWsadWt.getText() : "0")+Double.parseDouble(!tagCoralWt.getText().isEmpty() ? tagCoralWt.getText() : "0");
            double netWt = Double.parseDouble(!tagGrossWt.getText().isEmpty() ? tagGrossWt.getText() : "0") - (reduceStoneWt.getSelectionModel().getSelectedItem() != null && !reduceStoneWt.getSelectionModel().getSelectedItem().equalsIgnoreCase("No") ? stWt : 0);
            tagNetWt.setText(Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(netWt))));
        });

        tagStoneWt.setOnKeyReleased(e -> {
            double stWt = Double.parseDouble(!tagStoneWt.getText().isEmpty() ? tagStoneWt.getText() : "0") + Double.parseDouble(!tagKundanWt.getText().isEmpty() ? tagKundanWt.getText() : "0") + Double.parseDouble(!tagPearlWt.getText().isEmpty() ? tagPearlWt.getText() : "0") + Double.parseDouble(!tagBeadsWt.getText().isEmpty() ? tagBeadsWt.getText() : "0") + Double.parseDouble(!tagEmeraldWt.getText().isEmpty() ? tagEmeraldWt.getText() : "0") + Double.parseDouble(!tagRubyWt.getText().isEmpty() ? tagRubyWt.getText() : "0") + Double.parseDouble(!tagWsadWt.getText().isEmpty() ? tagWsadWt.getText() : "0")+Double.parseDouble(!tagCoralWt.getText().isEmpty() ? tagCoralWt.getText() : "0");
            double netWt = Double.parseDouble(!tagGrossWt.getText().isEmpty() ? tagGrossWt.getText() : "0") - (reduceStoneWt.getSelectionModel().getSelectedItem() != null && !reduceStoneWt.getSelectionModel().getSelectedItem().equalsIgnoreCase("No") ? stWt : 0);
            tagNetWt.setText(Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(netWt))));
        });

        tagKundanWt.setOnKeyReleased(e -> {
            double stWt = Double.parseDouble(!tagStoneWt.getText().isEmpty() ? tagStoneWt.getText() : "0") + Double.parseDouble(!tagKundanWt.getText().isEmpty() ? tagKundanWt.getText() : "0") + Double.parseDouble(!tagPearlWt.getText().isEmpty() ? tagPearlWt.getText() : "0") + Double.parseDouble(!tagBeadsWt.getText().isEmpty() ? tagBeadsWt.getText() : "0") + Double.parseDouble(!tagEmeraldWt.getText().isEmpty() ? tagEmeraldWt.getText() : "0") + Double.parseDouble(!tagRubyWt.getText().isEmpty() ? tagRubyWt.getText() : "0") + Double.parseDouble(!tagWsadWt.getText().isEmpty() ? tagWsadWt.getText() : "0")+Double.parseDouble(!tagCoralWt.getText().isEmpty() ? tagCoralWt.getText() : "0");
            double netWt = Double.parseDouble(!tagGrossWt.getText().isEmpty() ? tagGrossWt.getText() : "0") - (reduceStoneWt.getSelectionModel().getSelectedItem() != null && !reduceStoneWt.getSelectionModel().getSelectedItem().equalsIgnoreCase("No") ? stWt : 0);
            tagNetWt.setText(Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(netWt))));
        });

        tagPearlWt.setOnKeyReleased(e -> {
            double stWt = Double.parseDouble(!tagStoneWt.getText().isEmpty() ? tagStoneWt.getText() : "0") + Double.parseDouble(!tagKundanWt.getText().isEmpty() ? tagKundanWt.getText() : "0") + Double.parseDouble(!tagPearlWt.getText().isEmpty() ? tagPearlWt.getText() : "0") + Double.parseDouble(!tagBeadsWt.getText().isEmpty() ? tagBeadsWt.getText() : "0") + Double.parseDouble(!tagEmeraldWt.getText().isEmpty() ? tagEmeraldWt.getText() : "0") + Double.parseDouble(!tagRubyWt.getText().isEmpty() ? tagRubyWt.getText() : "0") + Double.parseDouble(!tagWsadWt.getText().isEmpty() ? tagWsadWt.getText() : "0")+Double.parseDouble(!tagCoralWt.getText().isEmpty() ? tagCoralWt.getText() : "0");
            double netWt = Double.parseDouble(!tagGrossWt.getText().isEmpty() ? tagGrossWt.getText() : "0") - (reduceStoneWt.getSelectionModel().getSelectedItem() != null && !reduceStoneWt.getSelectionModel().getSelectedItem().equalsIgnoreCase("No") ? stWt : 0);
            tagNetWt.setText(Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(netWt))));
        });

        tagBeadsWt.setOnKeyReleased(e -> {
            double stWt = Double.parseDouble(!tagStoneWt.getText().isEmpty() ? tagStoneWt.getText() : "0") + Double.parseDouble(!tagKundanWt.getText().isEmpty() ? tagKundanWt.getText() : "0") + Double.parseDouble(!tagPearlWt.getText().isEmpty() ? tagPearlWt.getText() : "0") + Double.parseDouble(!tagBeadsWt.getText().isEmpty() ? tagBeadsWt.getText() : "0") + Double.parseDouble(!tagEmeraldWt.getText().isEmpty() ? tagEmeraldWt.getText() : "0") + Double.parseDouble(!tagRubyWt.getText().isEmpty() ? tagRubyWt.getText() : "0") + Double.parseDouble(!tagWsadWt.getText().isEmpty() ? tagWsadWt.getText() : "0")+Double.parseDouble(!tagCoralWt.getText().isEmpty() ? tagCoralWt.getText() : "0");
            double netWt = Double.parseDouble(!tagGrossWt.getText().isEmpty() ? tagGrossWt.getText() : "0") - (reduceStoneWt.getSelectionModel().getSelectedItem() != null && !reduceStoneWt.getSelectionModel().getSelectedItem().equalsIgnoreCase("No") ? stWt : 0);
            tagNetWt.setText(Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(netWt))));
        });

        tagEmeraldWt.setOnKeyReleased(e -> {
            double stWt = Double.parseDouble(!tagStoneWt.getText().isEmpty() ? tagStoneWt.getText() : "0") + Double.parseDouble(!tagKundanWt.getText().isEmpty() ? tagKundanWt.getText() : "0") + Double.parseDouble(!tagPearlWt.getText().isEmpty() ? tagPearlWt.getText() : "0") + Double.parseDouble(!tagBeadsWt.getText().isEmpty() ? tagBeadsWt.getText() : "0") + Double.parseDouble(!tagEmeraldWt.getText().isEmpty() ? tagEmeraldWt.getText() : "0") + Double.parseDouble(!tagRubyWt.getText().isEmpty() ? tagRubyWt.getText() : "0") + Double.parseDouble(!tagWsadWt.getText().isEmpty() ? tagWsadWt.getText() : "0")+Double.parseDouble(!tagCoralWt.getText().isEmpty() ? tagCoralWt.getText() : "0");
            double netWt = Double.parseDouble(!tagGrossWt.getText().isEmpty() ? tagGrossWt.getText() : "0") - (reduceStoneWt.getSelectionModel().getSelectedItem() != null && !reduceStoneWt.getSelectionModel().getSelectedItem().equalsIgnoreCase("No") ? stWt : 0);
            tagNetWt.setText(Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(netWt))));
        });

        tagRubyWt.setOnKeyReleased(e -> {
            double stWt = Double.parseDouble(!tagStoneWt.getText().isEmpty() ? tagStoneWt.getText() : "0") + Double.parseDouble(!tagKundanWt.getText().isEmpty() ? tagKundanWt.getText() : "0") + Double.parseDouble(!tagPearlWt.getText().isEmpty() ? tagPearlWt.getText() : "0") + Double.parseDouble(!tagBeadsWt.getText().isEmpty() ? tagBeadsWt.getText() : "0") + Double.parseDouble(!tagEmeraldWt.getText().isEmpty() ? tagEmeraldWt.getText() : "0") + Double.parseDouble(!tagRubyWt.getText().isEmpty() ? tagRubyWt.getText() : "0") + Double.parseDouble(!tagWsadWt.getText().isEmpty() ? tagWsadWt.getText() : "0")+Double.parseDouble(!tagCoralWt.getText().isEmpty() ? tagCoralWt.getText() : "0");
            double netWt = Double.parseDouble(!tagGrossWt.getText().isEmpty() ? tagGrossWt.getText() : "0") - (reduceStoneWt.getSelectionModel().getSelectedItem() != null && !reduceStoneWt.getSelectionModel().getSelectedItem().equalsIgnoreCase("No") ? stWt : 0);
            tagNetWt.setText(Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(netWt))));
        });

        tagWsadWt.setOnKeyReleased(e -> {
            double stWt = Double.parseDouble(!tagStoneWt.getText().isEmpty() ? tagStoneWt.getText() : "0") + Double.parseDouble(!tagKundanWt.getText().isEmpty() ? tagKundanWt.getText() : "0") + Double.parseDouble(!tagPearlWt.getText().isEmpty() ? tagPearlWt.getText() : "0") + Double.parseDouble(!tagBeadsWt.getText().isEmpty() ? tagBeadsWt.getText() : "0") + Double.parseDouble(!tagEmeraldWt.getText().isEmpty() ? tagEmeraldWt.getText() : "0") + Double.parseDouble(!tagRubyWt.getText().isEmpty() ? tagRubyWt.getText() : "0") + Double.parseDouble(!tagWsadWt.getText().isEmpty() ? tagWsadWt.getText() : "0")+Double.parseDouble(!tagCoralWt.getText().isEmpty() ? tagCoralWt.getText() : "0");
            double netWt = Double.parseDouble(!tagGrossWt.getText().isEmpty() ? tagGrossWt.getText() : "0") - (reduceStoneWt.getSelectionModel().getSelectedItem() != null && !reduceStoneWt.getSelectionModel().getSelectedItem().equalsIgnoreCase("No") ? stWt : 0);
            tagNetWt.setText(Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(netWt))));
        });
        tagCoralWt.setOnKeyReleased(e -> {
            double stWt = Double.parseDouble(!tagStoneWt.getText().isEmpty() ? tagStoneWt.getText() : "0") + Double.parseDouble(!tagKundanWt.getText().isEmpty() ? tagKundanWt.getText() : "0") + Double.parseDouble(!tagPearlWt.getText().isEmpty() ? tagPearlWt.getText() : "0") + Double.parseDouble(!tagBeadsWt.getText().isEmpty() ? tagBeadsWt.getText() : "0") + Double.parseDouble(!tagEmeraldWt.getText().isEmpty() ? tagEmeraldWt.getText() : "0") + Double.parseDouble(!tagRubyWt.getText().isEmpty() ? tagRubyWt.getText() : "0") + Double.parseDouble(!tagWsadWt.getText().isEmpty() ? tagWsadWt.getText() : "0")+Double.parseDouble(!tagCoralWt.getText().isEmpty() ? tagCoralWt.getText() : "0");
            double netWt = Double.parseDouble(!tagGrossWt.getText().isEmpty() ? tagGrossWt.getText() : "0") - (reduceStoneWt.getSelectionModel().getSelectedItem() != null && !reduceStoneWt.getSelectionModel().getSelectedItem().equalsIgnoreCase("No") ? stWt : 0);
            tagNetWt.setText(Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(netWt))));
        });


        tagGrossWt2.setOnKeyReleased(e -> {
            double stWt2 = Double.parseDouble(!tagStoneWt2.getText().isEmpty() ? tagStoneWt2.getText() : "0") + Double.parseDouble(!tagKundanWt2.getText().isEmpty() ? tagKundanWt2.getText() : "0") + Double.parseDouble(!tagPearlWt2.getText().isEmpty() ? tagPearlWt2.getText() : "0") + Double.parseDouble(!tagBeadsWt2.getText().isEmpty() ? tagBeadsWt2.getText() : "0") + Double.parseDouble(!tagEmeraldWt2.getText().isEmpty() ? tagEmeraldWt2.getText() : "0") + Double.parseDouble(!tagRubyWt2.getText().isEmpty() ? tagRubyWt2.getText() : "0") + Double.parseDouble(!tagWsadWt2.getText().isEmpty() ? tagWsadWt2.getText() : "0")+Double.parseDouble(!tagCoralWt2.getText().isEmpty() ? tagCoralWt2.getText() : "0");
            double netWt2 = Double.parseDouble(!tagGrossWt2.getText().isEmpty() ? tagGrossWt2.getText() : "0") - (reduceStoneWt.getSelectionModel().getSelectedItem() != null && !reduceStoneWt.getSelectionModel().getSelectedItem().equalsIgnoreCase("No") ? stWt2 : 0);
            tagNetWt2.setText(Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(netWt2))));
        });

        tagStoneWt2.setOnKeyReleased(e -> {
            double stWt2 = Double.parseDouble(!tagStoneWt2.getText().isEmpty() ? tagStoneWt2.getText() : "0") + Double.parseDouble(!tagKundanWt2.getText().isEmpty() ? tagKundanWt2.getText() : "0") + Double.parseDouble(!tagPearlWt2.getText().isEmpty() ? tagPearlWt2.getText() : "0") + Double.parseDouble(!tagBeadsWt2.getText().isEmpty() ? tagBeadsWt2.getText() : "0") + Double.parseDouble(!tagEmeraldWt2.getText().isEmpty() ? tagEmeraldWt2.getText() : "0") + Double.parseDouble(!tagRubyWt2.getText().isEmpty() ? tagRubyWt2.getText() : "0") + Double.parseDouble(!tagWsadWt2.getText().isEmpty() ? tagWsadWt2.getText() : "0")+Double.parseDouble(!tagCoralWt2.getText().isEmpty() ? tagCoralWt2.getText() : "0");
            double netWt2 = Double.parseDouble(!tagGrossWt2.getText().isEmpty() ? tagGrossWt2.getText() : "0") - (reduceStoneWt.getSelectionModel().getSelectedItem() != null && !reduceStoneWt.getSelectionModel().getSelectedItem().equalsIgnoreCase("No") ? stWt2 : 0);
            tagNetWt2.setText(Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(netWt2))));
        });

        tagKundanWt2.setOnKeyReleased(e -> {
            double stWt2 = Double.parseDouble(!tagStoneWt2.getText().isEmpty() ? tagStoneWt2.getText() : "0") + Double.parseDouble(!tagKundanWt2.getText().isEmpty() ? tagKundanWt2.getText() : "0") + Double.parseDouble(!tagPearlWt2.getText().isEmpty() ? tagPearlWt2.getText() : "0") + Double.parseDouble(!tagBeadsWt2.getText().isEmpty() ? tagBeadsWt2.getText() : "0") + Double.parseDouble(!tagEmeraldWt2.getText().isEmpty() ? tagEmeraldWt2.getText() : "0") + Double.parseDouble(!tagRubyWt2.getText().isEmpty() ? tagRubyWt2.getText() : "0") + Double.parseDouble(!tagWsadWt2.getText().isEmpty() ? tagWsadWt2.getText() : "0")+Double.parseDouble(!tagCoralWt2.getText().isEmpty() ? tagCoralWt2.getText() : "0");
            double netWt2 = Double.parseDouble(!tagGrossWt2.getText().isEmpty() ? tagGrossWt2.getText() : "0") - (reduceStoneWt.getSelectionModel().getSelectedItem() != null && !reduceStoneWt.getSelectionModel().getSelectedItem().equalsIgnoreCase("No") ? stWt2 : 0);
            tagNetWt2.setText(Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(netWt2))));
        });

        tagPearlWt2.setOnKeyReleased(e -> {
            double stWt2 = Double.parseDouble(!tagStoneWt2.getText().isEmpty() ? tagStoneWt2.getText() : "0") + Double.parseDouble(!tagKundanWt2.getText().isEmpty() ? tagKundanWt2.getText() : "0") + Double.parseDouble(!tagPearlWt2.getText().isEmpty() ? tagPearlWt2.getText() : "0") + Double.parseDouble(!tagBeadsWt2.getText().isEmpty() ? tagBeadsWt2.getText() : "0") + Double.parseDouble(!tagEmeraldWt2.getText().isEmpty() ? tagEmeraldWt2.getText() : "0") + Double.parseDouble(!tagRubyWt2.getText().isEmpty() ? tagRubyWt2.getText() : "0") + Double.parseDouble(!tagWsadWt2.getText().isEmpty() ? tagWsadWt2.getText() : "0")+Double.parseDouble(!tagCoralWt2.getText().isEmpty() ? tagCoralWt2.getText() : "0");
            double netWt2 = Double.parseDouble(!tagGrossWt2.getText().isEmpty() ? tagGrossWt2.getText() : "0") - (reduceStoneWt.getSelectionModel().getSelectedItem() != null && !reduceStoneWt.getSelectionModel().getSelectedItem().equalsIgnoreCase("No") ? stWt2 : 0);
            tagNetWt2.setText(Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(netWt2))));
        });

        tagBeadsWt2.setOnKeyReleased(e -> {
            double stWt2 = Double.parseDouble(!tagStoneWt2.getText().isEmpty() ? tagStoneWt2.getText() : "0") + Double.parseDouble(!tagKundanWt2.getText().isEmpty() ? tagKundanWt2.getText() : "0") + Double.parseDouble(!tagPearlWt2.getText().isEmpty() ? tagPearlWt2.getText() : "0") + Double.parseDouble(!tagBeadsWt2.getText().isEmpty() ? tagBeadsWt2.getText() : "0") + Double.parseDouble(!tagEmeraldWt2.getText().isEmpty() ? tagEmeraldWt2.getText() : "0") + Double.parseDouble(!tagRubyWt2.getText().isEmpty() ? tagRubyWt2.getText() : "0") + Double.parseDouble(!tagWsadWt2.getText().isEmpty() ? tagWsadWt2.getText() : "0")+Double.parseDouble(!tagCoralWt2.getText().isEmpty() ? tagCoralWt2.getText() : "0");
            double netWt2 = Double.parseDouble(!tagGrossWt2.getText().isEmpty() ? tagGrossWt2.getText() : "0") - (reduceStoneWt.getSelectionModel().getSelectedItem() != null && !reduceStoneWt.getSelectionModel().getSelectedItem().equalsIgnoreCase("No") ? stWt2 : 0);
            tagNetWt2.setText(Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(netWt2))));
        });

        tagEmeraldWt2.setOnKeyReleased(e -> {
            double stWt2 = Double.parseDouble(!tagStoneWt2.getText().isEmpty() ? tagStoneWt2.getText() : "0") + Double.parseDouble(!tagKundanWt2.getText().isEmpty() ? tagKundanWt2.getText() : "0") + Double.parseDouble(!tagPearlWt2.getText().isEmpty() ? tagPearlWt2.getText() : "0") + Double.parseDouble(!tagBeadsWt2.getText().isEmpty() ? tagBeadsWt2.getText() : "0") + Double.parseDouble(!tagEmeraldWt2.getText().isEmpty() ? tagEmeraldWt2.getText() : "0") + Double.parseDouble(!tagRubyWt2.getText().isEmpty() ? tagRubyWt2.getText() : "0") + Double.parseDouble(!tagWsadWt2.getText().isEmpty() ? tagWsadWt2.getText() : "0")+Double.parseDouble(!tagCoralWt2.getText().isEmpty() ? tagCoralWt2.getText() : "0");
            double netWt2 = Double.parseDouble(!tagGrossWt2.getText().isEmpty() ? tagGrossWt2.getText() : "0") - (reduceStoneWt.getSelectionModel().getSelectedItem() != null && !reduceStoneWt.getSelectionModel().getSelectedItem().equalsIgnoreCase("No") ? stWt2 : 0);
            tagNetWt2.setText(Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(netWt2))));
        });

        tagRubyWt2.setOnKeyReleased(e -> {
            double stWt2 = Double.parseDouble(!tagStoneWt2.getText().isEmpty() ? tagStoneWt2.getText() : "0") + Double.parseDouble(!tagKundanWt2.getText().isEmpty() ? tagKundanWt2.getText() : "0") + Double.parseDouble(!tagPearlWt2.getText().isEmpty() ? tagPearlWt2.getText() : "0") + Double.parseDouble(!tagBeadsWt2.getText().isEmpty() ? tagBeadsWt2.getText() : "0") + Double.parseDouble(!tagEmeraldWt2.getText().isEmpty() ? tagEmeraldWt2.getText() : "0") + Double.parseDouble(!tagRubyWt2.getText().isEmpty() ? tagRubyWt2.getText() : "0") + Double.parseDouble(!tagWsadWt2.getText().isEmpty() ? tagWsadWt2.getText() : "0")+Double.parseDouble(!tagCoralWt2.getText().isEmpty() ? tagCoralWt2.getText() : "0");
            double netWt2 = Double.parseDouble(!tagGrossWt2.getText().isEmpty() ? tagGrossWt2.getText() : "0") - (reduceStoneWt.getSelectionModel().getSelectedItem() != null && !reduceStoneWt.getSelectionModel().getSelectedItem().equalsIgnoreCase("No") ? stWt2 : 0);
            tagNetWt2.setText(Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(netWt2))));
        });

        tagWsadWt2.setOnKeyReleased(e -> {
            double stWt2 = Double.parseDouble(!tagStoneWt2.getText().isEmpty() ? tagStoneWt2.getText() : "0") + Double.parseDouble(!tagKundanWt2.getText().isEmpty() ? tagKundanWt2.getText() : "0") + Double.parseDouble(!tagPearlWt2.getText().isEmpty() ? tagPearlWt2.getText() : "0") + Double.parseDouble(!tagBeadsWt2.getText().isEmpty() ? tagBeadsWt2.getText() : "0") + Double.parseDouble(!tagEmeraldWt2.getText().isEmpty() ? tagEmeraldWt2.getText() : "0") + Double.parseDouble(!tagRubyWt2.getText().isEmpty() ? tagRubyWt2.getText() : "0") + Double.parseDouble(!tagWsadWt2.getText().isEmpty() ? tagWsadWt2.getText() : "0")+Double.parseDouble(!tagCoralWt2.getText().isEmpty() ? tagCoralWt2.getText() : "0");
            double netWt2 = Double.parseDouble(!tagGrossWt2.getText().isEmpty() ? tagGrossWt2.getText() : "0") - (reduceStoneWt.getSelectionModel().getSelectedItem() != null && !reduceStoneWt.getSelectionModel().getSelectedItem().equalsIgnoreCase("No") ? stWt2 : 0);
            tagNetWt2.setText(Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(netWt2))));
        });
        tagCoralWt2.setOnKeyReleased(e -> {
            double stWt2 = Double.parseDouble(!tagStoneWt2.getText().isEmpty() ? tagStoneWt2.getText() : "0") + Double.parseDouble(!tagKundanWt2.getText().isEmpty() ? tagKundanWt2.getText() : "0") + Double.parseDouble(!tagPearlWt2.getText().isEmpty() ? tagPearlWt2.getText() : "0") + Double.parseDouble(!tagBeadsWt2.getText().isEmpty() ? tagBeadsWt2.getText() : "0") + Double.parseDouble(!tagEmeraldWt2.getText().isEmpty() ? tagEmeraldWt2.getText() : "0") + Double.parseDouble(!tagRubyWt2.getText().isEmpty() ? tagRubyWt2.getText() : "0") + Double.parseDouble(!tagWsadWt2.getText().isEmpty() ? tagWsadWt2.getText() : "0")+Double.parseDouble(!tagCoralWt2.getText().isEmpty() ? tagCoralWt2.getText() : "0");
            double netWt2 = Double.parseDouble(!tagGrossWt2.getText().isEmpty() ? tagGrossWt2.getText() : "0") - (reduceStoneWt.getSelectionModel().getSelectedItem() != null && !reduceStoneWt.getSelectionModel().getSelectedItem().equalsIgnoreCase("No") ? stWt2 : 0);
            tagNetWt2.setText(Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(netWt2))));
        });

        rGrossWt.setOnKeyReleased(e -> {
            double stWt = Double.parseDouble(!rStoneWt.getText().isEmpty() ? rStoneWt.getText() : "0") + Double.parseDouble(!rKundanWt.getText().isEmpty() ? rKundanWt.getText() : "0") + Double.parseDouble(!rPearlWt.getText().isEmpty() ? rPearlWt.getText() : "0") +
                    Double.parseDouble(!rBeadsWt.getText().isEmpty() ? rBeadsWt.getText() : "0") + Double.parseDouble(!rEmeraldWt.getText().isEmpty() ? rEmeraldWt.getText() : "0") + Double.parseDouble(!rRubyWt.getText().isEmpty() ? rRubyWt.getText() : "0") + Double.parseDouble(!rWsadWt.getText().isEmpty() ? rWsadWt.getText() : "0")+Double.parseDouble(!rCoralWt.getText().isEmpty() ? rCoralWt.getText() : "0");
            double netWt = Double.parseDouble(!rGrossWt.getText().isEmpty() ? rGrossWt.getText() : "0") - (reduceStoneWt.getSelectionModel().getSelectedItem() != null && !reduceStoneWt.getSelectionModel().getSelectedItem().equalsIgnoreCase("No") ? stWt : 0);
            rNetWt.setText(Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(netWt))));
        });

        rStoneWt.setOnKeyReleased(e -> {
            double stWt = Double.parseDouble(!rStoneWt.getText().isEmpty() ? rStoneWt.getText() : "0") + Double.parseDouble(!rKundanWt.getText().isEmpty() ? rKundanWt.getText() : "0") + Double.parseDouble(!rPearlWt.getText().isEmpty() ? rPearlWt.getText() : "0") +
                    Double.parseDouble(!rBeadsWt.getText().isEmpty() ? rBeadsWt.getText() : "0") + Double.parseDouble(!rEmeraldWt.getText().isEmpty() ? rEmeraldWt.getText() : "0") + Double.parseDouble(!rRubyWt.getText().isEmpty() ? rRubyWt.getText() : "0") + Double.parseDouble(!rWsadWt.getText().isEmpty() ? rWsadWt.getText() : "0")+Double.parseDouble(!rCoralWt.getText().isEmpty() ? rCoralWt.getText() : "0");
            double netWt = Double.parseDouble(!rGrossWt.getText().isEmpty() ? rGrossWt.getText() : "0") - (reduceStoneWt.getSelectionModel().getSelectedItem() != null && !reduceStoneWt.getSelectionModel().getSelectedItem().equalsIgnoreCase("No") ? stWt : 0);
            rNetWt.setText(Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(netWt))));
        });

        rKundanWt.setOnKeyReleased(e -> {
            double stWt = Double.parseDouble(!rStoneWt.getText().isEmpty() ? rStoneWt.getText() : "0") + Double.parseDouble(!rKundanWt.getText().isEmpty() ? rKundanWt.getText() : "0") + Double.parseDouble(!rPearlWt.getText().isEmpty() ? rPearlWt.getText() : "0") +
                    Double.parseDouble(!rBeadsWt.getText().isEmpty() ? rBeadsWt.getText() : "0") + Double.parseDouble(!rEmeraldWt.getText().isEmpty() ? rEmeraldWt.getText() : "0") + Double.parseDouble(!rRubyWt.getText().isEmpty() ? rRubyWt.getText() : "0") + Double.parseDouble(!rWsadWt.getText().isEmpty() ? rWsadWt.getText() : "0")+Double.parseDouble(!rCoralWt.getText().isEmpty() ? rCoralWt.getText() : "0");
            double netWt = Double.parseDouble(!rGrossWt.getText().isEmpty() ? rGrossWt.getText() : "0") - (reduceStoneWt.getSelectionModel().getSelectedItem() != null && !reduceStoneWt.getSelectionModel().getSelectedItem().equalsIgnoreCase("No") ? stWt : 0);
            rNetWt.setText(Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(netWt))));
        });


        rPearlWt.setOnKeyReleased(e -> {
            double stWt = Double.parseDouble(!rStoneWt.getText().isEmpty() ? rStoneWt.getText() : "0") + Double.parseDouble(!rKundanWt.getText().isEmpty() ? rKundanWt.getText() : "0") + Double.parseDouble(!rPearlWt.getText().isEmpty() ? rPearlWt.getText() : "0") +
                    Double.parseDouble(!rBeadsWt.getText().isEmpty() ? rBeadsWt.getText() : "0") + Double.parseDouble(!rEmeraldWt.getText().isEmpty() ? rEmeraldWt.getText() : "0") + Double.parseDouble(!rRubyWt.getText().isEmpty() ? rRubyWt.getText() : "0") + Double.parseDouble(!rWsadWt.getText().isEmpty() ? rWsadWt.getText() : "0")+Double.parseDouble(!rCoralWt.getText().isEmpty() ? rCoralWt.getText() : "0");
            double netWt = Double.parseDouble(!rGrossWt.getText().isEmpty() ? rGrossWt.getText() : "0") - (reduceStoneWt.getSelectionModel().getSelectedItem() != null && !reduceStoneWt.getSelectionModel().getSelectedItem().equalsIgnoreCase("No") ? stWt : 0);
            rNetWt.setText(Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(netWt))));
        });
        rBeadsWt.setOnKeyReleased(e -> {
            double stWt = Double.parseDouble(!rStoneWt.getText().isEmpty() ? rStoneWt.getText() : "0") + Double.parseDouble(!rKundanWt.getText().isEmpty() ? rKundanWt.getText() : "0") + Double.parseDouble(!rPearlWt.getText().isEmpty() ? rPearlWt.getText() : "0") +
                    Double.parseDouble(!rBeadsWt.getText().isEmpty() ? rBeadsWt.getText() : "0") + Double.parseDouble(!rEmeraldWt.getText().isEmpty() ? rEmeraldWt.getText() : "0") + Double.parseDouble(!rRubyWt.getText().isEmpty() ? rRubyWt.getText() : "0") + Double.parseDouble(!rWsadWt.getText().isEmpty() ? rWsadWt.getText() : "0")+Double.parseDouble(!rCoralWt.getText().isEmpty() ? rCoralWt.getText() : "0");
            double netWt = Double.parseDouble(!rGrossWt.getText().isEmpty() ? rGrossWt.getText() : "0") - (reduceStoneWt.getSelectionModel().getSelectedItem() != null && !reduceStoneWt.getSelectionModel().getSelectedItem().equalsIgnoreCase("No") ? stWt : 0);
            rNetWt.setText(Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(netWt))));
        });
        rEmeraldWt.setOnKeyReleased(e -> {
            double stWt = Double.parseDouble(!rStoneWt.getText().isEmpty() ? rStoneWt.getText() : "0") + Double.parseDouble(!rKundanWt.getText().isEmpty() ? rKundanWt.getText() : "0") + Double.parseDouble(!rPearlWt.getText().isEmpty() ? rPearlWt.getText() : "0") +
                    Double.parseDouble(!rBeadsWt.getText().isEmpty() ? rBeadsWt.getText() : "0") + Double.parseDouble(!rEmeraldWt.getText().isEmpty() ? rEmeraldWt.getText() : "0") + Double.parseDouble(!rRubyWt.getText().isEmpty() ? rRubyWt.getText() : "0") + Double.parseDouble(!rWsadWt.getText().isEmpty() ? rWsadWt.getText() : "0")+Double.parseDouble(!rCoralWt.getText().isEmpty() ? rCoralWt.getText() : "0");
            double netWt = Double.parseDouble(!rGrossWt.getText().isEmpty() ? rGrossWt.getText() : "0") - (reduceStoneWt.getSelectionModel().getSelectedItem() != null && !reduceStoneWt.getSelectionModel().getSelectedItem().equalsIgnoreCase("No") ? stWt : 0);
            rNetWt.setText(Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(netWt))));
        });
        rRubyWt.setOnKeyReleased(e -> {
            double stWt = Double.parseDouble(!rStoneWt.getText().isEmpty() ? rStoneWt.getText() : "0") + Double.parseDouble(!rKundanWt.getText().isEmpty() ? rKundanWt.getText() : "0") + Double.parseDouble(!rPearlWt.getText().isEmpty() ? rPearlWt.getText() : "0") +
                    Double.parseDouble(!rBeadsWt.getText().isEmpty() ? rBeadsWt.getText() : "0") + Double.parseDouble(!rEmeraldWt.getText().isEmpty() ? rEmeraldWt.getText() : "0") + Double.parseDouble(!rRubyWt.getText().isEmpty() ? rRubyWt.getText() : "0") + Double.parseDouble(!rWsadWt.getText().isEmpty() ? rWsadWt.getText() : "0")+Double.parseDouble(!rCoralWt.getText().isEmpty() ? rCoralWt.getText() : "0");
            double netWt = Double.parseDouble(!rGrossWt.getText().isEmpty() ? rGrossWt.getText() : "0") - (reduceStoneWt.getSelectionModel().getSelectedItem() != null && !reduceStoneWt.getSelectionModel().getSelectedItem().equalsIgnoreCase("No") ? stWt : 0);
            rNetWt.setText(Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(netWt))));
        });
        rWsadWt.setOnKeyReleased(e -> {
            double stWt = Double.parseDouble(!rStoneWt.getText().isEmpty() ? rStoneWt.getText() : "0") + Double.parseDouble(!rKundanWt.getText().isEmpty() ? rKundanWt.getText() : "0") + Double.parseDouble(!rPearlWt.getText().isEmpty() ? rPearlWt.getText() : "0") +
                    Double.parseDouble(!rBeadsWt.getText().isEmpty() ? rBeadsWt.getText() : "0") + Double.parseDouble(!rEmeraldWt.getText().isEmpty() ? rEmeraldWt.getText() : "0") + Double.parseDouble(!rRubyWt.getText().isEmpty() ? rRubyWt.getText() : "0") + Double.parseDouble(!rWsadWt.getText().isEmpty() ? rWsadWt.getText() : "0")+Double.parseDouble(!rCoralWt.getText().isEmpty() ? rCoralWt.getText() : "0");
            double netWt = Double.parseDouble(!rGrossWt.getText().isEmpty() ? rGrossWt.getText() : "0") - (reduceStoneWt.getSelectionModel().getSelectedItem() != null && !reduceStoneWt.getSelectionModel().getSelectedItem().equalsIgnoreCase("No") ? stWt : 0);
            rNetWt.setText(Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(netWt))));
        });
        rCoralWt.setOnKeyReleased(e -> {
            double stWt = Double.parseDouble(!rStoneWt.getText().isEmpty() ? rStoneWt.getText() : "0") + Double.parseDouble(!rKundanWt.getText().isEmpty() ? rKundanWt.getText() : "0") + Double.parseDouble(!rPearlWt.getText().isEmpty() ? rPearlWt.getText() : "0") +
                    Double.parseDouble(!rBeadsWt.getText().isEmpty() ? rBeadsWt.getText() : "0") + Double.parseDouble(!rEmeraldWt.getText().isEmpty() ? rEmeraldWt.getText() : "0") + Double.parseDouble(!rRubyWt.getText().isEmpty() ? rRubyWt.getText() : "0") + Double.parseDouble(!rWsadWt.getText().isEmpty() ? rWsadWt.getText() : "0")+Double.parseDouble(!rCoralWt.getText().isEmpty() ? rCoralWt.getText() : "0");
            double netWt = Double.parseDouble(!rGrossWt.getText().isEmpty() ? rGrossWt.getText() : "0") - (reduceStoneWt.getSelectionModel().getSelectedItem() != null && !reduceStoneWt.getSelectionModel().getSelectedItem().equalsIgnoreCase("No") ? stWt : 0);
            rNetWt.setText(Constants.gramRoundOff(String.valueOf(Constants.roundThreeDecimals(netWt))));
        });

    }

    public void initVariable() {

    }

}

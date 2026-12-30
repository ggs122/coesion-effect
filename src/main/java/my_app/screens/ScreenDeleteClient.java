package my_app.screens;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import my_app.javainsider.client.ClientOrderControler;
import org.kordamp.ikonli.javafx.FontIcon;

public class ScreenDeleteClient extends VBox {

    private String currentMode = "NONE";

    ClientOrderControler clientOrderControler;

    Text deleteClient = new Text("DELETAR PACIENTE");

    Text chooseCpfOrIDText = new Text("OU");

    FontIcon menuDeletByCpf = new FontIcon("fas-address-card");
    Button deleteByCpf = new Button("CPF", menuDeletByCpf);

    FontIcon menuDeletByID = new FontIcon("far-id-card");
    Button deleteByID = new Button("Identidade", menuDeletByID);

    Text cpfOfThePacient = new Text("CPF do paciente");
    TextField textFieldCpfOfThePacient = new TextField();
    FontIcon iconDeletByCpf = new FontIcon("fas-trash-alt");
    Button btnDeleteByCpf = new Button("Deletar", iconDeletByCpf);
    Text textFormatByCpf = new Text("Formato permitido: 000.000.000-00");
    VBox vBoxDeleteByCpf = new VBox(cpfOfThePacient, textFieldCpfOfThePacient, btnDeleteByCpf, textFormatByCpf);

    Text IDOfThePacientText = new Text("Identidade do paciente");
    TextField textFieldIDOfThePacient = new TextField();
    FontIcon iconDeleteByID = new FontIcon("fas-trash-alt");
    Button btnDeleteByID = new Button("Deletar", iconDeleteByID);
    Text textFormatByID = new Text("Formato permitido: 00.000.000-0");
    VBox vBoxDeleteByID = new VBox(IDOfThePacientText, textFieldIDOfThePacient, btnDeleteByID, textFormatByID);

    HBox hBoxButtons = new HBox(deleteByCpf, chooseCpfOrIDText ,deleteByID);

   public ScreenDeleteClient(ClientOrderControler clientOrderControler) {
       this.clientOrderControler = clientOrderControler;
        getChildren().addAll(deleteClient, hBoxButtons, openBtnDeleteByCpf(), openBtnDeleteByID());
        setAlignment(Pos.CENTER);
        setSpacing(20);
        setPadding(new Insets(20, 0, 0, 0));
        setup();
        setupVBoxDeleteByCpfAndVBoxDeleteByID();
        styles();
        styleBtnDeleteCpfOrID();
    }

    private void setup() {
        hBoxButtons.setSpacing(20);
        hBoxButtons.setAlignment(Pos.CENTER);
//        hideArea(vBoxDeleteByCpf);
//        hideArea(vBoxDeleteByID);
        resetSelection();
        btnDeleteByCpf.setOnAction(ev -> {
           String typedCpfImput = textFieldCpfOfThePacient.getText();
           clientOrderControler.orderControllerClientSetDeleteClient(typedCpfImput);
        });

        btnDeleteByID.setOnAction(ev -> {
           String typedIDImput = textFieldIDOfThePacient.getText();

        });
    }

    private void resetSelection() {
       currentMode = "NONE";
       applyMode(currentMode);
    }

    private void setupVBoxDeleteByCpfAndVBoxDeleteByID() {
       vBoxDeleteByCpf.setSpacing(10);
       vBoxDeleteByID.setSpacing(10);
       vBoxDeleteByCpf.setPadding(new Insets(0, 10, 0, 10));
       vBoxDeleteByID.setPadding(new Insets(0, 10, 0, 10));
       textFieldCpfOfThePacient.setMaxSize(110, 3);
       textFieldIDOfThePacient.setMaxSize(95, 3);
       vBoxDeleteByCpf.setAlignment(Pos.CENTER);
       vBoxDeleteByID.setAlignment(Pos.CENTER);
       iconDeletByCpf.setIconColor(Color.WHITE);
       iconDeleteByID.setIconColor(Color.WHITE);

    }

    private void styles() {
       deleteByCpf.setStyle("""
               -fx-background-color: #1976D2;
                       -fx-text-fill: white;
                       -fx-font-weight: bold;
                       -fx-background-radius: 6;
                       -fx-padding: 8 16 8 16;
                       -fx-cursor: hand;
               """);

       deleteByID.setStyle("""
               -fx-background-color: #2E7D32;
                       -fx-text-fill: white;
                       -fx-font-weight: bold;
                       -fx-background-radius: 6;
                       -fx-padding: 8 16 8 16;
                       -fx-cursor: hand;
               """);

       menuDeletByCpf.setIconColor(Color.WHITE);
       menuDeletByID.setIconColor(Color.WHITE);

       deleteClient.setStyle("""
                       -fx-text-fill: red;
                       -fx-font-weight: bold;
                       -fx-font-size: 20px;
               """);
    }

    private void styleBtnDeleteCpfOrID() {
//       btnDeleteByCpf.setStyle("""
//               -fx-background-color: red;
//                       -fx-text-fill: white;
//                       -fx-font-weight: bold;
//                       -fx-background-radius: 6;
//                       -fx-padding: 8 16 8 16;
//                       -fx-cursor: hand;
//               """);
//
//       btnDeleteByID.setStyle("""
//               -fx-background-color: red;
//                       -fx-text-fill: white;
//                       -fx-font-weight: bold;
//                       -fx-background-radius: 6;
//                       -fx-padding: 8 16 8 16;
//                       -fx-cursor: hand;
//               """);
//
//       cpfOfThePacient.setStyle("""
//               -fx-font-weight: bold;
//               -fx-font-size: 15px;
//               """);
//       IDOfThePacientText.setStyle("""
//               -fx-font-weight: bold;
//               -fx-font-size: 15px;
//               """);
//
//       textFormatByCpf.setStyle("""
//               -fx-font-weight: bold;
//               """);
//
//       textFormatByID.setStyle("""
//               -fx-font-weight: bold;
//               """);

        String deleteStyle = """
                -fx-background-color: red;
                                -fx-text-fill: white;
                                -fx-font-weight: bold;
                                -fx-background-radius: 6;
                                -fx-padding: 8 16 8 16;
                                -fx-cursor: hand;
                
                """;

        btnDeleteByCpf.setStyle(deleteStyle);
        btnDeleteByID.setStyle(deleteStyle);

        cpfOfThePacient.setStyle("-fx-font-weight: bold; -fx-font-size: 15px;");
        IDOfThePacientText.setStyle("-fx-font-weight: bold; -fx-font-size: 15px;");
        textFormatByCpf.setStyle("-fx-font-weight: bold;");
        textFormatByID.setStyle("-fx-font-weight: bold;");
    }

    private VBox openBtnDeleteByCpf() {
       deleteByCpf.setOnAction(ev -> {
//           showArea(vBoxDeleteByCpf);
//           hideArea(vBoxDeleteByID);
           currentMode = "CPF";
           applyMode(currentMode);
       });

       return vBoxDeleteByCpf;
    }

    private VBox openBtnDeleteByID() {
       deleteByID.setOnAction(ev -> {
//           showArea(vBoxDeleteByID);
//           hideArea(vBoxDeleteByCpf);
           currentMode = "ID";
           applyMode(currentMode);
       });

       return vBoxDeleteByID;
    }

    private void applyMode(String mode) {
        if ("CPF".equals(mode)) {
            setNodeVisible(deleteByCpf, true);
            setNodeVisible(chooseCpfOrIDText, false);
            setNodeVisible(deleteByID, false);
            setNodeVisible(vBoxDeleteByCpf, true);
            setNodeVisible(vBoxDeleteByID, false);
        } else if ("ID".equals(mode)) {
            setNodeVisible(deleteByCpf, false);
            setNodeVisible(chooseCpfOrIDText, false);
            setNodeVisible(deleteByID, true);
            setNodeVisible(vBoxDeleteByCpf, false);
            setNodeVisible(vBoxDeleteByID, true);
        } else {
            setNodeVisible(deleteByCpf, true);
            setNodeVisible(chooseCpfOrIDText, true);
            setNodeVisible(deleteByID, true);
            setNodeVisible(vBoxDeleteByCpf, false);
            setNodeVisible(vBoxDeleteByID, false);
        }
    }

//    private void showArea(VBox area) {
//        area.setVisible(true);
//        area.setManaged(true);
//    }
//
//    private void hideArea(VBox area) {
//        area.setVisible(false);
//        area.setManaged(false);
//    }

    private void setNodeVisible(Node node, boolean visible) {
       node.setVisible(visible);
       node.setManaged(visible);
    }
}

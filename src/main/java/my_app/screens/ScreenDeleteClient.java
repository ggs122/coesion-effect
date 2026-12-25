package my_app.screens;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

public class ScreenDeleteClient extends VBox {

    Text deleteClient = new Text("Deletar Paciente");
    Button deleteByCpf = new Button("Deletar por CPF");
    Button deleteByID = new Button("Deletar por identidade");
    HBox hBoxButtons = new HBox(deleteByCpf, deleteByID);

    {
        getChildren().addAll(deleteClient, hBoxButtons);
        setSpacing(20);
        setAlignment(Pos.CENTER);
        setPadding(new Insets(20, 0, 0, 0));
    }

}

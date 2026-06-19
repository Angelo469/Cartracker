import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class TelaServico {

    public static void abrir() {
        Stage stage = new Stage();
        VBox root = new VBox(10);
        root.getStylesheets().add(TelaServico.class.getResource("estilo.css").toExternalForm());
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        TextField campoServico = new TextField();
        campoServico.setPromptText("Serviço");

        Button btnAgendar = new Button("Agendar Serviço");
        Label labelFeedback = new Label("");

        btnAgendar.setOnAction(e -> {
            CarroManager.getCarro().agendarServico(campoServico.getText());
            labelFeedback.setText("Serviço agendado com sucesso!");
        });

        root.getChildren().addAll(campoServico, btnAgendar, labelFeedback);
        stage.setScene(new Scene(root, 400, 200));
        stage.setTitle("Agendar Serviço");
        stage.show();
    }
}

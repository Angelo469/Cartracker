import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;



public class TelaStatus {
    public static void abrir() {
        Stage stage = new Stage();
        VBox root = new VBox (10);
        root.getStylesheets().add(TelaStatus.class.getResource("estilo.css").toExternalForm());
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        Label labelStatus = new Label ("");
        Button btnVer = new Button ("Verificar Status");


        btnVer.setOnAction(e -> {
            Carro c = CarroManager.getCarro();
            if (c == null) {
                labelStatus.setText("Nenhum carro cadastrado.");
                return;
            }
            String situacao;
            if (c.km - c.kmTrocaOleo >= 10000) {
                situacao = "⚠ Troca de óleo necessária!";
            } else {
                situacao = "✅ Regular";
            }
            labelStatus.setText(
                    "Modelo: " + c.modelo +
                            "\nAno: " + c.ano +
                            "\nKM: " + c.km +
                            "\nSituação: " + situacao
            );
        }); // ← fecha o setOnAction aqui

        root.getChildren().addAll(btnVer, labelStatus);
        stage.setScene(new Scene(root, 400, 300));
        stage.setTitle("Status do Carro");
        stage.show();
    }
}
